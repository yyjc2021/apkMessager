package p000X;

/* loaded from: classes6.dex */
public final class BR8 extends C0JW {

    /* renamed from: $t */
    public final int f1057$t = 1;
    public final long A00;
    public final long A01;
    public final String A02;
    public final String A03;

    public BR8(long j, String str, long j2, String str2) {
        this.A00 = j;
        this.A02 = str;
        this.A01 = j2;
        this.A03 = str2;
    }

    public boolean equals(Object obj) {
        if (1 - this.f1057$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BR8)) {
            return false;
        }
        BR8 br8 = (BR8) obj;
        return br8.f1057$t == 1 && this.A00 == br8.A00 && C24750yX.areEqual(this.A02, br8.A02) && this.A01 == br8.A01 && C24750yX.areEqual(this.A03, br8.A03);
    }

    public int hashCode() {
        if (1 - this.f1057$t != 0) {
            return super.hashCode();
        }
        return AbstractC93734aB.A05(this.A03, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A02, AnonymousClass002.A00(this.A00))));
    }
}
