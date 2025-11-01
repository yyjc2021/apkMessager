package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gth */
/* loaded from: classes7.dex */
public final class C35518Gth implements InterfaceC30151EAl {
    public final /* synthetic */ G5f A00;

    public C35518Gth(G5f g5f) {
        this.A00 = g5f;
    }

    @Override // p000X.InterfaceC30151EAl
    public void Cr9(int i) {
        Context context = this.A00.A00;
        if (context == null) {
            C24750yX.A0O("context");
            throw C0RU.createAndThrow();
        }
        CrB(C18N.A0t(context, i), null);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrA(String str) {
        C24750yX.A0G(str, 0);
        CrB(str, null);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrB(String str, String str2) {
        C24750yX.A0G(str, 0);
        G5f g5f = this.A00;
        g5f.A08 = str;
        g5f.A07 = str2;
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(g5f.A03);
        G5f.A00(g5f);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrP(InterfaceC50463OTx interfaceC50463OTx) {
    }

    @Override // p000X.InterfaceC30151EAl
    public void D4c(boolean z) {
        G5f g5f = this.A00;
        g5f.A09 = z;
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(g5f.A03);
        G5f.A00(g5f);
    }
}
