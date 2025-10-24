package org.mjw.jpademo.repository;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.mjw.jpademo.domain.Item;
import org.mjw.jpademo.domain.ItemSellstatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Log4j2
public class ItemRepositoryTest {
    @Autowired
    private ItemRepository itemRepository;
    @Test
    public void insertItem(){
        Item item = Item.builder()
                .itemNm("볼팬")
                .itemDetail("수성 볼펜")
                .itemSellStatus(ItemSellstatus.판매중)
                .price(1000)
                .stockNumber(10)
                .build();
        itemRepository.save(item);
    }
    @Test
    public void findItemById(){
        Item item = itemRepository.findById(1L).get();
        Item item2 = itemRepository.findById(2l).orElse(null);
        log.info(item);
        log.info(item2);
    }
    @Test
    public void updateItem(){
        Item item = itemRepository.findById(1L).get();
        Item item2 = itemRepository.findById(2l).orElse(null);
        item.setItemNm("미술연필");
        item2.setItemDetail("유성 볼펜");
        itemRepository.save(item);
        itemRepository.save(item2);
    }
    @Test
    public void deleteItem(){
        itemRepository.deleteById(1L);
    }
}
