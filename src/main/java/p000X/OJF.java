package p000X;

import com.meta.trusteddevice.attestation.credentialstore.AttestedCredential;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJF implements C44E {
    public static final OJF A00;
    public static final SerialDescriptor A01;

    static {
        OJF ojf = new OJF();
        A00 = ojf;
        C2WO c2woA0p = ECJ.A0p("com.meta.trusteddevice.attestation.credentialstore.ExternalUser", ojf, 4);
        c2woA0p.A00("externalUserOrigin");
        c2woA0p.A00("externalUserId");
        c2woA0p.A00("externalUserName");
        c2woA0p.A00("attestedCredential");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, AbstractC53297QAy.A00(c5iv), OJD.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strA0k = null;
        AttestedCredential attestedCredential = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new ExternalUser(i, strAND, strAND2, strA0k, attestedCredential, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                attestedCredential = (AttestedCredential) interfaceC56098RvoABN.AN8(OJD.A00, serialDescriptor, 3);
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
        ExternalUser externalUser = (ExternalUser) obj;
        C24750yX.A0I(encoder, externalUser);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        ExternalUser.m466xeec9b416(externalUser, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
