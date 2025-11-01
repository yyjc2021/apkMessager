package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BtB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25255BtB extends C4DG {
    public long A00;
    public FbUserSession A01;
    public C1086858p A02;
    public MigColorScheme A03;
    public boolean A04;

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 1);
        DVO dvo = new DVO();
        dvo.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C272118f.A01(67762);
        return AbstractC22361AkM.A0E(c49352Fl, null, AbstractC22358AkJ.A0p(new C28319DUn(fbUserSession, this, C18N.A08(C1CO.A08(), 36602527351511330L)), false), dvo, new C22538AnI(23, fbUserSession, this));
    }
}
