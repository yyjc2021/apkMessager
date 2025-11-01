package p000X;

import com.meta.mfa.credentials.AttestationStatement;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50258OIu implements C44E {
    public static final C50258OIu A00;
    public static final SerialDescriptor A01;

    static {
        C50258OIu c50258OIu = new C50258OIu();
        A00 = c50258OIu;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.AttestationStatement", c50258OIu, 3);
        c2woA0p.A00("alg");
        c2woA0p.A00("sig");
        c2woA0p.A00("x5c");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIH.A01, C55447Ri1.A00, AttestationStatement.$childSerializers[2]};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = AttestationStatement.$childSerializers;
        byte[] bArr = null;
        List list = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AttestationStatement(i, iAN0, bArr, list, null);
            }
            if (iAMp == 0) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                bArr = (byte[]) interfaceC56098RvoABN.AN8(C55447Ri1.A00, serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 2);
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
        AttestationStatement attestationStatement = (AttestationStatement) obj;
        C24750yX.A0I(encoder, attestationStatement);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AttestationStatement.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(attestationStatement, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
