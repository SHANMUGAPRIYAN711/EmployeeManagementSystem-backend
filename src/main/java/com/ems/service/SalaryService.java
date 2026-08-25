package com.ems.service;

import com.ems.entity.Salary;
import com.ems.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaryService {

    private final SalaryRepository salaryRepository;

    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    public Salary getSalaryById(Long id) {
        return salaryRepository.findById(id).orElseThrow();
    }

    public Salary createSalary(Salary salary) {
        return salaryRepository.save(salary);
    }

    public Salary updateSalary(Long id, Salary salaryDetails) {
        Salary salary = salaryRepository.findById(id).orElseThrow();
        salary.setBasicSalary(salaryDetails.getBasicSalary());
        salary.setBonuses(salaryDetails.getBonuses());
        salary.setDeductions(salaryDetails.getDeductions());
        return salaryRepository.save(salary);
    }

    public void deleteSalary(Long id) {
        salaryRepository.deleteById(id);
    }
}
