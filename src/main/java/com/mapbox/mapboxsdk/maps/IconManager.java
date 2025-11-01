package com.mapbox.mapboxsdk.maps;

import android.graphics.Bitmap;
import com.mapbox.mapboxsdk.annotations.Icon;
import com.mapbox.mapboxsdk.annotations.IconFactory;
import com.mapbox.mapboxsdk.annotations.Marker;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;

/* loaded from: classes10.dex */
public class IconManager {
    public int highestIconHeight;
    public int highestIconWidth;
    public final Map iconMap = AnonymousClass001.A0w();
    public NativeMap nativeMap;

    public IconManager(NativeMap nativeMap) {
        this.nativeMap = nativeMap;
    }

    private void addIcon(Icon icon) {
        addIcon(icon, true);
    }

    private Icon loadDefaultIconForMarker(Marker marker) {
        Icon iconDefaultMarker = IconFactory.getInstance(AbstractC50865Og0.A0M()).defaultMarker();
        Bitmap bitmap = iconDefaultMarker.getBitmap();
        updateHighestIconSize(bitmap.getWidth(), bitmap.getHeight() / 2);
        marker.setIcon(iconDefaultMarker);
        return iconDefaultMarker;
    }

    private void loadIcon(Icon icon) {
        Bitmap bitmap = icon.getBitmap();
        this.nativeMap.addAnnotationIcon(icon.getId(), bitmap.getWidth(), bitmap.getHeight(), icon.getScale(), icon.toBytes());
    }

    private void remove(Icon icon) {
        this.nativeMap.removeAnnotationIcon(icon.getId());
        this.iconMap.remove(icon);
    }

    private void setTopOffsetPixels(Marker marker, MapboxMap mapboxMap, Icon icon) {
        Marker annotation;
        if (marker.getId() == -1 || (annotation = mapboxMap.getAnnotation(marker.getId())) == null || annotation.getIcon() == null || annotation.getIcon() != marker.getIcon()) {
            marker.setTopOffsetPixels(getTopOffsetPixelsForIcon(icon));
        }
    }

    private void updateHighestIconSize(Bitmap bitmap) {
        updateHighestIconSize(bitmap.getWidth(), bitmap.getHeight());
    }

    private void updateIconRefCounter(Icon icon, int i) {
        C18N.A1N(icon, this.iconMap, i);
    }

    public void ensureIconLoaded(Marker marker, MapboxMap mapboxMap) {
        Icon icon = marker.getIcon();
        if (icon == null) {
            icon = loadDefaultIconForMarker(marker);
        }
        addIcon(icon, true);
        setTopOffsetPixels(marker, mapboxMap, icon);
    }

    public int getHighestIconHeight() {
        return this.highestIconHeight;
    }

    public int getHighestIconWidth() {
        return this.highestIconWidth;
    }

    public int getTopOffsetPixelsForIcon(Icon icon) {
        return (int) (this.nativeMap.getTopOffsetPixelsForAnnotationSymbol(icon.getId()) * this.nativeMap.getPixelRatio());
    }

    public void iconCleanup(Icon icon) {
        Number numberA0m = C18N.A0m(icon, this.iconMap);
        if (numberA0m != null) {
            int iIntValue = numberA0m.intValue() - 1;
            if (iIntValue == 0) {
                remove(icon);
            } else {
                updateIconRefCounter(icon, iIntValue);
            }
        }
    }

    public Icon loadIconForMarker(Marker marker) {
        Icon icon = marker.getIcon();
        if (icon == null) {
            icon = loadDefaultIconForMarker(marker);
        } else {
            updateHighestIconSize(icon);
        }
        addIcon(icon, true);
        return icon;
    }

    public void reloadIcons() {
        Iterator itA0v = C18O.A0v(this.iconMap);
        while (itA0v.hasNext()) {
            loadIcon((Icon) itA0v.next());
        }
    }

    private void addIcon(Icon icon, boolean z) {
        boolean zContains = this.iconMap.keySet().contains(icon);
        Map map = this.iconMap;
        if (!zContains) {
            C18N.A1N(icon, map, 1);
            if (z) {
                loadIcon(icon);
                return;
            }
            return;
        }
        C18N.A1N(icon, map, AbstractC50866Og1.A0A(icon, map) + 1);
    }

    private void updateHighestIconSize(int i, int i2) {
        if (i > this.highestIconWidth) {
            this.highestIconWidth = i;
        }
        if (i2 > this.highestIconHeight) {
            this.highestIconHeight = i2;
        }
    }

    private void updateHighestIconSize(Icon icon) {
        updateHighestIconSize(icon.getBitmap());
    }
}
