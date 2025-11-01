package p000X;

/* renamed from: X.SlG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57317SlG {
    public float A00;
    public float A01;
    public float A02;
    public float A03;

    public final void A00(float f, float f2, float f3, float f4) {
        this.A01 = Math.max(f, this.A01);
        this.A03 = Math.max(f2, this.A03);
        this.A02 = Math.min(f3, this.A02);
        this.A00 = Math.min(f4, this.A00);
    }

    public final boolean A01() {
        return C18O.A1S((this.A01 > this.A02 ? 1 : (this.A01 == this.A02 ? 0 : -1))) | (this.A03 >= this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A17("MutableRect(", C4T9.A00(this.A01), ", ", C4T9.A00(this.A03), ", ", C4T9.A00(this.A02), ", ", C4T9.A00(this.A00));
    }
}
