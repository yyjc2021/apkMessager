package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A2P {
    public final C0M4 A00 = C271818c.A00(16518);
    public final C0M4 A01;
    public final C0M4 A02;

    public A2P() {
        AbstractC272018e.A00();
        this.A02 = C271918d.A00(67836);
        this.A01 = C271918d.A00(67833);
    }

    public static boolean A00(A2P a2p) {
        a2p.A01.get();
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313570531286372L);
    }

    public void A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        if (A00(this) && threadKey != null && ((C125315v5) this.A02.get()).A01(fbUserSession, threadKey)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), C18M.A00(1968));
            if (c62112rgA0A.isSampled()) {
                AbstractC165617oR.A12(c62112rgA0A, AbstractC93734aB.A15(threadKey));
            }
        }
    }

    public void A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        if (A00(this) && threadKey != null && ((C125315v5) this.A02.get()).A01(fbUserSession, threadKey)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), "page_rtc_video_button_click");
            if (c62112rgA0A.isSampled()) {
                AbstractC165617oR.A12(c62112rgA0A, AbstractC93734aB.A15(threadKey));
            }
        }
    }

    public void A03(String str, String str2, String str3) {
        if (A00(this)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), "page_rtc_after_hours_interaction");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.A7f("action", "DISMISS");
                c62112rgA0A.A7f("call_id", str2);
                c62112rgA0A.A7f("caller_id", str3);
                c62112rgA0A.Beo();
            }
        }
    }

    public void A04(String str, Map map) {
        if (A00(this)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), C18M.A00(1974));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.A6Z("extra_info", map);
                c62112rgA0A.Beo();
            }
        }
    }

    public void A05(boolean z, String str) {
        if (A00(this)) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("is_actor_id_null", String.valueOf(z));
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), C18M.A00(1970));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.A6Z("extra_info", mapA0w);
                c62112rgA0A.Beo();
            }
        }
    }
}
