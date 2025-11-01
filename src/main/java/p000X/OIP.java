package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentSecret;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIP implements C44E {
    public static final OIP A00;
    public static final SerialDescriptor A01;

    static {
        OIP oip = new OIP();
        A00 = oip;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentSecret", oip, 4);
        c2woA0p.A00("cardNumber");
        c2woA0p.A00("cvv");
        c2woA0p.A00("expiryMonth");
        c2woA0p.A00("expiryYear");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, c47rA00, AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(oih)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strA0k = null;
        Integer num = null;
        Integer num2 = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (15 != (i & 15)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 15);
                    throw C0RU.createAndThrow();
                }
                VaultAutofillPaymentSecret vaultAutofillPaymentSecret = new VaultAutofillPaymentSecret();
                vaultAutofillPaymentSecret.A02 = strAND;
                vaultAutofillPaymentSecret.A03 = strA0k;
                vaultAutofillPaymentSecret.A00 = num;
                vaultAutofillPaymentSecret.A01 = num2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return vaultAutofillPaymentSecret;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                i |= 2;
            } else if (iAMp == 2) {
                num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 3);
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
        VaultAutofillPaymentSecret vaultAutofillPaymentSecret = (VaultAutofillPaymentSecret) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, vaultAutofillPaymentSecret);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(vaultAutofillPaymentSecret.A02, serialDescriptor, 0);
        oz0ABO.AR5(vaultAutofillPaymentSecret.A03, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        OIH oih = OIH.A01;
        oz0ABO.AR5(vaultAutofillPaymentSecret.A00, oih, serialDescriptor, 2);
        oz0ABO.AR5(vaultAutofillPaymentSecret.A01, oih, serialDescriptor, 3);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
