package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHC implements C44E {
    public static final HHC A00;
    public static final SerialDescriptor A01;

    static {
        HHC hhc = new HHC();
        A00 = hhc;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent", hhc, 19);
        c2woA0p.A00("mediaId");
        c2woA0p.A00("contentId");
        c2woA0p.A00("mediaOfflineAttachmentId");
        c2woA0p.A00("mediaUrl");
        c2woA0p.A00("mediaPreviewUrl");
        c2woA0p.A00("mediaWidth");
        c2woA0p.A00("mediaHeight");
        c2woA0p.A00("mediaType");
        c2woA0p.A00("faviconUrl");
        c2woA0p.A00("titleText");
        c2woA0p.A00("subtitleText");
        c2woA0p.A00("previewImageDecorationType");
        c2woA0p.A00("ctaActionUrl");
        c2woA0p.A00("sourceText");
        c2woA0p.A00("playableDurationMs");
        c2woA0p.A00("mediaLengthMs");
        c2woA0p.A01("fbPostAuthorUsername");
        c2woA0p.A01("fbPostAuthorProfileImageUrl");
        c2woA0p.A01("fbPostMediaType");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA002 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA003 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        return new C47R[]{c5iv, c5iv, c47rA00, c47rA002, c47rA003, AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), c5iv, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(C5IY.A01), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(oih)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i;
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Long l = null;
        String strA0k = null;
        Integer num = null;
        String strA0k2 = null;
        String strA0k3 = null;
        String strA0k4 = null;
        String strA0k5 = null;
        Integer num2 = null;
        String strA0j = null;
        String strA0j2 = null;
        Integer num3 = null;
        Integer num4 = null;
        Integer num5 = null;
        String strAND = null;
        String strAND2 = null;
        String strAND3 = null;
        String strA0j3 = null;
        String strA0j4 = null;
        String strA0j5 = null;
        int i2 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (65535 != (i2 & 65535)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i2, 65535);
                        throw C0RU.createAndThrow();
                    }
                    HighlightsAttachmentContent highlightsAttachmentContent = new HighlightsAttachmentContent();
                    highlightsAttachmentContent.A0B = strAND2;
                    highlightsAttachmentContent.A06 = strAND3;
                    highlightsAttachmentContent.A0C = strA0j3;
                    highlightsAttachmentContent.A0E = strA0j4;
                    highlightsAttachmentContent.A0D = strA0j5;
                    highlightsAttachmentContent.A04 = num4;
                    highlightsAttachmentContent.A01 = num2;
                    highlightsAttachmentContent.A03 = num3;
                    highlightsAttachmentContent.A08 = strA0k5;
                    highlightsAttachmentContent.A0I = strA0k4;
                    highlightsAttachmentContent.A0H = strA0k3;
                    highlightsAttachmentContent.A0F = strAND;
                    highlightsAttachmentContent.A07 = strA0j2;
                    highlightsAttachmentContent.A0G = strA0k2;
                    highlightsAttachmentContent.A05 = l;
                    highlightsAttachmentContent.A02 = num;
                    if ((65536 & i2) == 0) {
                        highlightsAttachmentContent.A0A = null;
                    } else {
                        highlightsAttachmentContent.A0A = strA0j;
                    }
                    if ((131072 & i2) == 0) {
                        highlightsAttachmentContent.A09 = null;
                    } else {
                        highlightsAttachmentContent.A09 = strA0k;
                    }
                    if ((i2 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) == 0) {
                        highlightsAttachmentContent.A00 = null;
                    } else {
                        highlightsAttachmentContent.A00 = num5;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return highlightsAttachmentContent;
                case 0:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    strA0j4 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    strA0j5 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    num4 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    num3 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    strA0k5 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    strA0k4 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    strA0k3 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 11);
                    i2 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    continue;
                case 12:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 13);
                    i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    continue;
                case 14:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 14);
                    i2 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    continue;
                case 15:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 15);
                    i = Constants.LOAD_RESULT_PGO;
                    break;
                case 16:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 16);
                    i = 65536;
                    break;
                case 17:
                    strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 17);
                    i = 131072;
                    break;
                case 18:
                    num5 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 18);
                    i = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
            i2 |= i;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsAttachmentContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.ARA(highlightsAttachmentContent.A0B, serialDescriptor, 0);
        oz0ABO.ARA(highlightsAttachmentContent.A06, serialDescriptor, zA0Q ? 1 : 0);
        C5IV c5iv = C5IV.A01;
        oz0ABO.AR5(highlightsAttachmentContent.A0C, c5iv, serialDescriptor, 2);
        oz0ABO.AR5(highlightsAttachmentContent.A0E, c5iv, serialDescriptor, 3);
        oz0ABO.AR5(highlightsAttachmentContent.A0D, c5iv, serialDescriptor, 4);
        OIH oih = OIH.A01;
        oz0ABO.AR5(highlightsAttachmentContent.A04, oih, serialDescriptor, 5);
        oz0ABO.AR5(highlightsAttachmentContent.A01, oih, serialDescriptor, 6);
        oz0ABO.AR5(highlightsAttachmentContent.A03, oih, serialDescriptor, 7);
        oz0ABO.AR5(highlightsAttachmentContent.A08, c5iv, serialDescriptor, 8);
        oz0ABO.AR5(highlightsAttachmentContent.A0I, c5iv, serialDescriptor, 9);
        oz0ABO.AR5(highlightsAttachmentContent.A0H, c5iv, serialDescriptor, 10);
        oz0ABO.ARA(highlightsAttachmentContent.A0F, serialDescriptor, 11);
        oz0ABO.AR5(highlightsAttachmentContent.A07, c5iv, serialDescriptor, 12);
        oz0ABO.AR5(highlightsAttachmentContent.A0G, c5iv, serialDescriptor, 13);
        oz0ABO.AR5(highlightsAttachmentContent.A05, C5IY.A01, serialDescriptor, 14);
        oz0ABO.AR5(highlightsAttachmentContent.A02, oih, serialDescriptor, 15);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || highlightsAttachmentContent.A0A != null) {
            oz0ABO.AR5(highlightsAttachmentContent.A0A, c5iv, serialDescriptor, 16);
        }
        if (zD7h || highlightsAttachmentContent.A09 != null) {
            oz0ABO.AR5(highlightsAttachmentContent.A09, c5iv, serialDescriptor, 17);
        }
        if (zD7h || highlightsAttachmentContent.A00 != null) {
            oz0ABO.AR5(highlightsAttachmentContent.A00, oih, serialDescriptor, 18);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
