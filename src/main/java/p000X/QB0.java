package p000X;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes10.dex */
public abstract class QB0 {
    public static final int A00(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        C24750yX.A0G(serialDescriptorArr, 1);
        int iA03 = AbstractC93734aB.A03(serialDescriptor.BD6()) + Arrays.hashCode(serialDescriptorArr);
        int iAlP = serialDescriptor.AlP();
        int iA032 = 1;
        int iA0E = 1;
        while (true) {
            int i = iAlP;
            if (iAlP <= 0) {
                break;
            }
            iAlP--;
            iA0E = (iA0E * 31) + AbstractC50863Ofy.A0E(serialDescriptor.AlL(serialDescriptor.AlP() - i).BD6());
        }
        int iAlP2 = serialDescriptor.AlP();
        while (true) {
            int i2 = iAlP2;
            if (iAlP2 <= 0) {
                return (((iA03 * 31) + iA0E) * 31) + iA032;
            }
            iAlP2--;
            iA032 = (iA032 * 31) + AnonymousClass001.A03(serialDescriptor.AlL(serialDescriptor.AlP() - i2).AvE());
        }
    }
}
