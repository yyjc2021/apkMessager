package p000X;

import com.meta.mfa.credentials.CreatePublicKeyCredentialResponseData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJ1 implements C44E {
    public static final OJ1 A00;
    public static final SerialDescriptor A01;

    static {
        OJ1 oj1 = new OJ1();
        A00 = oj1;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.CreatePublicKeyCredentialResponseData", oj1, 4);
        c2woA0p.A00("clientDataJSON");
        c2woA0p.A00("attestationObject");
        c2woA0p.A01("publicKeyAlgorithm");
        c2woA0p.A01("publicKey");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, AbstractC53297QAy.A00(OIH.A01), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        Integer num = null;
        String strA0k = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new CreatePublicKeyCredentialResponseData(i, strAND, strAND2, num, strA0k, (MNK) null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        CreatePublicKeyCredentialResponseData createPublicKeyCredentialResponseData = (CreatePublicKeyCredentialResponseData) obj;
        C24750yX.A0I(encoder, createPublicKeyCredentialResponseData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        CreatePublicKeyCredentialResponseData.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(createPublicKeyCredentialResponseData, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
