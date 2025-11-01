package p000X;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class Tf9 implements U86 {
    public byte[] A00;
    public int[] A01;
    public AbstractC56263RzF[] A02;

    public Tf9(int i) {
    }

    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        String strA06 = TW3.A06(byteBuffer, i, 0);
        if (strA06 == null || strA06.isEmpty()) {
            throw AnonymousClass001.A0L("variable name cannot be null");
        }
        int[] iArrA09 = TW3.A09(byteBuffer, i, 1);
        if (iArrA09 == null) {
            throw AnonymousClass001.A0L("variable layerIds array cannot be null");
        }
        this.A01 = iArrA09;
        this.A02 = new AbstractC56263RzF[iArrA09.length];
        byte[] bArrA07 = TW3.A07(byteBuffer, i, 2);
        if (bArrA07 == null) {
            throw AnonymousClass001.A0L("variable props array cannot be null");
        }
        this.A00 = bArrA07;
    }

    public Tf9() {
    }
}
