package p000X;

/* renamed from: X.1zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45861zu {
    public static final AnonymousClass065 A02 = new AnonymousClass065(4);
    public int A00;
    public int A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C45861zu c45861zu = (C45861zu) obj;
                if (this.A01 != c45861zu.A01 || this.A00 != c45861zu.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A01 * 31) + this.A00;
    }
}
