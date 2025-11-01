package p000X;

import android.util.Pair;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3Qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71633Qy implements InterfaceC88784By {
    public static final Throwable A05 = new Throwable() { // from class: X.3bQ
    };
    public static final Map A06 = AnonymousClass001.A0w();
    public final InterfaceC88784By A00;
    public final Queue A01;
    public final AtomicInteger A02;
    public final double A03;
    public final boolean A04;

    @NeverInline
    public C71633Qy(InterfaceC88784By interfaceC88784By, double d, boolean z) {
        this.A00 = interfaceC88784By;
        this.A04 = z;
        this.A03 = d;
        A06.put("failure_reason", "dropped_prefetch");
        this.A02 = new AtomicInteger();
        this.A01 = C18N.A11();
    }

    public static final void A00(C71633Qy c71633Qy) {
        AtomicInteger atomicInteger = c71633Qy.A02;
        if (atomicInteger.decrementAndGet() < 1) {
            do {
                Pair pair = (Pair) c71633Qy.A01.poll();
                if (pair == null) {
                    return;
                }
                InterfaceC88784By interfaceC88784By = c71633Qy.A00;
                Object obj = pair.first;
                C24750yX.A0B(obj);
                Object obj2 = pair.second;
                C24750yX.A0B(obj2);
                interfaceC88784By.CjS((InterfaceC877346o) obj, (C4Hb) obj2);
            } while (atomicInteger.get() < 1);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        ?? A0V = C24750yX.A0V(interfaceC877346o, c4Hb);
        InterfaceC90394Jt interfaceC90394Jt = ((C46J) c4Hb).A05;
        interfaceC90394Jt.CMi(c4Hb, "ThrottlingNetworkFetchProducer");
        double d = this.A03;
        if (d > 0.0d && c4Hb.BaC() && Math.random() < d) {
            Throwable th = A05;
            interfaceC90394Jt.CMe(c4Hb, "ThrottlingNetworkFetchProducer", th, A06);
            interfaceC877346o.onFailure(th);
            return;
        }
        if (!this.A04) {
            interfaceC90394Jt.CMg(c4Hb, "ThrottlingNetworkFetchProducer", null);
        } else if (!c4Hb.BaC()) {
            this.A02.getAndIncrement();
            interfaceC90394Jt.CMg(c4Hb, "ThrottlingNetworkFetchProducer", null);
            this.A00.CjS(new C4EF(interfaceC877346o) { // from class: X.32S
                public final InterfaceC877346o A00;

                {
                    this.A00 = interfaceC877346o;
                }

                @Override // p000X.C4EF
                public void A03() {
                    C71633Qy.A00(this.A01);
                    this.A00.BtI();
                }

                @Override // p000X.C4EF
                public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                    C71633Qy.A00(this.A01);
                    this.A00.CHQ(obj, i);
                }

                @Override // p000X.C4EF
                public void A06(Throwable th2) {
                    C24750yX.A0G(th2, 0);
                    C71633Qy.A00(this.A01);
                    this.A00.onFailure(th2);
                }

                @Override // p000X.C4EF, p000X.InterfaceC877346o
                public void CMz(float f) {
                    this.A00.CMz(f);
                }
            }, c4Hb);
            return;
        } else {
            interfaceC90394Jt.CMg(c4Hb, "ThrottlingNetworkFetchProducer", null);
            if (this.A02.get() >= A0V) {
                this.A01.add(Pair.create(interfaceC877346o, c4Hb));
                return;
            }
        }
        this.A00.CjS(interfaceC877346o, c4Hb);
    }
}
