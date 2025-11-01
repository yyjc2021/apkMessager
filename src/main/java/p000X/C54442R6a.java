package p000X;

/* renamed from: X.R6a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54442R6a implements InterfaceC55999Ru2 {
    public InterfaceC55999Ru2 A00;
    public final C51791P2w A01 = new C51791P2w();

    public void A00(float f, float f2, float f3, int i, int i2, int i3, int i4) {
        C51791P2w c51791P2w = this.A01;
        if (c51791P2w.A05 == i && c51791P2w.A06 == i2 && c51791P2w.A04 == i3 && c51791P2w.A03 == i4 && c51791P2w.A01 == f && c51791P2w.A02 == f2 && c51791P2w.A00 == f3) {
            return;
        }
        c51791P2w.A05 = i;
        c51791P2w.A06 = i2;
        c51791P2w.A04 = i3;
        c51791P2w.A03 = i4;
        c51791P2w.A01 = f;
        c51791P2w.A02 = f2;
        c51791P2w.A00 = f3;
        ((AbstractC54072Qnj) c51791P2w).A01 = true;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Af8() {
        return this.A00.Af8();
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Ajq() {
        return this.A00.Ajq();
    }

    @Override // p000X.InterfaceC55999Ru2
    public C52376PmE ArD() {
        return this.A00.ArD();
    }

    @Override // p000X.InterfaceC55999Ru2
    public int B3o() {
        return this.A00.B3o();
    }

    @Override // p000X.InterfaceC55999Ru2
    public EnumC52162Pdq BJs() {
        return this.A00.BJs();
    }

    @Override // p000X.InterfaceC55999Ru2
    public C53554QNu BOC() {
        C53554QNu c53554QNuBOC = this.A00.BOC();
        if (c53554QNuBOC != null) {
            C51791P2w c51791P2w = this.A01;
            c51791P2w.A0B(c53554QNuBOC.A03);
            int i = c53554QNuBOC.A01;
            int i2 = c53554QNuBOC.A00;
            c51791P2w.A0A(i, i2, i, i2, 0, false, false);
        }
        return this.A01.A09();
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BXs() {
        return this.A00.BXs();
    }

    @Override // p000X.InterfaceC55999Ru2
    public Boolean BaT() {
        return this.A00.BaT();
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BbE() {
        return this.A00.BbE();
    }

    @Override // p000X.InterfaceC55999Ru2
    public QPw getTexture() {
        return this.A00.getTexture();
    }

    @Override // p000X.InterfaceC55999Ru2
    public long getTimestamp() {
        return this.A00.getTimestamp();
    }
}
