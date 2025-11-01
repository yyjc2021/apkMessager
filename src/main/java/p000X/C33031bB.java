package p000X;

/* renamed from: X.1bB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C33031bB {
    public final boolean A00;
    public final Class A01;

    public C33031bB(Class cls, boolean z) {
        this.A01 = cls;
        this.A00 = z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C33031bB)) {
            return false;
        }
        C33031bB c33031bB = (C33031bB) obj;
        return c33031bB.A01.equals(this.A01) && c33031bB.A00 == this.A00;
    }

    public int hashCode() {
        return ((this.A01.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.A00).hashCode();
    }
}
