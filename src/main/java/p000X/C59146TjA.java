package p000X;

/* renamed from: X.TjA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59146TjA implements EB3 {
    @Override // p000X.EB3
    public void A67(SeV seV, byte[] bArr, int i, int i2) {
        int i3 = EnumC56747SUf.A07.value;
        byte bA00 = (byte) JFD.A00(C0RG.A01);
        byte[] bArr2 = seV.A00;
        bArr2[i3] = bA00;
        bArr2[EnumC56747SUf.A03.value] = bArr[0];
        bArr2[EnumC56747SUf.A04.value] = bArr[1];
        bArr2[EnumC56747SUf.A05.value] = bArr[2];
        bArr2[EnumC56747SUf.A06.value] = bArr[3];
        bArr2[EnumC56747SUf.A02.value] = (byte) i;
        bArr2[EnumC56747SUf.A08.value] = (byte) i2;
    }

    @Override // p000X.EB3
    public byte[] ALL(int i) {
        byte[] bArr = new byte[EnumC56744SUc.A00.size()];
        bArr[EnumC56744SUc.A06.value] = (byte) JFD.A00(C0RG.A0Y);
        byte[] bArr2 = {(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
        bArr[EnumC56744SUc.A02.value] = bArr2[0];
        bArr[EnumC56744SUc.A03.value] = bArr2[1];
        bArr[EnumC56744SUc.A04.value] = bArr2[2];
        bArr[EnumC56744SUc.A05.value] = bArr2[3];
        return bArr;
    }

    @Override // p000X.EB3
    public int Aee(SeV seV) {
        return seV.A00[EnumC56747SUf.A02.value];
    }

    @Override // p000X.EB3
    public int Awa(SeV seV) {
        int i = EnumC56744SUc.A02.value;
        byte[] bArr = seV.A00;
        return AbstractC56226RyZ.A0O(bArr, EnumC56744SUc.A05.value, bArr[i], bArr[EnumC56744SUc.A03.value], bArr[EnumC56744SUc.A04.value]);
    }

    @Override // p000X.EB3
    public int AyU(SeV seV) {
        int i = EnumC56747SUf.A03.value;
        byte[] bArr = seV.A00;
        return AbstractC56226RyZ.A0O(bArr, EnumC56747SUf.A06.value, bArr[i], bArr[EnumC56747SUf.A04.value], bArr[EnumC56747SUf.A05.value]);
    }

    @Override // p000X.EB3
    public int Azz() {
        return EnumC56747SUf.A00.size();
    }

    @Override // p000X.EB3
    public int B5P(SeV seV) {
        return seV.A00[1];
    }

    @Override // p000X.EB3
    public int BKP(SeV seV) {
        return seV.A00[EnumC56747SUf.A08.value];
    }

    @Override // p000X.EB3
    public Integer BkE(SeV seV) {
        byte b = seV.A00[0];
        return b != 0 ? b != 1 ? b != 2 ? b != 3 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N : C0RG.A0C : C0RG.A01;
    }
}
