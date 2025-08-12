package com.example.storeitem.service;

import com.example.storeitem.component.Crate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final Crate crate;

    public OrderServiceImpl(Crate crate) {
        this.crate = crate;
    }

    @Override
    public List<Integer> addItems(List<Integer> idList) {
        return crate.addItems(idList);
    }

    @Override
    public List<Integer> getItems() {
        return crate.getItems();
    }
}
