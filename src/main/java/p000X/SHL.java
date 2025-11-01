package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class SHL extends AbstractC57168Sha implements U86 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA02 = TW3.A02(byteBuffer, i, 0);
        if (iA02 != 0) {
            byteBuffer.getInt(iA02);
        }
        Sf3 sf3 = (Sf3) TW3.A04(SHM.class, byteBuffer, i, 1);
        if (sf3 == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(1598));
        }
        this.A03 = sf3;
        this.A01 = TW3.A01(byteBuffer, i, 2);
        this.A00 = TW3.A01(byteBuffer, i, 3);
        AbstractC56263RzF abstractC56263RzF = (AbstractC56263RzF) TW3.A03(SHE.class, byteBuffer, i, 4);
        if (abstractC56263RzF == null) {
            throw AnonymousClass001.A0L(AbstractC93724aA.A00(1560));
        }
        this.A02 = abstractC56263RzF;
        this.A04 = (SgE[]) TW3.A0A(SHI.class, byteBuffer, i, 5);
    }
}
