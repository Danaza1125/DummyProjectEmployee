package com.stackly.cloud.controller;

import com.stackly.cloud.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Test
    void getEmployeeCount_returnsCountFromService() throws Exception {
        when(employeeService.getEmployeeCount()).thenReturn(5L);

        mockMvc.perform(get("/api/employees/count"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));
    }

    @Test
    void getEmployeeCount_returnsZero_whenNoEmployees() throws Exception {
        when(employeeService.getEmployeeCount()).thenReturn(0L);

        mockMvc.perform(get("/api/employees/count"))
                .andExpect(status().isOk())
                .andExpect(content().string("0"));
    }
}
