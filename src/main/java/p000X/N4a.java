package p000X;

import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public abstract class N4a {
    public static final void A00(NG9 ng9, C99544kt c99544kt) {
        LinkedHashMap linkedHashMapA00 = AbstractC47060Mbe.A00(ng9.A07);
        if (linkedHashMapA00 != null) {
            c99544kt.A01("suppress_strategy", linkedHashMapA00.toString());
        }
    }

    public static final void A01(C99544kt c99544kt, BTP btp) {
        C24750yX.A0G(btp, 1);
        c99544kt.A01("presented_end_of_session", String.valueOf(C18O.A1W(btp.A01, EnumC46581MGk.A06)));
    }
}
