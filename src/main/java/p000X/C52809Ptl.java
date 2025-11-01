package p000X;

/* renamed from: X.Ptl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52809Ptl {
    public C6NK A00;
    public Exception A01;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C52809Ptl c52809Ptl = (C52809Ptl) obj;
        if (this.A00.equals(c52809Ptl.A00)) {
            return this.A01.equals(c52809Ptl.A01);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }
}
