package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15330f5 extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        C24750yX.A0I(c0j2, dataOutput);
        dataOutput.writeLong(c0j2.realtimeMs);
        dataOutput.writeLong(c0j2.uptimeMs);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0J2 c0j2 = (C0J2) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0j2, dataInput);
        c0j2.realtimeMs = dataInput.readLong();
        c0j2.uptimeMs = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return 4345974300167284411L;
    }
}
