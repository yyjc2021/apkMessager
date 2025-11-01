package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15270ez extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        C24750yX.A0I(c0j8, dataOutput);
        dataOutput.writeInt(c0j8.acraActiveRadioTimeS);
        dataOutput.writeInt(c0j8.acraTailRadioTimeS);
        dataOutput.writeInt(c0j8.acraRadioWakeupCount);
        dataOutput.writeLong(c0j8.acraTxBytes);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0J8 c0j8 = (C0J8) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0j8, dataInput);
        c0j8.acraActiveRadioTimeS = dataInput.readInt();
        c0j8.acraTailRadioTimeS = dataInput.readInt();
        c0j8.acraRadioWakeupCount = dataInput.readInt();
        c0j8.acraTxBytes = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 6401547692887167407L;
    }
}
