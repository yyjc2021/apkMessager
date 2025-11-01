package p000X;

/* renamed from: X.R6b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54443R6b implements InterfaceC55999Ru2 {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public QPw A04;
    public C53554QNu A05;
    public C52376PmE A06;
    public boolean A07;
    public volatile EnumC52162Pdq A08;
    public volatile Boolean A09;

    public void A00(float[] fArr) {
        QPw qPw = this.A04;
        if (qPw != null) {
            float[] fArr2 = qPw.A02.A05;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        }
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Af8() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int Ajq() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55999Ru2
    public C52376PmE ArD() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55999Ru2
    public int B3o() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55999Ru2
    public EnumC52162Pdq BJs() {
        return this.A08;
    }

    @Override // p000X.InterfaceC55999Ru2
    public C53554QNu BOC() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BXs() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55999Ru2
    public Boolean BaT() {
        return this.A09;
    }

    @Override // p000X.InterfaceC55999Ru2
    public boolean BbE() {
        return false;
    }

    @Override // p000X.InterfaceC55999Ru2
    public QPw getTexture() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55999Ru2
    public long getTimestamp() {
        return this.A03;
    }
}
