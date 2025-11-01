package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.5sx */
/* loaded from: classes4.dex */
public final class C124165sx extends C4C0 {
    public FbUserSession A00;
    public C4EB A01;
    public C273418w A02;
    public C273418w A03;
    public C124175sy A04;

    public static final void A00(C124165sx c124165sx) {
        c124165sx.A03.A00.get();
        FbUserSession fbUserSession = c124165sx.A00;
        C124175sy c124175sy = c124165sx.A04;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c124175sy, 1);
        new C124195t0(((MailboxFeature) C1C7.A02(null, fbUserSession, 65705)).mMailboxApiHandleMetaProvider).A00(new ED3(c124175sy, 8));
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36322388098435932L)) {
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(C18N.A0D())), new C30201ECu(this, 11), "com.facebook.orca.ACTION_FOLDER_COUNTS_UPDATED");
            this.A01 = c28301DrA0N;
            c28301DrA0N.Cm1();
            A00(this);
        }
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}
