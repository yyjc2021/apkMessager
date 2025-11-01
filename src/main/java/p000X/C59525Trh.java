package p000X;

/* renamed from: X.Trh */
/* loaded from: classes11.dex */
public final class C59525Trh implements OXF {
    public C59522Tre A00;
    public C58543TMy A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.OXF
    public final void A5C(String str) {
        if (this.A02) {
            throw new C59884TzG("Cannot encode a second value in the ValueEncoderContext");
        }
        this.A02 = true;
        this.A00.A06(this.A01, str, this.A03);
    }

    @Override // p000X.OXF
    public final void A5D(boolean z) {
        if (this.A02) {
            throw new C59884TzG("Cannot encode a second value in the ValueEncoderContext");
        }
        this.A02 = true;
        this.A00.A05(this.A01, z ? 1 : 0, this.A03);
    }
}
