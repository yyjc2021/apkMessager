package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.1q7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1q7 implements C4H8 {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final Set A04 = new CopyOnWriteArraySet();

    @NeverInline
    public static void A00(C1q7 c1q7) {
        if (c1q7.A01) {
            c1q7.A01 = false;
            c1q7.CJD();
        }
    }

    @NeverInline
    public static void A01(C1q7 c1q7) {
        if (c1q7.A03) {
            c1q7.A03 = false;
            c1q7.CJG();
        }
    }

    @NeverInline
    public static void A02(C1q7 c1q7) {
        if (c1q7.A02) {
            c1q7.A02 = false;
            c1q7.CJE();
        }
    }

    @Override // p000X.C4H8
    public void CJD() {
        if (this.A00 > 0) {
            this.A01 = true;
            return;
        }
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((C4H8) it.next()).CJD();
        }
    }

    @Override // p000X.C4H8
    @NeverInline
    public void CJE() {
        if (this.A00 > 0) {
            this.A02 = true;
            return;
        }
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((C4H8) it.next()).CJE();
        }
    }

    @Override // p000X.C4H8
    public void CJG() {
        if (this.A00 > 0) {
            this.A03 = true;
            return;
        }
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((C4H8) it.next()).CJG();
        }
    }
}
