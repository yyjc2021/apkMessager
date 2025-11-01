package p000X;

import com.meta.trusteddevice.attestation.credentialstore.AttestedCredential;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJD implements C44E {
    public static final OJD A00;
    public static final SerialDescriptor A01;

    static {
        OJD ojd = new OJD();
        A00 = ojd;
        C2WO c2woA0p = ECJ.A0p("com.meta.trusteddevice.attestation.credentialstore.AttestedCredential", ojd, 7);
        c2woA0p.A00("credentialId");
        c2woA0p.A00("rawId");
        c2woA0p.A00("keyAlias");
        c2woA0p.A00("fingerprint");
        c2woA0p.A00("credentialType");
        c2woA0p.A01("registrationStatus");
        c2woA0p.A00("userVerificationType");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iv, c5iv, c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        String strAND4 = null;
        String strAND5 = null;
        String strAND6 = null;
        String strAND7 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return new AttestedCredential(i, strAND, strAND7, strAND6, strAND4, strAND5, strAND3, strAND2, (MNK) null);
                case 0:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    strAND7 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    strAND6 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    strAND5 = interfaceC56098RvoABN.AND(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 6);
                    i |= 64;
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
        AttestedCredential attestedCredential = (AttestedCredential) obj;
        C24750yX.A0I(encoder, attestedCredential);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AttestedCredential.m464xeec9b416(attestedCredential, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
