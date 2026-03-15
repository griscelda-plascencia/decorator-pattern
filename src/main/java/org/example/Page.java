package org.example;

import java.util.ArrayList;
import java.util.List;

public class Page {
    private final PageFormat format;
    private final List<Widget> widgetList = new ArrayList<>();

    public Page(PageFormat format) {
        this.format = format;
    }

    public void addWidget(Widget widget) {
        widgetList.add(widget);
    }

    public int calculateRank() {
        int totalRank = format.getBaseRank();
        for (Widget widget : widgetList)
            totalRank += widget.getRank();

        return totalRank;
    }

    public PageFormat getFormat() {
        return format;
    }

    public List<Widget> getWidgetList() {
      return widgetList;
    }

}
