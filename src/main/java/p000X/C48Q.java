package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.48Q */
/* loaded from: classes3.dex */
public abstract class C48Q implements C4EX {
    public static final C36801iO A03 = new C36801iO(C0RG.A00, null);
    public C475727j A00;
    public C4G2 A01;
    public final Executor A02;

    public C48Q(Executor executor) {
        C24750yX.A0G(executor, 1);
        this.A02 = executor;
        this.A01 = new C36821iQ();
    }

    public static final void A01(C36801iO c36801iO, final C48Q c48q, final Object obj, final int i) {
        final C2AH c2ahA03 = c48q.A03(c36801iO, obj);
        Executor executor = c48q.A02;
        executor.execute(new Runnable() { // from class: X.4mN
            public static final String __redex_internal_original_name = "AbstractListenableFutureFbLoader$postOnLoadingAsync$1";

            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A01.CD3(c2ahA03, obj);
            }
        });
        C45I c45i = new C45I() { // from class: X.4mQ
            @Override // p000X.C45I
            public /* bridge */ /* synthetic */ void A02(Object obj2) {
                C36801iO c36801iO2 = (C36801iO) obj2;
                C24750yX.A0G(c36801iO2, 0);
                C48Q c48q2 = this.A01;
                Object obj3 = obj;
                int i2 = i;
                c48q2.A00 = null;
                C4G2 c4g2 = c48q2.A01;
                Object obj4 = c36801iO2.A01;
                c4g2.CHR(obj3, obj4);
                if (c36801iO2.A00 == C0RG.A0C) {
                    c48q2.A05();
                    c48q2.A01.CCl(obj3, obj4);
                } else if (i2 < 2) {
                    C48Q.A01(c36801iO2, c48q2, obj3, i2 + 1);
                } else {
                    c48q2.A05();
                    c48q2.A01.CCM(obj3, new Exception("Too many attempts"));
                }
            }

            @Override // p000X.C45I
            public void A03(Throwable th) {
                C24750yX.A0G(th, 0);
                C48Q c48q2 = this.A01;
                c48q2.A00 = null;
                c48q2.A05();
                c48q2.A01.CCM(obj, th);
            }
        };
        c48q.A00 = new C475727j(c45i, c2ahA03);
        C1E6.A0E(c45i, c2ahA03, executor);
    }

    public abstract C36801iO A02(Object obj);

    public C2AH A03(C36801iO c36801iO, Object obj) {
        return C2AA.A02(new C4NM(C100364mM.A00), A04(obj), C1E5.A01);
    }

    public ListenableFuture A04(Object obj) {
        throw new IllegalStateException();
    }

    public void A05() {
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            this.A00 = null;
            c475727j.A00(false);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        if (c4g2 == null) {
            c4g2 = new C36821iQ();
        }
        this.A01 = c4g2;
    }

    @Override // p000X.C4EX
    public void DCN(final Object obj) {
        AEA();
        C36801iO c36801iOA02 = A02(obj);
        if (c36801iOA02 == null) {
            throw AnonymousClass001.A0O();
        }
        Integer num = c36801iOA02.A00;
        if (num != C0RG.A00) {
            final Object obj2 = c36801iOA02.A01;
            final boolean z = num == C0RG.A0C;
            this.A02.execute(new Runnable() { // from class: X.5Fl
                public static final String __redex_internal_original_name = "AbstractListenableFutureFbLoader$postCachedResult$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C48Q c48q = this.A00;
                    C4G2 c4g2 = c48q.A01;
                    Object obj3 = obj;
                    Object obj4 = obj2;
                    c4g2.CHR(obj3, obj4);
                    if (z) {
                        c48q.A01.CCl(obj3, obj4);
                    }
                }
            });
            if (z) {
                return;
            }
        }
        A01(c36801iOA02, this, obj, 1);
    }
}
