package p000X;

/* renamed from: X.Tj9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59145Tj9 implements EB3 {
    @Override // p000X.EB3
    public void A67(SeV seV, byte[] bArr, int i, int i2) {
        int i3 = EnumC56746SUe.A03.value;
        byte b = bArr[0];
        byte[] bArr2 = seV.A00;
        bArr2[i3] = b;
        bArr2[EnumC56746SUe.A04.value] = bArr[1];
        bArr2[EnumC56746SUe.A05.value] = bArr[2];
        bArr2[EnumC56746SUe.A06.value] = bArr[3];
        bArr2[EnumC56746SUe.A02.value] = (byte) i;
        bArr2[EnumC56746SUe.A07.value] = (byte) i2;
    }

    @Override // p000X.EB3
    public byte[] ALL(int i) {
        throw AnonymousClass001.A0q("Image received ack not supported in V1");
    }

    @Override // p000X.EB3
    public int Aee(SeV seV) {
        return seV.A00[EnumC56746SUe.A02.value];
    }

    @Override // p000X.EB3
    public int Awa(SeV seV) {
        throw AnonymousClass001.A0q("Image received ack not supported in V1");
    }

    @Override // p000X.EB3
    public int AyU(SeV seV) {
        int i = EnumC56746SUe.A03.value;
        byte[] bArr = seV.A00;
        return AbstractC56226RyZ.A0O(bArr, EnumC56746SUe.A06.value, bArr[i], bArr[EnumC56746SUe.A04.value], bArr[EnumC56746SUe.A05.value]);
    }

    @Override // p000X.EB3
    public int Azz() {
        return EnumC56746SUe.A00.size();
    }

    @Override // p000X.EB3
    public int B5P(SeV seV) {
        throw AnonymousClass001.A0q("Photo count and Peer sharing actions not supported in V1");
    }

    @Override // p000X.EB3
    public int BKP(SeV seV) {
        return seV.A00[EnumC56746SUe.A07.value];
    }

    @Override // p000X.EB3
    public Integer BkE(SeV seV) {
        return C0RG.A01;
    }
}
