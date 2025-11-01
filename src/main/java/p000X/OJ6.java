package p000X;

import com.meta.mfa.credentials.PubKeyCredParams;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJ6 implements C44E {
    public static final OJ6 A00;
    public static final SerialDescriptor A01;

    static {
        OJ6 oj6 = new OJ6();
        A00 = oj6;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.PubKeyCredParams", oj6, 2);
        c2woA0p.A00("type");
        c2woA0p.A00("alg");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, OIH.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new PubKeyCredParams(i, strAND, iAN0, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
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
        PubKeyCredParams pubKeyCredParams = (PubKeyCredParams) obj;
        C24750yX.A0I(encoder, pubKeyCredParams);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        PubKeyCredParams.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(pubKeyCredParams, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
