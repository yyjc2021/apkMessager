package p000X;

import com.meta.mfa.credentials.CreatePublicKeyCredentialResponse;
import com.meta.mfa.credentials.CreatePublicKeyCredentialResponseData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJ0 implements C44E {
    public static final OJ0 A00;
    public static final SerialDescriptor A01;

    static {
        OJ0 oj0 = new OJ0();
        A00 = oj0;
        C2WO c2woA1J = ECK.A1J("com.meta.mfa.credentials.CreatePublicKeyCredentialResponse", oj0, 4);
        c2woA1J.A00("rawId");
        c2woA1J.A00("authenticatorAttachment");
        c2woA1J.A00("response");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, C55073RZm.A00, c5iv, OJ1.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        byte[] bArr = null;
        String strAND2 = null;
        CreatePublicKeyCredentialResponseData createPublicKeyCredentialResponseData = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new CreatePublicKeyCredentialResponse(i, strAND, bArr, strAND2, createPublicKeyCredentialResponseData, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                createPublicKeyCredentialResponseData = (CreatePublicKeyCredentialResponseData) interfaceC56098RvoABN.AN8(OJ1.A00, serialDescriptor, 3);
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
        CreatePublicKeyCredentialResponse createPublicKeyCredentialResponse = (CreatePublicKeyCredentialResponse) obj;
        C24750yX.A0I(encoder, createPublicKeyCredentialResponse);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        CreatePublicKeyCredentialResponse.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(createPublicKeyCredentialResponse, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
