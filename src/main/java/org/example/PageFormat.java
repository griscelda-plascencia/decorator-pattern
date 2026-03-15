package org.example;

public enum PageFormat {
    MOBILE(10),
    DESKTOP(20),
    TABLET(15);

    private final int baseRank;

    PageFormat(int baseRank) {
        this.baseRank = baseRank;
    }

    public int getBaseRank() {
        return baseRank;
    }
}
