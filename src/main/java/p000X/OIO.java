package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentMetadata;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIO implements C44E {
    public static final OIO A00;
    public static final SerialDescriptor A01;

    static {
        OIO oio = new OIO();
        A00 = oio;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.extensions.autofill.base.model.data.vault.VaultAutofillPaymentMetadata", oio, 4);
        c2woA0p.A00("credentialId");
        c2woA0p.A00("lastFour");
        c2woA0p.A01(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY);
        c2woA0p.A01("id");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c5iv, c5iv, OIH.A01, c5iv};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        int iAN0 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                VaultAutofillPaymentMetadata vaultAutofillPaymentMetadata = new VaultAutofillPaymentMetadata();
                vaultAutofillPaymentMetadata.A01 = strAND;
                vaultAutofillPaymentMetadata.A03 = strAND3;
                if ((i & 4) == 0) {
                    iAN0 = 0;
                }
                vaultAutofillPaymentMetadata.A00 = iAN0;
                if ((i & 8) == 0) {
                    vaultAutofillPaymentMetadata.A02 = strAND;
                } else {
                    vaultAutofillPaymentMetadata.A02 = strAND2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return vaultAutofillPaymentMetadata;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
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
        VaultAutofillPaymentMetadata vaultAutofillPaymentMetadata = (VaultAutofillPaymentMetadata) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, vaultAutofillPaymentMetadata);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        String str = vaultAutofillPaymentMetadata.A01;
        oz0ABO.ARA(str, serialDescriptor, 0);
        oz0ABO.ARA(vaultAutofillPaymentMetadata.A03, serialDescriptor, zA0Q ? 1 : 0);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || vaultAutofillPaymentMetadata.A00 != 0) {
            oz0ABO.AR1(serialDescriptor, 2, vaultAutofillPaymentMetadata.A00);
        }
        if (zD7h || !C24750yX.areEqual(vaultAutofillPaymentMetadata.A02, str)) {
            oz0ABO.ARA(vaultAutofillPaymentMetadata.A02, serialDescriptor, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
