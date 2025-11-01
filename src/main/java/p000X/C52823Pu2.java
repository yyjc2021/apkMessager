package p000X;

/* renamed from: X.Pu2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52823Pu2 {
    public Object A00;
    public QQ0 A01;
    public volatile boolean A02;

    public boolean equals(Object obj) {
        if (!(obj instanceof C52823Pu2)) {
            return false;
        }
        C52823Pu2 c52823Pu2 = (C52823Pu2) obj;
        return this.A00 == c52823Pu2.A00 && this.A01.equals(c52823Pu2.A01);
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01.A02, this.A00.hashCode());
    }
}
