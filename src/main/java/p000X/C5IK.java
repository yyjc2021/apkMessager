package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5IK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5IK {
    public static final SerialDescriptor A00(SerialDescriptor serialDescriptor, C5I8 c5i8) {
        C24750yX.A0G(serialDescriptor, 0);
        if (C24750yX.areEqual(serialDescriptor.AvE(), C5J0.A00)) {
            InterfaceC09800Mt interfaceC09800MtA00 = AbstractC53298QAz.A00(serialDescriptor);
            if (interfaceC09800MtA00 != null) {
                c5i8.A00.get(interfaceC09800MtA00);
            }
        } else if (serialDescriptor.isInline()) {
            return A00(serialDescriptor.AlL(0), c5i8);
        }
        return serialDescriptor;
    }

    public static final C5IG A01(SerialDescriptor serialDescriptor, C5I4 c5i4) {
        C24750yX.A0G(c5i4, 0);
        AbstractC52807Ptj abstractC52807PtjAvE = serialDescriptor.AvE();
        if (abstractC52807PtjAvE instanceof C5IM) {
            return C5IG.A05;
        }
        if (!C24750yX.areEqual(abstractC52807PtjAvE, C5IN.A00)) {
            if (!C24750yX.areEqual(abstractC52807PtjAvE, C5IO.A00)) {
                return C5IG.A04;
            }
            SerialDescriptor serialDescriptorA00 = A00(serialDescriptor.AlL(0), c5i4.A02);
            AbstractC52807Ptj abstractC52807PtjAvE2 = serialDescriptorA00.AvE();
            if ((abstractC52807PtjAvE2 instanceof AbstractC55417RhX) || C24750yX.areEqual(abstractC52807PtjAvE2, C55418RhY.A00)) {
                return C5IG.A03;
            }
            if (!c5i4.A00.A05) {
                throw AbstractC53957Qjq.A02(serialDescriptorA00);
            }
        }
        return C5IG.A02;
    }
}
