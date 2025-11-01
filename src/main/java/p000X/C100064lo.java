package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.4lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C100064lo {
    public final C273418w A00 = C273318u.A00(137);
    public final C273418w A01 = C273318u.A00(66361);

    public final C1I4 A00(final AbstractC89774Gq abstractC89774Gq, final C4G4 c4g4) {
        C4MP c4mp = (C4MP) this.A01.A00.get();
        final Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        AbstractC272018e.A0F(c4mp);
        try {
            C4EH c4eh = new C4EH(contextA00, abstractC89774Gq, c4g4) { // from class: X.4lp
                public final Context A00;
                public final AbstractC89774Gq A01;
                public final C1I3 A02;
                public final C4G4 A03;
                public final C273418w A04;

                {
                    C24750yX.A0G(contextA00, 1);
                    C1I1 c1i1 = (C1I1) AbstractC272018e.A05(67701);
                    this.A01 = abstractC89774Gq;
                    this.A02 = c1i1.A00(((C54652c6) abstractC89774Gq).A02);
                    this.A00 = contextA00;
                    this.A04 = C273318u.A00(65828);
                    this.A03 = c4g4;
                }

                @Override // p000X.C4E9
                public void A00(int i) {
                }

                @Override // p000X.C4EH
                public Context A02() {
                    return this.A00;
                }

                @Override // p000X.C4EH
                public C54642c5 A03() {
                    AbstractC89774Gq abstractC89774Gq2 = this.A01;
                    C24750yX.A0G(abstractC89774Gq2, 0);
                    return ((C54652c6) abstractC89774Gq2).A00;
                }

                @Override // p000X.C4EH
                public C1I3 A04() {
                    return this.A02;
                }

                @Override // p000X.C4EH
                public C4G4 A05() {
                    return this.A03;
                }

                @Override // p000X.C4EH
                public C4G3 A06() {
                    return (C4G3) this.A04.A00.get();
                }

                @Override // p000X.C4EH
                public String A07() {
                    AbstractC89774Gq abstractC89774Gq2 = this.A01;
                    C24750yX.A0G(abstractC89774Gq2, 0);
                    return ((C54652c6) abstractC89774Gq2).A01;
                }
            };
            AbstractC272018e.A0D();
            return ((C61612qq) this.A00.A00.get()).A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, c4eh);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
