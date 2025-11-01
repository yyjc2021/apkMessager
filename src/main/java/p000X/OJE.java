package p000X;

import com.meta.trusteddevice.attestation.credentialstore.AttestedCredentialData;
import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJE implements C44E {
    public static final OJE A00;
    public static final SerialDescriptor A01;

    static {
        OJE oje = new OJE();
        A00 = oje;
        C2WO c2woA0p = ECJ.A0p("com.meta.trusteddevice.attestation.credentialstore.AttestedCredentialData", oje, 2);
        c2woA0p.A00("userId");
        c2woA0p.A00("profiles");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, AttestedCredentialData.$childSerializers[1]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = AttestedCredentialData.$childSerializers;
        Map map = null;
        String strAND = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AttestedCredentialData(i, strAND, map, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                map = (Map) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 1);
                i |= 2;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AttestedCredentialData attestedCredentialData = (AttestedCredentialData) obj;
        C24750yX.A0I(encoder, attestedCredentialData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AttestedCredentialData.m465xeec9b416(attestedCredentialData, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
