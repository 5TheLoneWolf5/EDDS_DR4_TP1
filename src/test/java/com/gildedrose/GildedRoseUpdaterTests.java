package com.gildedrose;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GildedRoseUpdaterTests {
    @Test
    public void agedBriePodeAumentarQualidadeAte50() {
        ItemUpdater updater = new AgedBrieUpdater();
        Item agedBrie = new Item("Aged Brie", 55, 200);
        updater.updateItem(agedBrie);

        Assertions.assertTrue(agedBrie.quality == 50);
    }

    @Test
    public void sulfrasNaoSofreAlteracao() {
        int qualityInicial = 0;

        ItemUpdater updater = new SulfurasUpdater();
        Item sulfras = new Item("Sulfuras, Hand of Ragnaros", 12, qualityInicial);
        updater.updateItem(sulfras);

        Assertions.assertTrue(sulfras.quality == qualityInicial);
    }

    @Test
    public void backstagePassZeraQualidadeAposVenda() {
        int sellInNegativo = -1;

        ItemUpdater updater = new BackstagePassUpdater();
        Item backstagePass = new Item("Backstage passes to a TAFKAL80ETC concert", sellInNegativo, 5);
        updater.updateItem(backstagePass);

        Assertions.assertTrue(backstagePass.quality == 0);
    }

    @Test
    public void conjuredDevePerderQualidade2XMaisRapido() {
        int qualityInicial = 10;
        ItemUpdater updater = new ConjuredUpdater();
        Item conjured = new Item("Conjured", 2, qualityInicial);
        updater.updateItem(conjured);

        Assertions.assertTrue(conjured.quality == qualityInicial - 2);
    }
}
