package p000X;

/* renamed from: X.34E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C34E extends C48K {
    public C30021Lv A00;

    @Override // p000X.C48K
    public int A02() {
        return 10;
    }

    @Override // p000X.C48K
    public void A05() {
        C30021Lv c30021Lv = this.A00;
        Object obj = c30021Lv.A01;
        synchronized (obj) {
            c30021Lv.A00 = false;
            obj.notifyAll();
        }
    }

    @Override // p000X.C48K
    public boolean A06() {
        C30021Lv c30021Lv = this.A00;
        synchronized (c30021Lv.A01) {
            c30021Lv.A00 = true;
        }
        return true;
    }
}
