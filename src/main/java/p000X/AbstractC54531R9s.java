package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.R9s, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54531R9s implements InterfaceC44617Kzb {
    public final C273418w A00;
    public final FbUserSession A01;
    public final C52395Pmb A02;
    public final C52396Pmc A03;

    public AbstractC54531R9s(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        C273418w c273418wA00 = C273518x.A00(148378);
        this.A00 = c273418wA00;
        C53691QWz c53691QWz = (C53691QWz) C273418w.A0D(c273418wA00);
        C24750yX.A0G(c53691QWz, 1);
        C52395Pmb c52395Pmb = new C52395Pmb();
        c52395Pmb.A00 = c53691QWz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c52395Pmb;
        C53691QWz c53691QWz2 = (C53691QWz) C273418w.A0D(this.A00);
        C24750yX.A0G(c53691QWz2, 1);
        C52396Pmc c52396Pmc = new C52396Pmc();
        c52396Pmc.A00 = c53691QWz2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c52396Pmc;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AOW() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQR() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public /* synthetic */ boolean AQc() {
        return false;
    }

    @Override // p000X.InterfaceC44617Kzb
    public InterfaceC44538KyK B6M() {
        FbUserSession fbUserSession = this instanceof P61 ? ((P61) this).A01 : ((P60) this).A01;
        C53691QWz c53691QWz = (C53691QWz) C273418w.A0D(this.A00);
        C18P.A1I(fbUserSession, c53691QWz);
        C54534R9v c54534R9v = new C54534R9v();
        c54534R9v.A00 = fbUserSession;
        c54534R9v.A01 = c53691QWz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54534R9v;
    }
}
