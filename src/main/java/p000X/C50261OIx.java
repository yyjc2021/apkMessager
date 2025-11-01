package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.meta.mfa.credentials.AuthDataFlags;
import com.meta.mfa.credentials.ClientData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50261OIx implements C44E {
    public static final C50261OIx A00;
    public static final SerialDescriptor A01;

    static {
        C50261OIx c50261OIx = new C50261OIx();
        A00 = c50261OIx;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.ClientData", c50261OIx, 12);
        c2woA0p.A00("type");
        c2woA0p.A00("challenge");
        c2woA0p.A00("origin");
        c2woA0p.A01("uvpaa");
        c2woA0p.A01("userPreference");
        c2woA0p.A01("aaguid");
        c2woA0p.A01("os");
        c2woA0p.A01("credentialId");
        c2woA0p.A01("publicKey");
        c2woA0p.A01("publicKeyAlgorithm");
        c2woA0p.A01("flags");
        c2woA0p.A01("rawId");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, AbstractC53297QAy.A00(C55081RZu.A01), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), c5iv, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(OIH.A01), AbstractC53297QAy.A00(C50259OIv.A00), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strA0k = null;
        String strA0k2 = null;
        AuthDataFlags authDataFlags = null;
        Integer num = null;
        String strA0k3 = null;
        String strA0j = null;
        String strA0j2 = null;
        Boolean bool = null;
        String strAND2 = null;
        String strAND3 = null;
        String strAND4 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new ClientData(i, strAND, strAND2, strAND3, bool, strA0k, strA0j2, strAND4, strA0k3, strA0j, num, authDataFlags, strA0k2, (MNK) null);
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    bool = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i |= 16;
                    break;
                case 5:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i |= 32;
                    break;
                case 6:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    strA0k3 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 7);
                    i |= 128;
                    break;
                case 8:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 8);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 9);
                    i |= 512;
                    break;
                case 10:
                    authDataFlags = (AuthDataFlags) interfaceC56098RvoABN.AN6(C50259OIv.A00, serialDescriptor, 10);
                    i |= 1024;
                    break;
                case 11:
                    strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 11);
                    i |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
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
        ClientData clientData = (ClientData) obj;
        C24750yX.A0I(encoder, clientData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        ClientData.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(clientData, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
