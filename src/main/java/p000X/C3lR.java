package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.3lR */
/* loaded from: classes3.dex */
public final class C3lR {
    public final C273418w A01 = C273518x.A00(132571);
    public final C273418w A00 = C273318u.A00(137);
    public final C273418w A02 = C273318u.A00(115487);

    /* JADX WARN: Finally extract failed */
    public static final C91794Qh A00(FbUserSession fbUserSession, AbstractC89774Gq abstractC89774Gq, C3lR c3lR) {
        C4MP c4mp = (C4MP) C273418w.A0D(c3lR.A02);
        C4G4 c4g4 = C4G4.A01;
        AbstractC272018e.A0F(c4mp);
        try {
            C18O.A1M(abstractC89774Gq, 3, c4g4);
            C45231LaJ c45231LaJ = new C45231LaJ();
            c45231LaJ.A01 = fbUserSession;
            C1I1 c1i1 = (C1I1) AbstractC272018e.A05(67701);
            c45231LaJ.A02 = abstractC89774Gq;
            c45231LaJ.A03 = c1i1.A00("remote_static_files/");
            c45231LaJ.A00 = C18N.A0D();
            c45231LaJ.A05 = "m4_business_pn.m4a";
            c45231LaJ.A04 = c4g4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            C1I4 c1i4A01 = ((C61612qq) C273418w.A0D(c3lR.A00)).A01(FbInjector.A00(), c45231LaJ);
            C24750yX.A0G(c1i4A01, 1);
            C91794Qh c91794Qh = new C91794Qh();
            c91794Qh.A02 = c1i4A01;
            c91794Qh.A00 = 1.0f;
            c91794Qh.A01 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c91794Qh;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
