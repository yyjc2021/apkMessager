package p000X;

/* renamed from: X.0e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14730e5 {
    public long A00;
    public long A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C14730e5 c14730e5 = (C14730e5) obj;
                if (this.A00 != c14730e5.A00 || this.A01 != c14730e5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.A01, AnonymousClass002.A00(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DirectoryMetrics{numReads=");
        sbA0k.append(this.A00);
        sbA0k.append(", numWrites=");
        return AnonymousClass002.A09(sbA0k, this.A01);
    }
}
