package p000X;

import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.MhB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47380MhB {
    public static final void A00(MI8 mi8) {
        boolean zA1W = AbstractC93744aC.A1W(mi8);
        C56332fO c56332fOA01 = C56332fO.A01(AbstractC93754aD.A0K());
        if (C0JZ.A00(c56332fOA01)) {
            c56332fOA01.A0C(TraceFieldType.AdhocEventName, "msgr_deeplink_install_impression");
            c56332fOA01.A0A("is_meta_ai_app_installed", Boolean.valueOf(zA1W));
            c56332fOA01.A08(mi8.interactionSource, "interaction_source");
            c56332fOA01.A08(mi8.surface, "surface");
            c56332fOA01.Beo();
        }
    }
}
