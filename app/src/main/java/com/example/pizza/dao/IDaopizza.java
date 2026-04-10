package com.example.pizza.dao;
import java.util.List;
public interface IDaopizza<P> {
    P createpi(P t);
    P updatepi(P t);
    boolean deletepi(long pi_id);
    P findById(long pi_id);
    List<P> findAll();
}
