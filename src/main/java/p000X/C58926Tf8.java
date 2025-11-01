package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Tf8 */
/* loaded from: classes11.dex */
public final class C58926Tf8 implements U86 {
    public float A00;
    public int[] A01;

    public C58926Tf8(int i) {
    }

    @Override // p000X.U86
    public void AMd(int i, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 0);
        this.A00 = TW3.A01(byteBuffer, i, 0);
        int[] iArrA09 = TW3.A09(byteBuffer, i, 1);
        if (iArrA09 == null) {
            throw AnonymousClass001.A0L("bitmap indices cannot be null");
        }
        this.A01 = iArrA09;
    }

    public C58926Tf8() {
    }
}
