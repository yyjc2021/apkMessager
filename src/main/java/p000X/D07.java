package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes6.dex */
public final class D07 {
    public static final void A00(CO8 co8, long j) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "c4g_engagement");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", "impression");
            c62112rgA0A.A7f("community_id", String.valueOf(j));
            AbstractC22352AkD.A1D(c62112rgA0A, "event_create_start");
            c62112rgA0A.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "event_create_sheet");
            c62112rgA0A.A5q(co8, "parent_surface");
            AbstractC22359AkK.A1G(c62112rgA0A);
        }
    }
}
