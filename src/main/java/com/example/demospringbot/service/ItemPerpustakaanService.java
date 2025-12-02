package com.example.demospringbot.service;

import com.example.demospringbot.entity.ItemPerpustakaan;
import com.example.demospringbot.repository.ItemPerpustakaanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemPerpustakaanService {

    @Autowired
    private ItemPerpustakaanRepository itemRepository;

    public List<ItemPerpustakaan> getAllItems() {
        return itemRepository.findAll();
    }
    
 
}