package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15230ev extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        C24750yX.A0I(c0Ix, dataOutput);
        dataOutput.writeLong(c0Ix.wifiScanCount);
        dataOutput.writeLong(c0Ix.coarseTimeMs);
        dataOutput.writeLong(c0Ix.mediumTimeMs);
        dataOutput.writeLong(c0Ix.fineTimeMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0Ix c0Ix = (C0Ix) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0Ix, dataInput);
        c0Ix.wifiScanCount = dataInput.readLong();
        c0Ix.coarseTimeMs = dataInput.readLong();
        c0Ix.mediumTimeMs = dataInput.readLong();
        c0Ix.fineTimeMs = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 6566077622105075903L;
    }
}
