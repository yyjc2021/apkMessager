package p000X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.64g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1286164g {
    public static int A08;
    public double A00;
    public C51902Rt A02;
    public final C1286264h A04 = new C1286264h();
    public final C1286264h A05 = new C1286264h();
    public final C1286264h A06 = new C1286264h();
    public boolean A03 = true;
    public double A01 = 0.0d;
    public final CopyOnWriteArraySet A07 = new CopyOnWriteArraySet();

    public C1286164g() {
        A08++;
        this.A02 = C51902Rt.A02;
    }

    public void A00(double d) {
        if (this.A00 == d && A01()) {
            return;
        }
        this.A00 = d;
        Iterator it = this.A07.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("onSpringEndStateChange");
        }
    }

    public boolean A01() {
        C1286264h c1286264h = this.A04;
        if (Math.abs(c1286264h.A01) <= 0.005d) {
            return Math.abs(this.A00 - c1286264h.A00) <= 0.005d || this.A02.A01 == 0.0d;
        }
        return false;
    }
}
