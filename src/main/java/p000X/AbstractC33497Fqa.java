package p000X;

import java.util.ArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Fqa */
/* loaded from: classes7.dex */
public abstract class AbstractC33497Fqa {
    public static final void A00(SerialDescriptor serialDescriptor, int i, int i2) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(serialDescriptor, 2);
        int i3 = (i ^ (-1)) & i2;
        int i4 = 0;
        do {
            if ((i3 & 1) != 0) {
                arrayListA0v.add(serialDescriptor.AlO(i4));
            }
            i3 >>>= 1;
            i4++;
        } while (i4 < 32);
        throw new C36257HLh(serialDescriptor.BD6(), arrayListA0v);
    }
}
