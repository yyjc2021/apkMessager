package p000X;

import java.io.DataInput;
import java.io.DataOutput;

/* renamed from: X.0ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC15090ef {
    public abstract long A00();

    public abstract void A01(AbstractC14600ds abstractC14600ds, DataOutput dataOutput);

    public abstract boolean A03(AbstractC14600ds abstractC14600ds, DataInput dataInput);

    public final boolean A02(AbstractC14600ds abstractC14600ds, DataInput dataInput) {
        if (dataInput.readShort() == 251 && dataInput.readShort() == 2 && dataInput.readLong() == A00()) {
            return A03(abstractC14600ds, dataInput);
        }
        return false;
    }
}
