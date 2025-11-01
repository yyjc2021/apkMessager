package p000X;

/* renamed from: X.Ptn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52811Ptn {
    public int A00;
    public C6NK A01;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C52811Ptn c52811Ptn = (C52811Ptn) obj;
        if (this.A00 == c52811Ptn.A00) {
            return this.A01.equals(c52811Ptn.A01);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }
}
