package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.5su */
/* loaded from: classes4.dex */
public final class C124135su extends C4C0 {
    public FbUserSession A00;
    public C4EB A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C124145sv A05;

    public static final void A00(FbUserSession fbUserSession, C124135su c124135su) {
        C273418w.A0G(c124135su.A04);
        C124145sv c124145sv = c124135su.A05;
        C24750yX.A0G(c124145sv, 0);
        new C124195t0(((MailboxFeature) C1C7.A05(fbUserSession, 65705)).mMailboxApiHandleMetaProvider).A00(new ED3(c124145sv, 1));
    }

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(C273418w.A09(this.A03), 36320704471253735L)) {
            C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(AbstractC93734aB.A12(C18N.A0D())), new C30203ECw(fbUserSession, this, 2), "com.facebook.orca.ACTION_FOLDER_COUNTS_UPDATED");
            this.A01 = c28301DrA0N;
            c28301DrA0N.Cm1();
            A00(fbUserSession, this);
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
