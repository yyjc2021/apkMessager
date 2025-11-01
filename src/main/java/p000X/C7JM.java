package p000X;

/* renamed from: X.7JM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JM extends C0JW {
    public final int A00;
    public final long A01;
    public final C6FS A02;
    public final String A03;

    public C7JM(C6FS c6fs, String str, int i, long j) {
        this.A01 = j;
        this.A02 = c6fs;
        this.A03 = str;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7JM) {
                C7JM c7jm = (C7JM) obj;
                if (this.A01 != c7jm.A01 || this.A02 != c7jm.A02 || !C24750yX.areEqual(this.A03, c7jm.A03) || this.A00 != c7jm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A02, ((int) this.A01) * 31)) + this.A00;
    }
}
