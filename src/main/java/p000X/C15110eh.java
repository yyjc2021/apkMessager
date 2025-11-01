package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15110eh extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        C24750yX.A0I(c0Ij, dataOutput);
        dataOutput.writeLong(c0Ij.cameraOpenTimeMs);
        dataOutput.writeLong(c0Ij.cameraPreviewTimeMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0Ij, dataInput);
        c0Ij.cameraOpenTimeMs = dataInput.readLong();
        c0Ij.cameraPreviewTimeMs = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -5544646103548483595L;
    }
}
