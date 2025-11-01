package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.25q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C471925q {
    public C4EB A00;
    public final FbUserSession A01;
    public final C23J A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final InterfaceC76223ei A0A;

    public C471925q(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65698);
        this.A05 = C273318u.A01(context, 67926);
        this.A06 = C273518x.A00(67682);
        this.A04 = C273518x.A00(67219);
        this.A03 = C273518x.A00(66247);
        this.A07 = C27791Ba.A00(context, 16473);
        this.A0A = new C62622sW(this, 5);
        this.A02 = new C23J(false);
    }

    public static final void A00(C471925q c471925q) {
        if (((C4F2) c471925q.A03.A00.get()).Ag3() == C23M.A05) {
            A01(c471925q, false);
        } else {
            ((C23O) c471925q.A09.A00.get()).A00(new C22366AkS(c471925q, 16));
        }
    }

    public static final void A01(C471925q c471925q, boolean z) {
        C23J c23j = c471925q.A02;
        if (((Boolean) c23j.getValue()).booleanValue() != z) {
            ((C22G) C273418w.A0D(c471925q.A06)).A01(c23j, Boolean.valueOf(z));
        }
    }

    public final void A02() {
        if (((AnonymousClass223) this.A04.A00.get()).A0N(this.A01)) {
            ((C23K) this.A08.A00.get()).A00(this.A0A);
            A00(this);
            C1Dq c1Dq = new C1Dq((C4DX) this.A07.A00.get());
            c1Dq.A05(new C62222rs(this, 7), "com.facebook.orca.CONNECTIVITY_CHANGED");
            C28301Dr c28301DrA02 = c1Dq.A02();
            this.A00 = c28301DrA02;
            c28301DrA02.Cm1();
        }
    }
}
