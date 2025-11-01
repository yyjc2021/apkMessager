package p000X;

import com.meta.mfa.credentials.GetCredentialRequestData;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJ4 implements C44E {
    public static final OJ4 A00;
    public static final SerialDescriptor A01;

    static {
        OJ4 oj4 = new OJ4();
        A00 = oj4;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.GetCredentialRequestData", oj4, 6);
        c2woA0p.A00("rpId");
        c2woA0p.A00("userId");
        c2woA0p.A01("userVerification");
        c2woA0p.A00("challenge");
        c2woA0p.A01("allowCredentials");
        c2woA0p.A01("mediation");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = GetCredentialRequestData.$childSerializers;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, AbstractC53297QAy.A00(c5iv), c5iv, C55073RZm.A00, c47rArr[4], AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = GetCredentialRequestData.$childSerializers;
        String strAND = null;
        String strA0j = null;
        String strAND2 = null;
        byte[] bArr = null;
        List list = null;
        String strA0j2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new GetCredentialRequestData(i, strAND, strA0j, strAND2, bArr, list, strA0j2, (MNK) null);
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        GetCredentialRequestData getCredentialRequestData = (GetCredentialRequestData) obj;
        C24750yX.A0I(encoder, getCredentialRequestData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        GetCredentialRequestData.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(getCredentialRequestData, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
