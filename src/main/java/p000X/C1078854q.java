package p000X;

import android.util.Pair;

/* renamed from: X.54q */
/* loaded from: classes4.dex */
public final class C1078854q extends C4L0 {
    public final /* synthetic */ C1078254k A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1078854q(InterfaceC877346o interfaceC877346o, C1078254k c1078254k) {
        super(interfaceC877346o);
        this.A00 = c1078254k;
    }

    private void A00() {
        final Pair pair;
        C1078254k c1078254k = this.A00;
        synchronized (c1078254k) {
            pair = (Pair) c1078254k.A01.poll();
            if (pair == null) {
                c1078254k.A00--;
            }
        }
        if (pair != null) {
            c1078254k.A02.execute(new Runnable() { // from class: X.3Xm
                public static final String __redex_internal_original_name = "ThrottlingProducer$ThrottlerConsumer$1";

                @Override // java.lang.Runnable
                public void run() {
                    C1078254k c1078254k2 = this.A00;
                    Pair pair2 = pair;
                    c1078254k2.A00((InterfaceC877346o) pair2.first, (C4Hb) pair2.second);
                }
            });
        }
    }

    @Override // p000X.C4EF
    public void A03() {
        ((C4L0) this).A00.BtI();
        A00();
    }

    @Override // p000X.C4EF
    public void A05(Object obj, int i) {
        ((C4L0) this).A00.CHQ(obj, i);
        if ((i & 1) == 1) {
            A00();
        }
    }

    @Override // p000X.C4EF
    public void A06(Throwable th) {
        ((C4L0) this).A00.onFailure(th);
        A00();
    }
}
