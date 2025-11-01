package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.messaging.highlightstab.model.HighlightsReplyMessageContent;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHJ implements C44E {
    public static final HHJ A00;
    public static final SerialDescriptor A01;

    static {
        HHJ hhj = new HHJ();
        A00 = hhj;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsReplyMessageContent", hhj, 27);
        c2woA0p.A00("messageId");
        ECL.A0O("parentMessageId", c2woA0p);
        c2woA0p.A00("mediaAttachmentFbid");
        c2woA0p.A00("mediaOfflineAttachmentId");
        c2woA0p.A00("mediaUrl");
        c2woA0p.A00("mediaPreviewUrl");
        c2woA0p.A00("mediaWidth");
        c2woA0p.A00("mediaHeight");
        c2woA0p.A00("mediaUrlFallback");
        c2woA0p.A00("mediaUrlExpirationTimestampMs");
        c2woA0p.A00("mediaUrlMimeType");
        c2woA0p.A00("mediaPreviewUrlFallback");
        c2woA0p.A00("mediaPreviewUrlMimeType");
        c2woA0p.A00("mediaPreviewUrlExpirationTimestampMs");
        c2woA0p.A00("accessibilitySummaryText");
        c2woA0p.A00("attachmentType");
        c2woA0p.A00("attributionAppId");
        c2woA0p.A00("attributionAppName");
        c2woA0p.A00("attributionAppIcon");
        c2woA0p.A00("attachmentFbid");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA002 = AbstractC53297QAy.A00(c5iv);
        C5IY c5iy = C5IY.A01;
        C47R c47rA003 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA004 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA005 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA006 = AbstractC53297QAy.A00(c5iv);
        C55081RZu c55081RZu = C55081RZu.A01;
        C47R c47rA007 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA008 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA009 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0010 = AbstractC53297QAy.A00(c5iv);
        OIH oih = OIH.A01;
        return new C47R[]{c47rA00, c47rA002, c5iy, c47rA003, c47rA004, c5iy, c47rA005, c47rA006, c55081RZu, c47rA007, c47rA008, c47rA009, c47rA0010, AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i;
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Long l = null;
        String strA0k = null;
        String strA0j = null;
        String strA0j2 = null;
        String strA0j3 = null;
        String strA0j4 = null;
        Integer num = null;
        String strA0j5 = null;
        Integer num2 = null;
        Long l2 = null;
        String strA0j6 = null;
        Long l3 = null;
        String strA0j7 = null;
        String strA0j8 = null;
        String strA0j9 = null;
        String strA0j10 = null;
        String strA0j11 = null;
        String strA0j12 = null;
        String strA0j13 = null;
        String strA0j14 = null;
        String strA0j15 = null;
        String strA0k2 = null;
        String strA0j16 = null;
        Integer num3 = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int i2 = 0;
        boolean zAMi = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    if (134217727 != (i2 & 134217727)) {
                        AbstractC33497Fqa.A00(serialDescriptor, i2, 134217727);
                        throw C0RU.createAndThrow();
                    }
                    HighlightsReplyMessageContent highlightsReplyMessageContent = new HighlightsReplyMessageContent();
                    highlightsReplyMessageContent.A0M = strA0j8;
                    highlightsReplyMessageContent.A0P = strA0j9;
                    highlightsReplyMessageContent.A01 = jAN4;
                    highlightsReplyMessageContent.A0C = strA0j10;
                    highlightsReplyMessageContent.A0L = strA0j11;
                    highlightsReplyMessageContent.A00 = jAN42;
                    highlightsReplyMessageContent.A0N = strA0j12;
                    highlightsReplyMessageContent.A0O = strA0j13;
                    highlightsReplyMessageContent.A0Q = zAMi;
                    highlightsReplyMessageContent.A0D = strA0j14;
                    highlightsReplyMessageContent.A0E = strA0j15;
                    highlightsReplyMessageContent.A0I = strA0k2;
                    highlightsReplyMessageContent.A0F = strA0j16;
                    highlightsReplyMessageContent.A04 = num3;
                    highlightsReplyMessageContent.A03 = num2;
                    highlightsReplyMessageContent.A0J = strA0j;
                    highlightsReplyMessageContent.A07 = l;
                    highlightsReplyMessageContent.A0K = strA0k;
                    highlightsReplyMessageContent.A0G = strA0j5;
                    highlightsReplyMessageContent.A0H = strA0j7;
                    highlightsReplyMessageContent.A06 = l3;
                    highlightsReplyMessageContent.A08 = strA0j6;
                    highlightsReplyMessageContent.A02 = num;
                    highlightsReplyMessageContent.A05 = l2;
                    highlightsReplyMessageContent.A0B = strA0j4;
                    highlightsReplyMessageContent.A0A = strA0j3;
                    highlightsReplyMessageContent.A09 = strA0j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return highlightsReplyMessageContent;
                case 0:
                    strA0j8 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    strA0j9 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    strA0j10 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    strA0j11 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    strA0j12 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    strA0j13 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 7);
                    i2 |= 128;
                    continue;
                case 8:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    strA0j14 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    strA0j15 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 10);
                    i2 |= 1024;
                    continue;
                case 11:
                    strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 11);
                    i2 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    continue;
                case 12:
                    strA0j16 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    num3 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 13);
                    i2 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    continue;
                case 14:
                    num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 14);
                    i2 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    continue;
                case 15:
                    strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 15);
                    i = Constants.LOAD_RESULT_PGO;
                    break;
                case 16:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 16);
                    i = 65536;
                    break;
                case 17:
                    strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 17);
                    i = 131072;
                    break;
                case 18:
                    strA0j5 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 18);
                    i = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                    break;
                case 19:
                    strA0j7 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 19);
                    i = Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                    break;
                case 20:
                    l3 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 20);
                    i = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                    break;
                case 21:
                    strA0j6 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 21);
                    i = 2097152;
                    break;
                case 22:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 22);
                    i = 4194304;
                    break;
                case 23:
                    l2 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 23);
                    i = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                    break;
                case 24:
                    strA0j4 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 24);
                    i = EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
                    break;
                case 25:
                    strA0j3 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 25);
                    i = 33554432;
                    break;
                case 26:
                    strA0j2 = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 26);
                    i = 67108864;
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
        HighlightsReplyMessageContent highlightsReplyMessageContent = (HighlightsReplyMessageContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsReplyMessageContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C5IV c5iv = C5IV.A01;
        oz0ABO.AR5(highlightsReplyMessageContent.A0M, c5iv, serialDescriptor, 0);
        oz0ABO.AR5(highlightsReplyMessageContent.A0P, c5iv, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR3(serialDescriptor, 2, highlightsReplyMessageContent.A01);
        oz0ABO.AR5(highlightsReplyMessageContent.A0C, c5iv, serialDescriptor, 3);
        oz0ABO.AR5(highlightsReplyMessageContent.A0L, c5iv, serialDescriptor, 4);
        oz0ABO.AR3(serialDescriptor, 5, highlightsReplyMessageContent.A00);
        oz0ABO.AR5(highlightsReplyMessageContent.A0N, c5iv, serialDescriptor, 6);
        oz0ABO.AR5(highlightsReplyMessageContent.A0O, c5iv, serialDescriptor, 7);
        oz0ABO.AQs(serialDescriptor, 8, highlightsReplyMessageContent.A0Q);
        oz0ABO.AR5(highlightsReplyMessageContent.A0D, c5iv, serialDescriptor, 9);
        oz0ABO.AR5(highlightsReplyMessageContent.A0E, c5iv, serialDescriptor, 10);
        oz0ABO.AR5(highlightsReplyMessageContent.A0I, c5iv, serialDescriptor, 11);
        oz0ABO.AR5(highlightsReplyMessageContent.A0F, c5iv, serialDescriptor, 12);
        OIH oih = OIH.A01;
        oz0ABO.AR5(highlightsReplyMessageContent.A04, oih, serialDescriptor, 13);
        oz0ABO.AR5(highlightsReplyMessageContent.A03, oih, serialDescriptor, 14);
        oz0ABO.AR5(highlightsReplyMessageContent.A0J, c5iv, serialDescriptor, 15);
        C5IY c5iy = C5IY.A01;
        oz0ABO.AR5(highlightsReplyMessageContent.A07, c5iy, serialDescriptor, 16);
        oz0ABO.AR5(highlightsReplyMessageContent.A0K, c5iv, serialDescriptor, 17);
        oz0ABO.AR5(highlightsReplyMessageContent.A0G, c5iv, serialDescriptor, 18);
        oz0ABO.AR5(highlightsReplyMessageContent.A0H, c5iv, serialDescriptor, 19);
        oz0ABO.AR5(highlightsReplyMessageContent.A06, c5iy, serialDescriptor, 20);
        oz0ABO.AR5(highlightsReplyMessageContent.A08, c5iv, serialDescriptor, 21);
        oz0ABO.AR5(highlightsReplyMessageContent.A02, oih, serialDescriptor, 22);
        oz0ABO.AR5(highlightsReplyMessageContent.A05, c5iy, serialDescriptor, 23);
        oz0ABO.AR5(highlightsReplyMessageContent.A0B, c5iv, serialDescriptor, 24);
        oz0ABO.AR5(highlightsReplyMessageContent.A0A, c5iv, serialDescriptor, 25);
        oz0ABO.AR5(highlightsReplyMessageContent.A09, c5iv, serialDescriptor, 26);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
