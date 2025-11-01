package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.5hQ */
/* loaded from: classes4.dex */
public final class C118295hQ {
    public final C1Ae A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C118295hQ(C1Ae c1Ae) {
        this.A00 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 65552);
        this.A01 = C273318u.A03(interfaceC76673fl, 114963);
        this.A02 = C273318u.A03(interfaceC76673fl, 114965);
    }

    public static final void A00(FbUserSession fbUserSession, C118295hQ c118295hQ, String str) {
        A01(fbUserSession, c118295hQ, str, null, null, null);
    }

    public static final void A01(FbUserSession fbUserSession, C118295hQ c118295hQ, String str, String str2, String str3, String str4) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "mn_cowatch_rtc_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1B(c62112rgA0A, "action", str, str2);
            c62112rgA0A.A7f("trace", str3);
            c62112rgA0A.A7f(TraceFieldType.VideoId, str4);
            c62112rgA0A.A6Z("extra_info", null);
            C0M4 c0m4 = c118295hQ.A02.A00;
            if (((C40531pn) ((C49W) ((JB7) c0m4.get()).A03.get())).A00 != 0) {
                c62112rgA0A.A7f("server_info", ((JB7) c0m4.get()).A04());
                c62112rgA0A.A7f("call_id", ((JB7) c0m4.get()).A03());
                c62112rgA0A.A7f("call_type", ((JB7) c0m4.get()).A01());
                AbstractC93734aB.A1L(c62112rgA0A, ((JB7) c0m4.get()).A02());
            }
            c62112rgA0A.Beo();
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        C190588yF c190588yF = (C190588yF) C1C7.A03(this.A00.A00.A00, fbUserSession, 114964);
        if (c190588yF.A00 != null) {
            C273418w.A0G(c190588yF.A02);
            String strA00 = C209769yX.A00(c190588yF.A01);
            if (C24750yX.areEqual(c190588yF.A00, strA00)) {
                return;
            }
            String str = c190588yF.A00;
            c190588yF.A00 = strA00;
            if (str != null) {
                C273418w.A0G(this.A01);
                A01(fbUserSession, this, "cowatch_layout_changed", C209769yX.A00(fbUserSession), str, null);
            }
        }
    }

    public final void A03(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        A01(fbUserSession, this, "cowatch_closed_on_client", str, null, null);
        ((C190588yF) AbstractC93754aD.A0m(this.A00, fbUserSession, 114964)).A00 = null;
    }

    public final void A04(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        A01(fbUserSession, this, "cowatch_volume_adjusted", str, null, null);
    }
}
