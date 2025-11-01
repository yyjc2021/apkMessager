package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15260ey extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        C24750yX.A0I(c0Iz, dataOutput);
        dataOutput.writeLong(c0Iz.mobileBytesRx);
        dataOutput.writeLong(c0Iz.mobileBytesTx);
        dataOutput.writeLong(c0Iz.wifiBytesRx);
        dataOutput.writeLong(c0Iz.wifiBytesTx);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0Iz c0Iz = (C0Iz) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0Iz, dataInput);
        c0Iz.mobileBytesRx = dataInput.readLong();
        c0Iz.mobileBytesTx = dataInput.readLong();
        c0Iz.wifiBytesRx = dataInput.readLong();
        c0Iz.wifiBytesTx = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -2479634339626480691L;
    }
}
