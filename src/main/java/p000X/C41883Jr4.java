package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.Jr4 */
/* loaded from: classes8.dex */
public final class C41883Jr4 {
    public final C273418w A02 = AbstractC93734aB.A0X();
    public final C273418w A00 = C273518x.A00(83180);
    public final C0K4 A03 = C29674DwT.A00(C0RG.A0C, this, 14);
    public final C273418w A01 = C273318u.A00(147659);
    public final boolean A04 = C18N.A1X((C4A5) C273418w.A0D(C273518x.A00(131089)), 72340744051889989L);

    public static final void A00(EnumC40053IzT enumC40053IzT, ThreadKey threadKey, C41883Jr4 c41883Jr4, C6HV c6hv, String str, String str2, boolean z) {
        if (!A01(c41883Jr4) || C18P.A1Z(c41883Jr4.A03)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1825));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, str);
            AbstractC41817JoA.A02(c62112rgA0A, c6hv, true);
            c62112rgA0A.A5N("is_selfie_view", Boolean.valueOf(z));
            c62112rgA0A.A7f(TraceFieldType.Duration, str2);
            boolean z2 = false;
            if (threadKey != null && threadKey.A15()) {
                z2 = true;
            }
            AbstractC36438HSt.A1I(c62112rgA0A, z2);
            c62112rgA0A.A7f("thread_entry_point", null);
            c62112rgA0A.A5q(enumC40053IzT, "visual_type");
            AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }

    public static boolean A01(C41883Jr4 c41883Jr4) {
        c41883Jr4.A01.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322224890006263L);
    }

    public final void A02(String str) {
        if (str == null || C18P.A1Z(this.A03)) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A02), C18M.A00(1831));
        if (c62112rgA0A.isSampled()) {
            AbstractC36437HSs.A1O(c62112rgA0A, str);
        }
    }
}
