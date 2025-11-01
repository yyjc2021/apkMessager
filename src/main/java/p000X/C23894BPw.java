package p000X;

/* renamed from: X.BPw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23894BPw extends C0JW {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23894BPw) {
                C23894BPw c23894BPw = (C23894BPw) obj;
                if (!C24750yX.areEqual(this.A00, c23894BPw.A00) || !C24750yX.areEqual(this.A01, c23894BPw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }
}
