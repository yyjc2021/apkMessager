package p000X;

/* renamed from: X.J9x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40328J9x {
    public int A00;
    public int A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40328J9x) {
                C40328J9x c40328J9x = (C40328J9x) obj;
                if (this.A01 != c40328J9x.A01 || this.A00 != c40328J9x.A00 || !C24750yX.areEqual(this.A02, c40328J9x.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Mention(startIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC44809L6o.A00(32));
        sbA0k.append(this.A00);
        sbA0k.append(", name=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
