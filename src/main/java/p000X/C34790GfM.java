package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GfM */
/* loaded from: classes7.dex */
public final class C34790GfM implements InterfaceC162087iA {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    public C34790GfM() {
        Context contextA0D = C18N.A0D();
        this.A02 = contextA0D;
        this.A01 = C273318u.A01(contextA0D, 65552);
        this.A00 = C273318u.A00(99158);
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        C0M4 c0m4 = this.A00.A00;
        C34437GRw.A03((C34437GRw) c0m4.get(), "background");
        FbUserSession fbUserSession = C19p.A07;
        boolean zA1U = AnonymousClass001.A1U(AbstractC102924rJ.A00(C0AR.A00, new C22438Alc(AbstractC29061Hl.A06(C273418w.A04(this.A01), 98537), null, 19)));
        C34437GRw c34437GRw = (C34437GRw) c0m4.get();
        C273418w.A0C(c34437GRw.A01).markerEnd(628368671, (short) 2);
        C34437GRw.A01(c34437GRw);
        return zA1U;
    }
}
