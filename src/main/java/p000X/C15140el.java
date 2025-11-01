package p000X;

import android.util.SparseIntArray;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

/* renamed from: X.0el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15140el extends AbstractC15090ef {
    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput) throws IOException {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        C24750yX.A0I(c0Iq, dataOutput);
        int length = c0Iq.timeInStateS.length;
        dataOutput.writeInt(length);
        for (int i = 0; i < length; i++) {
            SparseIntArray sparseIntArray = c0Iq.timeInStateS[i];
            int size = sparseIntArray.size();
            dataOutput.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                dataOutput.writeInt(sparseIntArray.keyAt(i2));
                dataOutput.writeInt(sparseIntArray.valueAt(i2));
            }
        }
    }

    @Override // p000X.AbstractC15090ef
    public /* bridge */ /* synthetic */ boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput) throws IOException {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        boolean zA0Q = C24750yX.A0Q(0, c0Iq, dataInput);
        int i = dataInput.readInt();
        if (c0Iq.timeInStateS.length != i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = dataInput.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                c0Iq.timeInStateS[i2].put(dataInput.readInt(), dataInput.readInt());
            }
        }
        return zA0Q;
    }

    @Override // p000X.AbstractC15090ef
    public long A00() {
        return -1864103899603750951L;
    }
}
