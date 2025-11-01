package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHC extends C55P implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        byte[] bArrA07 = TW3.A07(byteBuffer, i, 0);
        if (bArrA07 == null) {
            throw AnonymousClass001.A0L("manifest cannot be null");
        }
        this.A03 = bArrA07;
        this.A01 = (C58363TBp) TW3.A03(SH7.class, byteBuffer, i, 1);
        AbstractC57168Sha[] abstractC57168ShaArr = (AbstractC57168Sha[]) TW3.A0A(SHL.class, byteBuffer, i, 2);
        if (abstractC57168ShaArr == null) {
            throw AnonymousClass001.A0L("scenes cannot be null");
        }
        this.A05 = abstractC57168ShaArr;
        int iA02 = TW3.A02(byteBuffer, i, 3);
        this.A00 = iA02 != 0 ? byteBuffer.getInt(iA02) : 0;
        TW3.A06(byteBuffer, i, 4);
        this.A04 = (Tf9[]) TW3.A0A(Tf9.class, byteBuffer, i, 5);
        this.A02 = AnonymousClass001.A0w();
        for (AbstractC57168Sha abstractC57168Sha : this.A05) {
            abstractC57168Sha.A02.A02(this.A02, this.A04);
        }
    }
}
