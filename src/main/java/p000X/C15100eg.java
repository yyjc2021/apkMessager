package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0eg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15100eg extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C09040If c09040If = (C09040If) abstractC14600ds;
        C24750yX.A0I(c09040If, dataOutput);
        dataOutput.writeInt(c09040If.bleScanCount);
        dataOutput.writeLong(c09040If.bleScanDurationMs);
        dataOutput.writeInt(c09040If.bleOpportunisticScanCount);
        dataOutput.writeLong(c09040If.bleOpportunisticScanDurationMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C09040If c09040If = (C09040If) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c09040If, dataInput);
        c09040If.bleScanCount = dataInput.readInt();
        c09040If.bleScanDurationMs = dataInput.readLong();
        c09040If.bleOpportunisticScanCount = dataInput.readInt();
        c09040If.bleOpportunisticScanDurationMs = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -4085774432413599882L;
    }
}
