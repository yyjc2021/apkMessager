package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15250ex extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0JA c0ja = (C0JA) abstractC14600ds;
        C24750yX.A0I(c0ja, dataOutput);
        dataOutput.writeLong(c0ja.javaHeapMaxSizeKb);
        dataOutput.writeLong(c0ja.javaHeapAllocatedKb);
        dataOutput.writeLong(c0ja.nativeHeapSizeKb);
        dataOutput.writeLong(c0ja.nativeHeapAllocatedKb);
        dataOutput.writeLong(c0ja.vmSizeKb);
        dataOutput.writeLong(c0ja.vmRssKb);
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        C0JA c0ja = (C0JA) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0ja, dataInput);
        c0ja.javaHeapMaxSizeKb = dataInput.readLong();
        c0ja.javaHeapAllocatedKb = dataInput.readLong();
        c0ja.nativeHeapSizeKb = dataInput.readLong();
        c0ja.nativeHeapAllocatedKb = dataInput.readLong();
        c0ja.vmSizeKb = dataInput.readLong();
        c0ja.vmRssKb = dataInput.readLong();
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -4040221479651313008L;
    }
}
