package p000X;

import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.66X */
/* loaded from: classes4.dex */
public final /* synthetic */ class C66X implements C44E {
    public static final C66X A00;
    public static final SerialDescriptor A01;

    static {
        C66X c66x = new C66X();
        A00 = c66x;
        C2WO c2wo = new C2WO("com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig", c66x, 7);
        c2wo.A02("keyId", false);
        c2wo.A02("publicKey", false);
        c2wo.A02("kemId", false);
        c2wo.A02("kdfId", false);
        c2wo.A02("aeadId", false);
        c2wo.A02("expirationDate", false);
        c2wo.A02("lastUpdatedTime", false);
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        OIH oih = OIH.A01;
        C5IV c5iv = C5IV.A01;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{oih, c5iv, oih, oih, oih, c5iy, c5iy};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int iAN0 = 0;
        int i = 0;
        int iAN02 = 0;
        int iAN03 = 0;
        int iAN04 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new OHAIConfig(strAND, i, iAN0, iAN04, iAN02, iAN03, jAN4, jAN42);
                case 0:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    iAN04 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    iAN03 = interfaceC56098RvoABN.AN0(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 6);
                    i |= 64;
                    break;
                default:
                    throw new C36256HLg(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        OHAIConfig oHAIConfig = (OHAIConfig) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, oHAIConfig);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR1(serialDescriptor, 0, oHAIConfig.A03);
        oz0ABO.ARA(oHAIConfig.A06, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, oHAIConfig.A02);
        oz0ABO.AR1(serialDescriptor, 3, oHAIConfig.A01);
        oz0ABO.AR1(serialDescriptor, 4, oHAIConfig.A00);
        oz0ABO.AR3(serialDescriptor, 5, oHAIConfig.A04);
        oz0ABO.AR3(serialDescriptor, 6, oHAIConfig.A05);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
