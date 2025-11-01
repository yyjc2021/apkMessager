package p000X;

/* renamed from: X.6JQ */
/* loaded from: classes4.dex */
public final class C6JQ {
    public static final C6JQ A0D = new C6JQ(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, false);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final String A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C6JQ(String str, int i, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z, boolean z2) {
        this.A03 = j;
        this.A00 = i;
        this.A07 = j2;
        this.A06 = j3;
        this.A08 = j4;
        this.A02 = j5;
        this.A09 = j6;
        this.A01 = j7;
        this.A0B = z;
        this.A04 = j8;
        this.A05 = j9;
        this.A0C = z2;
        this.A0A = str;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C6JQ) {
                C6JQ c6jq = (C6JQ) obj;
                if (c6jq.A03 != this.A03 || c6jq.A00 != this.A00 || c6jq.A07 != this.A07 || c6jq.A06 != this.A06 || c6jq.A08 != this.A08 || c6jq.A02 != this.A02 || c6jq.A09 != this.A09 || c6jq.A01 != this.A01 || c6jq.A0B != this.A0B || c6jq.A04 != this.A04 || c6jq.A05 != this.A05 || c6jq.A0C != this.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A05, AnonymousClass002.A01(this.A04, (AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A09, AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A08, AnonymousClass002.A01(this.A06, AnonymousClass002.A01(this.A07, AnonymousClass002.A01(this.A00, AnonymousClass002.A00(this.A03)))))))) + ((int) AbstractC93754aD.A07(this.A0B ? 1 : 0))) * 31)) + ((int) (this.A0C ? 1L : 0L));
    }
}
