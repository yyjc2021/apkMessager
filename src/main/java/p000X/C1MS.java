package p000X;

/* renamed from: X.1MS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1MS implements C45B {
    public static C1MS A04;
    public int A00;
    public Integer A01;
    public String A02;
    public boolean A03;

    public static synchronized C1MS A00(C4L1 c4l1, boolean z) {
        if (A04 == null) {
            C1MS c1ms = new C1MS();
            c1ms.A02 = C14050cv.A00();
            c1ms.A00 = 0;
            c1ms.A01 = C0RG.A00;
            c1ms.A03 = z;
            A04 = c1ms;
            c4l1.A02.registerObserver(c1ms);
        }
        return A04;
    }

    public synchronized String A01() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append("UFS");
        sb.append("-");
        sb.append(this.A02);
        sb.append("-");
        sb.append(1 - this.A01.intValue() != 0 ? "fg" : "bg");
        sb.append("-");
        sb.append(this.A00);
        return sb.toString();
    }

    @Override // p000X.C45B
    public void DK7() {
    }

    @Override // p000X.C45B
    public synchronized void DK8(C1PK c1pk) {
        if (this.A03) {
            this.A00++;
        }
    }

    @Override // p000X.C45B
    public void DK9() {
    }

    @Override // p000X.C45B
    public synchronized void onBackground() {
        this.A00++;
        this.A01 = C0RG.A01;
    }

    @Override // p000X.C45B
    public synchronized void onForeground() {
        this.A00++;
        this.A01 = C0RG.A00;
    }
}
