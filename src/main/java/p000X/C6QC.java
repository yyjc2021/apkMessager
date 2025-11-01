package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QC extends C7JE implements InterfaceC162237iP {
    public float A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162237iP
    public void AMd(int i, ByteBuffer byteBuffer) {
        int iA00 = C6Q8.A00(byteBuffer, i, 0);
        this.A00 = iA00 != 0 ? byteBuffer.getFloat(iA00) : -1.0f;
        float[] fArrA05 = C6Q8.A05(byteBuffer, i, 1);
        if (fArrA05 != null) {
            ((C7JE) this).A00 = fArrA05;
            float[] fArrA052 = C6Q8.A05(byteBuffer, i, 2);
            if (fArrA052 != null) {
                ((C7Pn) this).A00 = fArrA052;
                C7QW[] c7qwArr = (C7QW[]) C6Q8.A06(C6QG.class, byteBuffer, i, 3);
                if (c7qwArr != null) {
                    this.A01 = c7qwArr;
                }
            }
        }
    }
}
