package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15190er extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        C24750yX.A0I(c09100Iv, dataOutput);
        dataOutput.writeLong(c09100Iv.rcharBytes);
        dataOutput.writeLong(c09100Iv.wcharBytes);
        dataOutput.writeLong(c09100Iv.syscrCount);
        dataOutput.writeLong(c09100Iv.syscwCount);
        dataOutput.writeLong(c09100Iv.readBytes);
        dataOutput.writeLong(c09100Iv.writeBytes);
        dataOutput.writeLong(c09100Iv.cancelledWriteBytes);
        dataOutput.writeLong(c09100Iv.majorFaults);
        dataOutput.writeLong(c09100Iv.blkIoTicks);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c09100Iv, dataInput);
        c09100Iv.rcharBytes = dataInput.readLong();
        c09100Iv.wcharBytes = dataInput.readLong();
        c09100Iv.syscrCount = dataInput.readLong();
        c09100Iv.syscwCount = dataInput.readLong();
        c09100Iv.readBytes = dataInput.readLong();
        c09100Iv.writeBytes = dataInput.readLong();
        c09100Iv.cancelledWriteBytes = dataInput.readLong();
        c09100Iv.majorFaults = dataInput.readLong();
        c09100Iv.blkIoTicks = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -3940877017738808059L;
    }
}
