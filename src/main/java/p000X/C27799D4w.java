package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.D4w */
/* loaded from: classes6.dex */
public final class C27799D4w {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public EnumC56830SXs A00 = EnumC56830SXs.A06;

    public static final void A00(EnumC40075Izp enumC40075Izp, C27799D4w c27799D4w, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27799D4w.A01), "meta_ai_memu_onboarding");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(enumC40075Izp, "event_type");
            c62112rgA0A.A5q(c27799D4w.A00, "entry_point");
            c62112rgA0A.A7f("surface_session_id", str);
            c62112rgA0A.A7f("thread_type", C2M9.A03.toString());
            c62112rgA0A.A6Z(AbstractC36434HSp.A00(274), str2 != null ? C18O.A0x("memu_in_feed_ify_session_id", str2) : null);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(ThreadKey threadKey, String str) {
        C2M9 c2m9;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "meta_ai_memu_onboarding");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC40075Izp.A0S, "event_type");
            c62112rgA0A.A5q(EnumC56830SXs.A07, "entry_point");
            c62112rgA0A.A7f("surface_session_id", str);
            c62112rgA0A.A7f("thread_type", (threadKey == null || (c2m9 = threadKey.A06) == null) ? null : c2m9.toString());
            c62112rgA0A.Beo();
        }
    }

    public final void A02(ThreadKey threadKey, String str) {
        C2M9 c2m9;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), "meta_ai_memu_onboarding");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(EnumC40075Izp.A0T, "event_type");
            c62112rgA0A.A5q(EnumC56830SXs.A07, "entry_point");
            c62112rgA0A.A7f("surface_session_id", str);
            c62112rgA0A.A7f("thread_type", (threadKey == null || (c2m9 = threadKey.A06) == null) ? null : c2m9.toString());
            c62112rgA0A.Beo();
        }
    }
}
