package p000X;

import java.util.Map;

/* renamed from: X.Cxs */
/* loaded from: classes6.dex */
public final class C27574Cxs {
    public final Map A00 = C18N.A10();

    public final void A00(String str, String str2, String str3, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ai_agent_embodiment_pip_acted_on");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("thread_session_id", AnonymousClass001.A0c(str, this.A00));
            c62112rgA0A.A7f("thread_id", str);
            c62112rgA0A.A7f("pip_position_corners", str2);
            c62112rgA0A.A7f("pip_click_type", str3);
            c62112rgA0A.A7f("screen_orientation", z ? "landscape" : "portrait");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(boolean z, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(str, 1), C18M.A00(921));
        if (c62112rgA0A.isSampled()) {
            String strA0c = AnonymousClass001.A0c(str, this.A00);
            c62112rgA0A.A7f("status", z ? "enabled" : "disabled");
            c62112rgA0A.A7f("thread_session_id", strA0c);
            c62112rgA0A.A7f("thread_id", str);
            c62112rgA0A.Beo();
        }
    }
}
