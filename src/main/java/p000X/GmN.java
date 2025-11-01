package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class GmN implements C4KW {
    public static final String __redex_internal_original_name = "GqlMontageListPaginatedLoader";
    public C4G2 A00;
    public final C273418w A04 = ECF.A0Y();
    public final C273418w A01 = AbstractC93734aB.A0W();
    public final C273418w A03 = C273318u.A00(99217);
    public final C273418w A02 = C273318u.A00(67047);

    @Override // p000X.C4EX
    /* renamed from: A00 */
    public void DCN(C476327u c476327u) {
        Executor executorA0E;
        Runnable hcg;
        C24750yX.A0G(c476327u, 0);
        if (C273418w.A07(this.A01).A0A()) {
            executorA0E = C273418w.A0E(this.A04);
            hcg = new HCC(c476327u, this);
        } else {
            GJB gjb = (GJB) AbstractC29061Hl.A06(c476327u.A00, 99133);
            C44048Kpk c44048Kpk = new C44048Kpk(6, c476327u, this);
            executorA0E = C273418w.A0E(gjb.A02);
            hcg = new HCG(gjb, c44048Kpk);
        }
        executorA0E.execute(hcg);
    }

    @Override // p000X.C4EX
    public void AEA() {
    }

    @Override // p000X.C4KW
    public void BeG(FbUserSession fbUserSession, C4GB c4gb, Executor executor) {
        throw AnonymousClass001.A0q("Method loadMontageRankedPreviewsCallback is not implemented");
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A00 = c4g2;
    }
}
