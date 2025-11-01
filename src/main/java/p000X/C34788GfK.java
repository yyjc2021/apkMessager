package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.GfK */
/* loaded from: classes7.dex */
public final class C34788GfK implements InterfaceC162087iA {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    public C34788GfK() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A01 = C273318u.A01(contextA0D, 65552);
        this.A00 = C273318u.A00(99879);
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
        int i = ((C104234uA) C273418w.A0D(this.A00)).A03;
        String str = ((FbUserSessionImpl) fbUserSessionA04).A00;
        AbstractC272018e.A05(99471);
        ((C34177GAy) AbstractC272018e.A05(99470)).A00(this.A02, str, i);
        ((C123925sS) AbstractC272018e.A05(99473)).A00(fbUserSessionA04, C0RG.A0C);
        return true;
    }
}
