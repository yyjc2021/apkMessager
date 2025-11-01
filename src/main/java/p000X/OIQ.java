package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIQ implements C44E {
    public static final OIQ A00;
    public static final SerialDescriptor A01;

    static {
        OIQ oiq = new OIQ();
        A00 = oiq;
        C2WO c2woA0p = ECJ.A0p("com.facebook.browser.lite.extensions.autofill.falcologger.AutofillInteractionEventData.CredentialStatus", oiq, 5);
        c2woA0p.A00("status");
        c2woA0p.A00("bindData");
        c2woA0p.A00("updateDate");
        c2woA0p.A00("cvvStored");
        c2woA0p.A00("isExpired");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c5iv, c5iv, c5iv, c55081RZu, c55081RZu};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        boolean zAMi = false;
        boolean zAMi2 = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (31 != (i & 31)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 31);
                    throw C0RU.createAndThrow();
                }
                C46096Lq5 c46096Lq5 = new C46096Lq5();
                c46096Lq5.A01 = strAND;
                c46096Lq5.A00 = strAND3;
                c46096Lq5.A02 = strAND2;
                c46096Lq5.A03 = zAMi;
                c46096Lq5.A04 = zAMi2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c46096Lq5;
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C46096Lq5 c46096Lq5 = (C46096Lq5) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c46096Lq5);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(c46096Lq5.A01, serialDescriptor, 0);
        oz0ABO.ARA(c46096Lq5.A00, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(c46096Lq5.A02, serialDescriptor, 2);
        oz0ABO.AQs(serialDescriptor, 3, c46096Lq5.A03);
        oz0ABO.AQs(serialDescriptor, 4, c46096Lq5.A04);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
