package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.IwQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public enum EnumC39881IwQ {
    UNKNOWN(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID),
    HERE("HERE"),
    MAPBOX("Mapbox"),
    OSM("OpenStreetMap");

    public final String provider;
    public static EnumC39881IwQ A00 = OSM;

    EnumC39881IwQ(String str) {
        this.provider = str;
    }
}
