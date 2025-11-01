package p000X;

import com.meta.mfa.credentials.AuthenticatorSelection;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequestData;
import com.meta.mfa.credentials.RelyingParty;
import com.meta.mfa.credentials.User;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50263OIz implements C44E {
    public static final C50263OIz A00;
    public static final SerialDescriptor A01;

    static {
        C50263OIz c50263OIz = new C50263OIz();
        A00 = c50263OIz;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.CreatePublicKeyCredentialRequestData", c50263OIz, 9);
        c2woA0p.A01("authenticatorSelection");
        c2woA0p.A01("attestation");
        c2woA0p.A01("attestationFormats");
        c2woA0p.A00("challenge");
        c2woA0p.A00("pubKeyCredParams");
        c2woA0p.A00("rp");
        c2woA0p.A00("user");
        c2woA0p.A01("excludeCredentials");
        c2woA0p.A01("extensions");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = CreatePublicKeyCredentialRequestData.$childSerializers;
        return new C47R[]{C50260OIw.A00, AbstractC53297QAy.A00(C5IV.A01), AbstractC53297QAy.A00(c47rArr[2]), C55073RZm.A00, c47rArr[4], OJ7.A00, OJC.A00, AbstractC53297QAy.A00(c47rArr[7]), c47rArr[8]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = CreatePublicKeyCredentialRequestData.$childSerializers;
        AuthenticatorSelection authenticatorSelection = null;
        Map map = null;
        User user = null;
        List list = null;
        RelyingParty relyingParty = null;
        List list2 = null;
        byte[] bArr = null;
        String strA0j = null;
        List list3 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new CreatePublicKeyCredentialRequestData(i, authenticatorSelection, strA0j, list3, bArr, list2, relyingParty, user, list, map, (MNK) null);
                case 0:
                    authenticatorSelection = (AuthenticatorSelection) interfaceC56098RvoABN.AN8(C50260OIw.A00, serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                    i |= 2;
                    break;
                case 2:
                    list3 = (List) interfaceC56098RvoABN.AN6(c47rArr[2], serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    list2 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 4);
                    i |= 16;
                    break;
                case 5:
                    relyingParty = (RelyingParty) interfaceC56098RvoABN.AN8(OJ7.A00, serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    user = (User) interfaceC56098RvoABN.AN8(OJC.A00, serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    list = (List) interfaceC56098RvoABN.AN6(c47rArr[7], serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    map = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 8);
                    i |= 256;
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
        CreatePublicKeyCredentialRequestData createPublicKeyCredentialRequestData = (CreatePublicKeyCredentialRequestData) obj;
        C24750yX.A0I(encoder, createPublicKeyCredentialRequestData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        CreatePublicKeyCredentialRequestData.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(createPublicKeyCredentialRequestData, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
