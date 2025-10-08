package com.projectmanagement.controller;

import com.projectmanagement.model.Invoice;
import com.projectmanagement.model.Project;
import com.projectmanagement.repository.InvoiceRepository;
import com.projectmanagement.repository.ProjectRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceRepository invoiceRepository;
    private final ProjectRepository projectRepository;

    public InvoiceController(InvoiceRepository invoiceRepository, ProjectRepository projectRepository) {
        this.invoiceRepository = invoiceRepository;
        this.projectRepository = projectRepository;
    }

    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @PostMapping
    public Invoice createInvoice(@RequestBody Invoice invoice) {
        if(invoice.getProject() != null) {
            Project project = projectRepository.findById(invoice.getProject().getId())
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            invoice.setProject(project);
        }
        return invoiceRepository.save(invoice);
    }

    @PutMapping("/{id}")
    public Invoice updateInvoice(@PathVariable Integer id, @RequestBody Invoice invoiceDetails) {
        Invoice invoice = invoiceRepository.findById(id).orElseThrow(() -> new RuntimeException("Invoice not found"));
        invoice.setAmount(invoiceDetails.getAmount());
        invoice.setStatus(invoiceDetails.getStatus());

        if(invoiceDetails.getProject() != null) {
            Project project = projectRepository.findById(invoiceDetails.getProject().getId())
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            invoice.setProject(project);
        }

        return invoiceRepository.save(invoice);
    }

    @DeleteMapping("/{id}")
    public String deleteInvoice(@PathVariable Integer id) {
        invoiceRepository.deleteById(id);
        return "Invoice deleted successfully";
    }
}
