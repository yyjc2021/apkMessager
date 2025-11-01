package p000X;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Oko, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51140Oko {
    public static final SerialDescriptor[] A00 = new SerialDescriptor[0];

    public static final Set A00(SerialDescriptor serialDescriptor) {
        if (serialDescriptor instanceof C4B6) {
            return ((C4B6) serialDescriptor).BD7();
        }
        HashSet hashSet = new HashSet(serialDescriptor.AlP());
        int iAlP = serialDescriptor.AlP();
        for (int i = 0; i < iAlP; i++) {
            hashSet.add(serialDescriptor.AlO(i));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] A01(List list) {
        SerialDescriptor[] serialDescriptorArr;
        return (list == null || list.isEmpty() || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? A00 : serialDescriptorArr;
    }
}
