package p000X;

/* renamed from: X.7TD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TD {
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public int A04;
    public String A05;
    public String A06;
    public boolean A07;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A07 ? "ProcessCpu" : "ThreadCpu");
        sbA0k.append(" Exceeded -> Time: ");
        sbA0k.append((long) this.A00);
        sbA0k.append(", Proc CPU: ");
        sbA0k.append((long) this.A01);
        String str = this.A06;
        if (str != null) {
            sbA0k.append(", Thread1: ");
            sbA0k.append(str);
            sbA0k.append(", Thread1 CPU: ");
            sbA0k.append((long) this.A03);
        }
        String str2 = this.A05;
        if (str2 != null) {
            sbA0k.append(", Thread2: ");
            sbA0k.append(str2);
            sbA0k.append(", Thread2 CPU: ");
            sbA0k.append((long) this.A02);
        }
        sbA0k.append(", Streak: ");
        return AbstractC93734aB.A1A(sbA0k, this.A04);
    }
}
