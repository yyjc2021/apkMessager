package p000X;

import com.facebook.push.constants.PushProperty;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.5fj */
/* loaded from: classes4.dex */
public final class C117535fj {
    public final C273418w A02 = C273518x.A00(98421);
    public final C273418w A03 = C273518x.A00(16518);
    public final C273418w A00 = C273518x.A00(16661);
    public final C273418w A01 = C273518x.A00(65663);

    public static final InterfaceC12540aG A00(C117535fj c117535fj) {
        return (InterfaceC12540aG) c117535fj.A03.A00.get();
    }

    public final void A01(PushProperty pushProperty, String str) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) A00(this), C1OD.A02, "rtc_debug");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("event_type", str);
            c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, pushProperty.A04.toString());
            c62112rgA00.A7f("notif_type", pushProperty.A0D);
            c62112rgA00.A7f("push_id", pushProperty.A0C);
            c62112rgA00.Beo();
        }
    }
}
