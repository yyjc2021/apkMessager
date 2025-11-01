package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15310f3 extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 1224L;
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0CE c0ce = (C0CE) abstractC14600ds;
        C24750yX.A0I(c0ce, dataOutput);
        dataOutput.writeDouble(c0ce.total.powerMah);
        dataOutput.writeLong(c0ce.total.activeTimeMs);
        dataOutput.writeLong(c0ce.total.wakeUpTimeMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0CE c0ce = (C0CE) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0ce, dataInput);
        c0ce.total.powerMah = dataInput.readDouble();
        c0ce.total.activeTimeMs = dataInput.readLong();
        c0ce.total.wakeUpTimeMs = dataInput.readLong();
        return zA0V;
    }
}
