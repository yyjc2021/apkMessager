package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6XW */
/* loaded from: classes4.dex */
public final class C6XW {
    public final C273418w A00;
    public final C1Ae A01;
    public final C273418w A02;

    public C6XW(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 65552);
        this.A02 = C273318u.A03(interfaceC76673fl, 132831);
    }

    public static final C64B A00(C6XW c6xw) {
        return (C64B) c6xw.A02.A00.get();
    }

    public final void A01(boolean z) {
        FbUserSession fbUserSession = C19p.A07;
        A00(this).A03(C273418w.A04(this.A00), C5U1.A0J, z);
    }

    public final boolean A02() {
        FbUserSession fbUserSession = C19p.A07;
        return A00(this).A05(C273418w.A04(this.A00), C5U1.A0J);
    }

    @NeverInline
    public final boolean A03() {
        FbUserSession fbUserSession = C19p.A07;
        return A00(this).A05(C273418w.A04(this.A00), C5U1.A0M);
    }
}
