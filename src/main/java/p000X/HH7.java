package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes7.dex */
public final class HH7 implements C47R {
    public static final HH7 A01 = new HH7();
    public static final C0K4 A00 = AnonymousClass016.A00(C0RG.A01, HK3.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        C0K4 c0k4 = A00;
        SerialDescriptor serialDescriptorA0o = ECJ.A0o(c0k4);
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptorA0o);
        int iAN0 = 0;
        boolean z = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(ECJ.A0o(c0k4));
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptorA0o);
                if (z) {
                    return new C36253HLd(iAN0);
                }
                throw new C36257HLh("months", ECJ.A0o(c0k4).BD6());
            }
            if (iAMp != 0) {
                throw new C79363mS(AbstractC10760Rg.A0V("An unknown field for index ", iAMp));
            }
            iAN0 = interfaceC56098RvoABN.AN0(ECJ.A0o(c0k4), 0);
            z = true;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return ECJ.A0o(A00);
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C36253HLd c36253HLd = (C36253HLd) obj;
        C18O.A1K(encoder, 0, c36253HLd);
        C0K4 c0k4 = A00;
        OZ0 oz0ABO = encoder.ABO(ECJ.A0o(c0k4));
        oz0ABO.AR1(ECJ.A0o(c0k4), 0, c36253HLd.A00);
        oz0ABO.ARW();
    }
}
