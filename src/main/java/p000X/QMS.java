package p000X;

import com.mapbox.geojson.Feature;

/* loaded from: classes10.dex */
public final class QMS {
    public final /* synthetic */ C54417R4z A00;

    public QMS(C54417R4z c54417R4z) {
        this.A00 = c54417R4z;
    }

    public C52443PnT A00(Feature feature) {
        Number numberProperty = feature.getNumberProperty("icon_width");
        int iIntValue = numberProperty == null ? 0 : numberProperty.intValue();
        Number numberProperty2 = feature.getNumberProperty("icon_height");
        int iIntValue2 = numberProperty2 != null ? numberProperty2.intValue() : 0;
        C52443PnT c52443PnT = new C52443PnT();
        c52443PnT.A01 = iIntValue;
        c52443PnT.A00 = iIntValue2;
        return c52443PnT;
    }
}
