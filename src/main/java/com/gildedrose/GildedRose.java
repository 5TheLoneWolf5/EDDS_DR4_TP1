package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

// VERSÃO MAIS RECENTE DO GILDEDROSE //

public class GildedRose {
    Item[] items;
    private final Map<String, ItemUpdater> updaters = new HashMap<>();

    public GildedRose(Item[] items) {
        this.items = items;

        updaters.put("Aged Brie", new AgedBrieUpdater());
        updaters.put("Sulfuras, Hand of Ragnaros", new SulfurasUpdater());
        updaters.put("Backstage passes to a TAFKAL80ETC concert", new BackstagePassUpdater());
        updaters.put("Conjured", new ConjuredUpdater());
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdater updater = updaters.getOrDefault(item.name, new NormalItemUpdater());
            updater.updateItem(item);
        }
    }
}

// PRIMEIRA VERSÃO DO GILDEDROSE MODIFICADO (COM 6 MÉTODOS EXTRAÍDOS) //

class OldGildedRose {
    Item[] items;

    public OldGildedRose(Item[] items) {
        this.items = items;
    }

    // 6 MÉTODOS EXTRAÍDOS //

    private void updateAgedBrie(Item item) {
        increaseQuality(item, 1);
        item.sellIn--;

        if (item.sellIn < 0) {
            increaseQuality(item, 1);
        }
    }

    public void updateQualityTAFKAL80ETCConcert(Item item) {
        increaseQuality(item, 1);

        if (item.sellIn <= 10) {
            increaseQuality(item, 1);
        }

        if (item.sellIn <= 5) {
            increaseQuality(item, 1);
        }

        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }

    private void updateQualitySulfuras() { }

    private void updateQualityNormal(Item item) {
        decreaseQuality(item, 1);
        item.sellIn--;

        if (item.sellIn < 0) {
            decreaseQuality(item, 1);
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (items[i].name.equals("Aged Brie")) {
                updateAgedBrie(items[i]);
            } else if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                updateQualityTAFKAL80ETCConcert(items[i]);
            } else if (items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                updateQualitySulfuras();
            } else {
                updateQualityNormal(items[i]);
            }
        }
    }

}
