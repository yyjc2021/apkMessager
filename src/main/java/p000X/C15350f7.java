package p000X;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0f7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15350f7 extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        C24750yX.A0I(c0j4, dataOutput);
        dataOutput.writeLong(c0j4.heldTimeMs);
        dataOutput.writeLong(c0j4.acquiredCount);
        dataOutput.writeBoolean(c0j4.isAttributionEnabled);
        if (c0j4.isAttributionEnabled) {
            int size = c0j4.tagTimeMs.size();
            dataOutput.writeInt(size);
            for (int i = 0; i < size; i++) {
                String str = (String) c0j4.tagTimeMs.A04(i);
                Number number = (Number) c0j4.tagTimeMs.A06(i);
                dataOutput.writeInt(str.length());
                dataOutput.writeChars(str);
                C24750yX.A0F(number);
                dataOutput.writeLong(number.longValue());
            }
        }
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) throws IOException {
        C0J4 c0j4 = (C0J4) abstractC14600ds;
        boolean zA0V = C24750yX.A0V(c0j4, dataInput);
        c0j4.tagTimeMs.clear();
        c0j4.heldTimeMs = dataInput.readLong();
        c0j4.acquiredCount = dataInput.readLong();
        boolean z = dataInput.readBoolean();
        c0j4.isAttributionEnabled = z;
        if (z) {
            int i = dataInput.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = dataInput.readInt();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (int i4 = 0; i4 < i3; i4++) {
                    sbA0k.append(dataInput.readChar());
                }
                c0j4.tagTimeMs.put(sbA0k.toString(), Long.valueOf(dataInput.readLong()));
            }
        }
        return zA0V;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -153197510099727452L;
    }
}
