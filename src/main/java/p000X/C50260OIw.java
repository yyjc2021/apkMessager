package p000X;

import com.meta.mfa.credentials.AuthenticatorSelection;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIw */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50260OIw implements C44E {
    public static final C50260OIw A00;
    public static final SerialDescriptor A01;

    static {
        C50260OIw c50260OIw = new C50260OIw();
        A00 = c50260OIw;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.AuthenticatorSelection", c50260OIw, 4);
        c2woA0p.A01("authenticatorAttachment");
        c2woA0p.A01("residentKey");
        c2woA0p.A01("requireResidentKey");
        c2woA0p.A01("userVerification");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(C55081RZu.A01), c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0k = null;
        String strA0k2 = null;
        Boolean bool = null;
        String strAND = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AuthenticatorSelection(i, strA0k, strA0k2, bool, strAND, (MNK) null);
            }
            if (iAMp == 0) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                i |= 2;
            } else if (iAMp == 2) {
                bool = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 3);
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
        AuthenticatorSelection authenticatorSelection = (AuthenticatorSelection) obj;
        C24750yX.A0I(encoder, authenticatorSelection);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AuthenticatorSelection.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(authenticatorSelection, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
