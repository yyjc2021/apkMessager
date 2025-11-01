package p000X;

/* renamed from: X.Trj */
/* loaded from: classes11.dex */
public final class C59527Trj implements OXF {
    public C58543TMy A00;
    public C59524Trg A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.OXF
    public void A5C(String str) {
        if (this.A02) {
            throw new C59884TzG("Cannot encode a second value in the ValueEncoderContext");
        }
        this.A02 = true;
        this.A01.A06(this.A00, str, this.A03);
    }

    @Override // p000X.OXF
    public void A5D(boolean z) {
        if (this.A02) {
            throw new C59884TzG("Cannot encode a second value in the ValueEncoderContext");
        }
        this.A02 = true;
        C59524Trg c59524Trg = this.A01;
        C59524Trg.A05(this.A00, c59524Trg, z ? 1 : 0, this.A03);
    }
}
