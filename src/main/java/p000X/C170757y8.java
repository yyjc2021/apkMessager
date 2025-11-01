package p000X;

/* renamed from: X.7y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170757y8 {
    public int A00;
    public final C170657xx A01;

    public C170757y8(C170657xx c170657xx, int i) {
        this.A00 = i;
        this.A01 = c170657xx;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C170757y8) && C24750yX.areEqual(((C170757y8) obj).A01, this.A01);
    }

    public int hashCode() {
        return this.A01.hashCode();
    }
}
