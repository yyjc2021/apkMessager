package p000X;

import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.D5x */
/* loaded from: classes6.dex */
public final class C27821D5x {
    public static final B22 A00(Integer num, Long l) {
        B21 b21 = new B21();
        if (l != null) {
            b21.A06("thread_id", AbstractC93744aC.A0Y(l));
        }
        B22 b22 = new B22();
        b22.A02(b21, "ids");
        AbstractC22352AkD.A1A(CO2.A0L, b22);
        if (num != null) {
            b22.A06("relative_position", C18O.A0b(num));
        }
        return b22;
    }

    public static final void A01(B22 b22, int i, int i2) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "messenger_surface_events"), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        C0JZ c0jz = c56332fO.A00;
        if (c0jz.isSampled()) {
            c0jz.A69("event", Integer.valueOf(i));
            AbstractC22363AkO.A19(c56332fO, "surface", 1);
            AbstractC22363AkO.A19(c56332fO, "unit_type", i2);
            B24 b24 = new B24();
            b24.A06("badge_count", C18O.A0Z());
            c56332fO.A09(b24, "surface_info");
            c56332fO.A09(b22, "item_container");
            c56332fO.A09(null, "action_info");
            c56332fO.Beo();
        }
    }
}
