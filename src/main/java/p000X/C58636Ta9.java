package p000X;

/* renamed from: X.Ta9 */
/* loaded from: classes11.dex */
public final class C58636Ta9 implements InterfaceC60084U7b {
    public float A00;

    @Override // p000X.InterfaceC60084U7b
    public int A87(EnumC56738STv enumC56738STv, int i, int i2) {
        return AbstractC36435HSq.A0A(AbstractC36435HSq.A01(i2 - i), 1.0f + (enumC56738STv == EnumC56738STv.A02 ? this.A00 : (-1.0f) * this.A00));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58636Ta9) && Float.compare(this.A00, ((C58636Ta9) obj).A00) == 0);
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("Horizontal(bias=");
        sbA0n.append(f);
        return AnonymousClass001.A0g(sbA0n, ')');
    }
}
