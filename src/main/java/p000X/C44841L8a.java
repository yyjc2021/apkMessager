package p000X;

import com.facebook.pushlite.hpke.JsonKeypair;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.L8a */
/* loaded from: classes9.dex */
public final /* synthetic */ class C44841L8a implements C44E {
    public static final C44841L8a A00;
    public static final SerialDescriptor A01;

    static {
        C44841L8a c44841L8a = new C44841L8a();
        A00 = c44841L8a;
        C2WO c2woA0p = ECJ.A0p("com.facebook.pushlite.hpke.JsonKeypair", c44841L8a, 3);
        c2woA0p.A00("keyAlias");
        c2woA0p.A00("pubKey");
        c2woA0p.A00("privKey");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new JsonKeypair(i, strAND, strAND3, strAND2);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        JsonKeypair jsonKeypair = (JsonKeypair) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, jsonKeypair);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(jsonKeypair.A00, serialDescriptor, 0);
        oz0ABO.ARA(jsonKeypair.A02, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(jsonKeypair.A01, serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
