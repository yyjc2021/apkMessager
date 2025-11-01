package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15290f1 extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        C24750yX.A0I(c0j5, dataOutput);
        dataOutput.writeInt(c0j5.mqttFullPowerTimeS);
        dataOutput.writeInt(c0j5.mqttLowPowerTimeS);
        dataOutput.writeLong(c0j5.mqttTxBytes);
        dataOutput.writeLong(c0j5.mqttRxBytes);
        dataOutput.writeInt(c0j5.mqttRequestCount);
        dataOutput.writeInt(c0j5.mqttWakeupCount);
        dataOutput.writeInt(c0j5.ligerFullPowerTimeS);
        dataOutput.writeInt(c0j5.ligerLowPowerTimeS);
        dataOutput.writeLong(c0j5.ligerTxBytes);
        dataOutput.writeLong(c0j5.ligerRxBytes);
        dataOutput.writeInt(c0j5.ligerRequestCount);
        dataOutput.writeInt(c0j5.ligerWakeupCount);
        dataOutput.writeInt(c0j5.proxygenActiveRadioTimeS);
        dataOutput.writeInt(c0j5.proxygenTailRadioTimeS);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0J5 c0j5 = (C0J5) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0j5, dataInput);
        c0j5.mqttFullPowerTimeS = dataInput.readInt();
        c0j5.mqttLowPowerTimeS = dataInput.readInt();
        c0j5.mqttTxBytes = dataInput.readLong();
        c0j5.mqttRxBytes = dataInput.readLong();
        c0j5.mqttRequestCount = dataInput.readInt();
        c0j5.mqttWakeupCount = dataInput.readInt();
        c0j5.ligerFullPowerTimeS = dataInput.readInt();
        c0j5.ligerLowPowerTimeS = dataInput.readInt();
        c0j5.ligerTxBytes = dataInput.readLong();
        c0j5.ligerRxBytes = dataInput.readLong();
        c0j5.ligerRequestCount = dataInput.readInt();
        c0j5.ligerWakeupCount = dataInput.readInt();
        c0j5.proxygenActiveRadioTimeS = dataInput.readInt();
        c0j5.proxygenTailRadioTimeS = dataInput.readInt();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -7207777727314674541L;
    }
}
