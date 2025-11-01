package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15170ep extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Is c0Is = (C0Is) abstractC14600ds;
        C24750yX.A0I(c0Is, dataOutput);
        dataOutput.writeFloat(c0Is.batteryLevelPct);
        dataOutput.writeLong(c0Is.batteryRealtimeMs);
        dataOutput.writeLong(c0Is.chargingRealtimeMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0Is c0Is = (C0Is) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0Is, dataInput);
        c0Is.batteryLevelPct = dataInput.readFloat();
        c0Is.batteryRealtimeMs = dataInput.readLong();
        c0Is.chargingRealtimeMs = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -2269842438411178483L;
    }
}
