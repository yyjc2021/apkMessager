package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Cym */
/* loaded from: classes6.dex */
public final class C27621Cym {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(EnumC26007CNh enumC26007CNh, ThreadKey threadKey, Long l) {
        C18P.A1I(enumC26007CNh, threadKey);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "pinned_messages_list_impression");
        if (c62112rgA0A.isSampled()) {
            B2D b2d = new B2D();
            b2d.A01(enumC26007CNh, Property.SYMBOL_Z_ORDER_SOURCE);
            AbstractC22363AkO.A1D(b2d, threadKey, AbstractC22362AkN.A04(EnumC26011CNl.PINNED_MESSAGES_LIST_IMPRESSION, b2d, threadKey));
            if (l != null) {
                b2d.A06("group_size", AbstractC93744aC.A0Y(l));
            }
            c62112rgA0A.A7h(b2d, "pinned_message");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(EnumC26007CNh enumC26007CNh, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0I(enumC26007CNh, threadKey);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "pin_list_click");
        if (c62112rgA0A.isSampled()) {
            B2B b2b = new B2B();
            b2b.A01(enumC26007CNh, Property.SYMBOL_Z_ORDER_SOURCE);
            AbstractC22363AkO.A1D(b2b, threadKey, AbstractC22362AkN.A04(EnumC26011CNl.PIN_LIST_CLICK, b2b, threadKey));
            if (str != null) {
                b2b.A07("message_id", str);
            }
            if (str2 != null) {
                b2b.A07("message_type", str2);
            }
            c62112rgA0A.A7h(b2b, "pinned_message");
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC26007CNh enumC26007CNh, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(enumC26007CNh, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "pin_list_long_press");
        if (c62112rgA0A.isSampled()) {
            B2C b2c = new B2C();
            b2c.A01(enumC26007CNh, Property.SYMBOL_Z_ORDER_SOURCE);
            AbstractC22363AkO.A1D(b2c, threadKey, AbstractC22362AkN.A04(EnumC26011CNl.PIN_LIST_LONG_PRESS, b2c, threadKey));
            if (str != null) {
                b2c.A07("message_id", str);
            }
            if (str2 != null) {
                b2c.A07("message_type", str2);
            }
            c62112rgA0A.A7h(b2c, "pinned_message");
            c62112rgA0A.Beo();
        }
    }
}
