package p000X;

/* renamed from: X.0rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21620rx {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C21620rx) {
                C21620rx c21620rx = (C21620rx) obj;
                if (!c21620rx.A00.equals(this.A00) || !c21620rx.A01.equals(this.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
