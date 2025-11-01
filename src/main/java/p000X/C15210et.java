package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15210et extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0JC c0jc = (C0JC) abstractC14600ds;
        C24750yX.A0I(c0jc, dataOutput);
        dataOutput.writeLong(c0jc.numLocalMessagesSent);
        dataOutput.writeLong(c0jc.localSendLatencySum);
        dataOutput.writeLong(c0jc.numThreadViewsSelected);
        dataOutput.writeLong(c0jc.threadListToThreadViewLatencySum);
        dataOutput.writeLong(c0jc.lukeWarmStartLatency);
        dataOutput.writeLong(c0jc.warmStartLatency);
        dataOutput.writeLong(c0jc.chatHeadCollapsedDuration);
        dataOutput.writeLong(c0jc.chatHeadExpandedDuration);
        dataOutput.writeLong(c0jc.gamesActiveDuration);
        dataOutput.writeLong(c0jc.numUserTypingEvent);
        dataOutput.writeLong(c0jc.userTypingLatencySum);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0JC c0jc = (C0JC) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0jc, dataInput);
        c0jc.numLocalMessagesSent = dataInput.readLong();
        c0jc.localSendLatencySum = dataInput.readLong();
        c0jc.numThreadViewsSelected = dataInput.readLong();
        c0jc.threadListToThreadViewLatencySum = dataInput.readLong();
        c0jc.lukeWarmStartLatency = dataInput.readLong();
        c0jc.warmStartLatency = dataInput.readLong();
        c0jc.chatHeadCollapsedDuration = dataInput.readLong();
        c0jc.chatHeadExpandedDuration = dataInput.readLong();
        c0jc.gamesActiveDuration = dataInput.readLong();
        c0jc.numUserTypingEvent = dataInput.readLong();
        c0jc.userTypingLatencySum = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 857463512L;
    }
}
