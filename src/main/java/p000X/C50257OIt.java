package p000X;

import com.meta.mfa.credentials.AttestationObject;
import com.meta.mfa.credentials.AttestationStatement;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50257OIt implements C44E {
    public static final C50257OIt A00;
    public static final SerialDescriptor A01;

    static {
        C50257OIt c50257OIt = new C50257OIt();
        A00 = c50257OIt;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.AttestationObject", c50257OIt, 3);
        c2woA0p.A00("fmt");
        c2woA0p.A00("attStmt");
        c2woA0p.A00("authData");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IV.A01, C50258OIu.A00, C55073RZm.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        AttestationStatement attestationStatement = null;
        byte[] bArr = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AttestationObject(i, strAND, attestationStatement, bArr, null);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                attestationStatement = (AttestationStatement) interfaceC56098RvoABN.AN8(C50258OIu.A00, serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                bArr = (byte[]) interfaceC56098RvoABN.AN8(C55073RZm.A00, serialDescriptor, 2);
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
        AttestationObject attestationObject = (AttestationObject) obj;
        C24750yX.A0I(encoder, attestationObject);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AttestationObject.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(attestationObject, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
