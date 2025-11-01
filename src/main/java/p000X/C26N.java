package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.26N */
/* loaded from: classes2.dex */
public final class C26N {
    public C26P A00;
    public final C273418w A03 = C273518x.A00(16735);
    public final C273418w A02 = C273518x.A00(16736);
    public final C273418w A04 = C273518x.A00(32882);
    public final C273418w A01 = C273518x.A00(16750);

    public final synchronized boolean A00(boolean z) {
        C26P c26p = this.A00;
        if (c26p == null) {
            c26p = new C26P(C26O.A03, C0C1.A00(C0RG.A00));
            C26Q c26q = (C26Q) this.A03.A00.get();
            synchronized (c26q) {
                c26q.A00.add(c26p);
            }
            this.A00 = c26p;
        }
        if (c26p.A00 == z) {
            return false;
        }
        c26p.A00 = z;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        ((C26R) this.A02.A00.get()).A00.A01();
        return true;
    }
}
