package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0en, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15150en extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Io c0Io = (C0Io) abstractC14600ds;
        C24750yX.A0I(c0Io, dataOutput);
        dataOutput.writeDouble(c0Io.userTimeS);
        dataOutput.writeDouble(c0Io.systemTimeS);
        dataOutput.writeDouble(c0Io.childUserTimeS);
        dataOutput.writeDouble(c0Io.childSystemTimeS);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0Io c0Io = (C0Io) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0Io, dataInput);
        c0Io.userTimeS = dataInput.readDouble();
        c0Io.systemTimeS = dataInput.readDouble();
        c0Io.childUserTimeS = dataInput.readDouble();
        c0Io.childSystemTimeS = dataInput.readDouble();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 2353414016265691865L;
    }
}
