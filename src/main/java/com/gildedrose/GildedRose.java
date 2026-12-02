package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public static final int max_Quality = 50;
    public static final int min_Quality = 0;
    public static final int size_of_quality_change = 1;

    private void increaseQuality(Item item) {
        if (item.quality < max_Quality) {
            item.quality = item.quality + size_of_quality_change;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > min_Quality) {
            item.quality = item.quality - size_of_quality_change;
        }
    }

    private boolean is_AgedBrie (Item item) {
        return item.name.equals ("Aged Brie");
    }

    private boolean is_Backstage(Item item) {
        return item.name.equals("Backstage passes to a TAFKAL80ETC concert");
    }

    private boolean is_Sulfuras(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }

    private boolean is_Conjured(Item item) {
        return item.name.startsWith("Conjured");
    }
    
    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];

            if (!is_AgedBrie(item) && !is_Backstage(item)) {
                if (item.quality > min_Quality) {
                    if (!is_Sulfuras(item)) {
                        decreaseQuality(item);
                    }
                }
            } else {
                if (item.quality < max_Quality) {
                    increaseQuality(item);

                    if (is_Backstage(item)) {
                        if (item.sellIn < 11) {
                            if (item.quality < max_Quality) {
                                increaseQuality(item);
                            }
                        }

                        if (item.sellIn < 6) {
                            if (item.quality < max_Quality) {
                                increaseQuality(item);
                            }
                        }
                    }
                }
            }

            if (!is_Sulfuras(item)) {
                item.sellIn = item.sellIn - 1;
            }

            if (item.sellIn < 0) {
                if (!is_AgedBrie(item)) {
                    if (!is_Backstage(item)) {
                        if (item.quality > min_Quality) {
                            if (!is_Sulfuras(item)) {
                                decreaseQuality(item);
                            }
                        }
                    } else {
                        item.quality = min_Quality;
                    }
                } else {
                    if (item.quality < max_Quality) {
                        increaseQuality(item);
                    }
                }
            }
        }
    }
}