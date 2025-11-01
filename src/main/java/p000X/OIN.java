package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentItem;
import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentMetadata;
import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentSecret;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIN implements C44E {
    public static final OIN A00;
    public static final SerialDescriptor A01;

    static {
        OIN oin = new OIN();
        A00 = oin;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentItem", oin, 2);
        c2woA0p.A00("metadata");
        c2woA0p.A00("secret");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIO.A00, AbstractC53297QAy.A00(OIP.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        VaultAutofillPaymentMetadata vaultAutofillPaymentMetadata = null;
        VaultAutofillPaymentSecret vaultAutofillPaymentSecret = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                VaultAutofillPaymentItem vaultAutofillPaymentItem = new VaultAutofillPaymentItem();
                vaultAutofillPaymentItem.A00 = vaultAutofillPaymentMetadata;
                vaultAutofillPaymentItem.A01 = vaultAutofillPaymentSecret;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return vaultAutofillPaymentItem;
            }
            if (iAMp == 0) {
                vaultAutofillPaymentMetadata = (VaultAutofillPaymentMetadata) interfaceC56098RvoABN.AN8(OIO.A00, serialDescriptor, 0);
                i |= 1;
            } else {
                if (iAMp != 1) {
                    throw C36256HLg.A00(iAMp);
                }
                vaultAutofillPaymentSecret = (VaultAutofillPaymentSecret) interfaceC56098RvoABN.AN6(OIP.A00, serialDescriptor, 1);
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
        VaultAutofillPaymentItem vaultAutofillPaymentItem = (VaultAutofillPaymentItem) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, vaultAutofillPaymentItem);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(vaultAutofillPaymentItem.A00, OIO.A00, serialDescriptor, 0);
        oz0ABO.AR5(vaultAutofillPaymentItem.A01, OIP.A00, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
