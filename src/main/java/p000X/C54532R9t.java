package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.R9t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C54532R9t implements InterfaceC44617Kzb {
    public final C273418w A00;
    public final FbUserSession A01;
    public final C104984wD A02;

    public C54532R9t(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(115063);
        this.A02 = (C104984wD) C272118f.A01(114753);
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AIl() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AOO() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AOW() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQO(float f, boolean z, boolean z2) {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQR() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQV(float f, boolean z, boolean z2) {
        boolean zA1V;
        C53674QWg c53674QWg = (C53674QWg) C273418w.A0D(this.A00);
        if (c53674QWg.A01) {
            zA1V = c53674QWg.A00;
        } else {
            zA1V = C18N.A1V(C1DO.A09, c53674QWg.A02, 36318127501882910L);
            c53674QWg.A00 = zA1V;
            c53674QWg.A01 = true;
        }
        if (zA1V) {
            return f <= 0.75f || f <= 0.83333f;
        }
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public boolean AQZ() {
        return !(this instanceof C51842P5z);
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQa() {
        return this instanceof C51842P5z;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQc() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AVL() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ InterfaceC44538KyK B6M() {
        return new C54535R9w();
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSL() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSM() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean BSN() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean CsT() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean D7V() {
        return false;
    }
}
