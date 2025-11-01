package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.LaJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45231LaJ extends C4EH {
    public Context A00;
    public FbUserSession A01;
    public AbstractC89774Gq A02;
    public C1I3 A03;
    public C4G4 A04;
    public String A05;

    @Override // p000X.C4E9
    public void A00(int i) {
    }

    @Override // p000X.C4EH
    public Context A02() {
        return this.A00;
    }

    @Override // p000X.C4EH
    public C54642c5 A03() {
        AbstractC89774Gq abstractC89774Gq = this.A02;
        C24750yX.A0G(abstractC89774Gq, 0);
        return ((C54652c6) abstractC89774Gq).A00;
    }

    @Override // p000X.C4EH
    public C1I3 A04() {
        return this.A03;
    }

    @Override // p000X.C4EH
    public C4G4 A05() {
        return this.A04;
    }

    @Override // p000X.C4EH
    public C4G3 A06() {
        C4G3 c4g3;
        C47146Md9 c47146Md9 = NmN.A02;
        Context context = this.A00;
        synchronized (c47146Md9) {
            C24750yX.A0G(context, 0);
            if (NmN.A03 == null) {
                Context contextA08 = AbstractC22353AkE.A08(context);
                NmN nmN = new NmN();
                nmN.A00 = AbstractC28831Gk.A00(contextA08);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                NmN.A03 = nmN;
            }
            c4g3 = NmN.A03;
            C24750yX.A0F(c4g3);
        }
        return c4g3;
    }

    @Override // p000X.C4EH
    public String A07() {
        return this.A05;
    }
}
