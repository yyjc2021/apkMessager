package p000X;

/* renamed from: X.2fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56262fE {
    public final C0AF A00;

    public C56262fE(int i) {
        this.A00 = new C0AF(i);
    }

    public final int[] A00() {
        C0AF c0af = this.A00;
        int iA00 = c0af.A00();
        int[] iArr = new int[iA00];
        for (int i = 0; i < iA00; i++) {
            iArr[i] = c0af.A01 ? c0af.A02(i) : c0af.A02[i];
        }
        return iArr;
    }

    public C56262fE() {
        this.A00 = new C0AF(10);
    }
}
