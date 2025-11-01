package p000X;

import com.meta.mfa.credentials.User;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJC implements C44E {
    public static final OJC A00;
    public static final SerialDescriptor A01;

    static {
        OJC ojc = new OJC();
        A00 = ojc;
        C2WO c2woA1J = ECK.A1J("com.meta.mfa.credentials.User", ojc, 3);
        c2woA1J.A00("name");
        c2woA1J.A00("displayName");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C55073RZm c55073RZm = C55073RZm.A00;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c55073RZm, c5iv, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        byte[] bArr = null;
        String strAND = null;
        String strAND2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new User(i, bArr, strAND, strAND2, null);
            }
            if (iAMp == 0) {
                bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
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
        User user = (User) obj;
        C24750yX.A0I(encoder, user);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        User.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(user, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
