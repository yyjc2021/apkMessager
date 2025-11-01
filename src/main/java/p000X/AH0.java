package p000X;

/* loaded from: classes5.dex */
public final class AH0 implements InterfaceC22177Ah5 {
    public int A00;
    public int A01;

    @Override // p000X.InterfaceC22177Ah5
    public C188358uM BBp() {
        return new C188358uM(this.A00, this.A01);
    }

    @Override // p000X.InterfaceC22177Ah5
    public void CDq(C44301x5 c44301x5, int i, int i2) {
        int i3 = this.A00;
        AbstractC53732aN.A03(c44301x5, i3 != 0 ? this.A01 / i3 : 1.0f, i, i2);
    }

    @Override // p000X.InterfaceC22177Ah5
    public float getAspectRatio() {
        int i = this.A00;
        if (i != 0) {
            return this.A01 / i;
        }
        return 1.0f;
    }
}
