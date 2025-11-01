package p000X;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.3ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75263ck extends C2WO {
    @Override // p000X.C2WO
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C75263ck) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (C24750yX.areEqual(BD6(), serialDescriptor.BD6()) && Arrays.equals((Object[]) this.A06.getValue(), (Object[]) ((C2WO) obj).A06.getValue()) && AlP() == serialDescriptor.AlP()) {
                int iAlP = AlP();
                for (int i = 0; i < iAlP; i++) {
                    if (C24750yX.areEqual(AlL(i).BD6(), serialDescriptor.AlL(i).BD6()) && C24750yX.areEqual(AlL(i).AvE(), serialDescriptor.AlL(i).AvE())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C2WO
    public int hashCode() {
        return super.hashCode() * 31;
    }
}
