package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1DG */
/* loaded from: classes2.dex */
public final class C1DG {
    public static final C34441dx A00(List list) {
        C24750yX.A0G(list, 0);
        BitSet bitSet = new BitSet();
        if (!list.isEmpty()) {
            Capabilities capabilities = (Capabilities) list.get(0);
            Parcelable.Creator creator = Capabilities.CREATOR;
            bitSet.or(capabilities.A00);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bitSet.and(((Capabilities) it.next()).A00);
            }
        }
        return new C34441dx(bitSet);
    }

    public static final Capabilities A01(Capabilities capabilities, Capabilities capabilities2) {
        C24750yX.A0G(capabilities, 0);
        C24750yX.A0G(capabilities2, 1);
        BitSet bitSet = new BitSet();
        Parcelable.Creator creator = Capabilities.CREATOR;
        bitSet.or(capabilities.A00);
        bitSet.or(capabilities2.A00);
        return new Capabilities(bitSet);
    }

    public final Capabilities A02(int... iArr) {
        C24750yX.A0G(iArr, 0);
        int length = iArr.length;
        if (length == 0) {
            return Capabilities.A02;
        }
        BitSet bitSet = new BitSet();
        int i = 0;
        do {
            bitSet.set(iArr[i]);
            i++;
        } while (i < length);
        return new Capabilities(bitSet);
    }

    public final Capabilities A03(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return Capabilities.A02;
        }
        BitSet bitSet = new BitSet(length * 64);
        int i = 0;
        do {
            long j = jArr[i];
            int i2 = 0;
            do {
                if (((1 << i2) & j) != 0) {
                    bitSet.set((i * 64) + i2);
                }
                i2++;
            } while (i2 < 64);
            i++;
        } while (i < length);
        return new Capabilities(bitSet);
    }
}
