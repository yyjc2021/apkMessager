package p000X;

import com.meta.mfa.credentials.SignalCurrentUserDetailsRequest;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJA implements C44E {
    public static final OJA A00;
    public static final SerialDescriptor A01;

    static {
        OJA oja = new OJA();
        A00 = oja;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.SignalCurrentUserDetailsRequest", oja, 4);
        c2woA0p.A00("rpId");
        c2woA0p.A00("userId");
        c2woA0p.A00("name");
        c2woA0p.A00("displayName");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c5iv};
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
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new SignalCurrentUserDetailsRequest(i, strAND, strAND4, strAND3, strAND2, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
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
        SignalCurrentUserDetailsRequest signalCurrentUserDetailsRequest = (SignalCurrentUserDetailsRequest) obj;
        C24750yX.A0I(encoder, signalCurrentUserDetailsRequest);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        SignalCurrentUserDetailsRequest.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(signalCurrentUserDetailsRequest, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
