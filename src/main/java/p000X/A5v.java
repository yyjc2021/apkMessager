package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class A5v {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C195009Hp A03;
    public C0WC A04;
    public C0WF A05;
    public boolean A06;
    public boolean A07;

    public static final C28051Cd A00(A5v a5v, String str, boolean z) {
        return C18O.A0K(((C29071Hm) C273418w.A0D(a5v.A02)).A00("odnc_banner_status").A06(z ? "receiver/" : "sender/"), str);
    }

    public static final Long A01(A5v a5v) {
        return (Long) ((C195009Hp) a5v.A05.getValue()).A02;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.A5v) */
    public static final synchronized void A02(C195009Hp c195009Hp, A5v a5v) {
        synchronized (a5v) {
            if (a5v.A07) {
                a5v.A04.DG3(c195009Hp);
            } else {
                a5v.A03 = c195009Hp;
            }
        }
    }

    public static final void A03(A5v a5v, long j) {
        Integer numA00 = AbstractC203409kj.A00(A2d.A00((Integer) ((C195009Hp) a5v.A04.getValue()).A01) + 1);
        C195009Hp c195009Hp = (C195009Hp) a5v.A05.getValue();
        Long l = (Long) c195009Hp.A02;
        Integer num = (Integer) c195009Hp.A00;
        C18P.A1I(num, numA00);
        A02(new C195009Hp(num, numA00, l, (String) null), a5v);
        if (A2d.A02(numA00)) {
            return;
        }
        String strValueOf = String.valueOf(j);
        C48c c48cA0A = C273418w.A0A(a5v.A01);
        c48cA0A.Ck8(A00(a5v, strValueOf, false), A2d.A00(numA00));
        c48cA0A.commit();
    }

    public static final void A04(A5v a5v, String str, long j) {
        C0WF c0wf = a5v.A05;
        Integer numA00 = AbstractC203409kj.A00(A2d.A00((Integer) ((C195009Hp) c0wf.getValue()).A00) + 1);
        C195009Hp c195009Hp = (C195009Hp) c0wf.getValue();
        Long l = (Long) c195009Hp.A02;
        Integer num = (Integer) c195009Hp.A01;
        C18P.A1I(numA00, num);
        A02(new C195009Hp(numA00, num, l, str), a5v);
        if (A2d.A02(numA00)) {
            return;
        }
        String strValueOf = String.valueOf(j);
        C48c c48cA0A = C273418w.A0A(a5v.A01);
        c48cA0A.Ck8(A00(a5v, strValueOf, true), A2d.A00(numA00));
        c48cA0A.commit();
    }
}
