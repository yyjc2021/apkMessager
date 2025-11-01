package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15120ei extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0DQ c0dq = (C0DQ) abstractC14600ds;
        C24750yX.A0I(c0dq, dataOutput);
        dataOutput.writeLong(c0dq.connectedCount);
        dataOutput.writeLong(c0dq.disconnectedCount);
        dataOutput.writeLong(c0dq.sendBytes);
        dataOutput.writeLong(c0dq.sendCount);
        dataOutput.writeLong(c0dq.receiveBytes);
        dataOutput.writeLong(c0dq.receiveCount);
        dataOutput.writeLong(c0dq.connectedDuration);
        dataOutput.writeLong(c0dq.misfiredEventCounts);
        dataOutput.writeInt(c0dq.chatdActiveRadioTimeS);
        dataOutput.writeInt(c0dq.chatdTailRadioTimeS);
        dataOutput.writeInt(c0dq.chatdRadioWakeupCount);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0DQ c0dq = (C0DQ) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0dq, dataInput);
        c0dq.connectedCount = dataInput.readLong();
        c0dq.disconnectedCount = dataInput.readLong();
        c0dq.sendBytes = dataInput.readLong();
        c0dq.sendCount = dataInput.readLong();
        c0dq.receiveBytes = dataInput.readLong();
        c0dq.receiveCount = dataInput.readLong();
        c0dq.connectedDuration = dataInput.readLong();
        c0dq.misfiredEventCounts = dataInput.readLong();
        c0dq.chatdActiveRadioTimeS = dataInput.readInt();
        c0dq.chatdTailRadioTimeS = dataInput.readInt();
        c0dq.chatdRadioWakeupCount = dataInput.readInt();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 4541201129968372895L;
    }
}
