package p000X;

import com.meta.mfa.credentials.ExcludeCredentialParams;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJ2 implements C44E {
    public static final OJ2 A00;
    public static final SerialDescriptor A01;

    static {
        OJ2 oj2 = new OJ2();
        A00 = oj2;
        C2WO c2woA1J = ECK.A1J("com.meta.mfa.credentials.ExcludeCredentialParams", oj2, 3);
        c2woA1J.A00("type");
        c2woA1J.A01("transports");
        A01 = c2woA1J;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C55073RZm.A00, C5IV.A01, AbstractC53297QAy.A00(ExcludeCredentialParams.$childSerializers[2])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = ExcludeCredentialParams.$childSerializers;
        byte[] bArr = null;
        String strAND = null;
        List list = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new ExcludeCredentialParams(i, bArr, strAND, list, (MNK) null);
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
                list = (List) interfaceC56098RvoABN.AN6(c47rArr[2], serialDescriptor, 2);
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
        ExcludeCredentialParams excludeCredentialParams = (ExcludeCredentialParams) obj;
        C24750yX.A0I(encoder, excludeCredentialParams);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        ExcludeCredentialParams.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(excludeCredentialParams, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
