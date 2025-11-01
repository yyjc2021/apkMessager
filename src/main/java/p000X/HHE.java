package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes7.dex */
public final /* synthetic */ class HHE implements C44E {
    public static final HHE A00;
    public static final SerialDescriptor A01;

    static {
        HHE hhe = new HHE();
        A00 = hhe;
        C2WO c2woA0p = ECJ.A0p("com.facebook.messaging.highlightstab.model.HighlightsFeedContent", hhe, 52);
        c2woA0p.A00("contentId");
        c2woA0p.A00("primaryTitle");
        c2woA0p.A00("feedType");
        c2woA0p.A01("secondaryTitle");
        c2woA0p.A01("mediaUrl");
        c2woA0p.A01("contextLine");
        c2woA0p.A01("threadId");
        c2woA0p.A01("thumbnailUrl");
        c2woA0p.A01("bluePostUrl");
        c2woA0p.A01("secondaryThumbnailUrl");
        c2woA0p.A01("eventTimestampMs");
        c2woA0p.A01("eventInterestedNum");
        c2woA0p.A01("eventGoingNum");
        c2woA0p.A01("folderKey");
        c2woA0p.A01("folderGroupId");
        c2woA0p.A01("bannerText");
        c2woA0p.A01("mediaHeight");
        c2woA0p.A01("mediaWidth");
        c2woA0p.A01("mediaType");
        c2woA0p.A01("messageId");
        c2woA0p.A01("mediaPreviewUrl");
        c2woA0p.A01("messageRecipientName");
        c2woA0p.A01("messageRecipientId");
        c2woA0p.A01("mediaId");
        c2woA0p.A01("isThreadJoined");
        c2woA0p.A01("rankingServiceId");
        c2woA0p.A01("requestId");
        c2woA0p.A01("rankingScore");
        c2woA0p.A01("reactionList");
        c2woA0p.A01("replyMessageList");
        c2woA0p.A01("immersiveMessageList");
        c2woA0p.A01("attachmentList");
        c2woA0p.A01("messageAttachmentList");
        c2woA0p.A01("memberList");
        c2woA0p.A01("birthdayGenAiContent");
        c2woA0p.A01("event");
        c2woA0p.A01("messageTimeStamp");
        c2woA0p.A01("contextLineBoldIndexPositions");
        c2woA0p.A01("isSeen");
        c2woA0p.A01("threadType");
        c2woA0p.A01("contentTimestampMs");
        c2woA0p.A01("requestTimeStampMs");
        c2woA0p.A01("scenario");
        c2woA0p.A01("secondaryMessageId");
        c2woA0p.A01("absolutePositionInFeed");
        c2woA0p.A01("capabilities");
        c2woA0p.A01("dominantColor");
        c2woA0p.A01("threadInviteLink");
        c2woA0p.A01("contentSubtype");
        c2woA0p.A01("momentCardType");
        c2woA0p.A01("isFullScreen");
        c2woA0p.A01("tapToFullscreen");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = HighlightsFeedContent.A0t;
        C47R[] c47rArr2 = new C47R[52];
        C5IV c5iv = C5IV.A01;
        OIH oih = OIH.A01;
        C47R c47rA00 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA002 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA003 = AbstractC53297QAy.A00(c5iv);
        C5IY c5iy = C5IY.A01;
        C47R c47rA004 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA005 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA006 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA007 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA008 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA009 = AbstractC53297QAy.A00(oih);
        C47R c47rA0010 = AbstractC53297QAy.A00(oih);
        C47R c47rA0011 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA0012 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA0013 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0014 = AbstractC53297QAy.A00(oih);
        C47R c47rA0015 = AbstractC53297QAy.A00(oih);
        C47R c47rA0016 = AbstractC53297QAy.A00(oih);
        C47R c47rA0017 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0018 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0019 = AbstractC53297QAy.A00(c5iv);
        C47R c47rA0020 = AbstractC53297QAy.A00(c5iy);
        C47R c47rA0021 = AbstractC53297QAy.A00(c5iv);
        C55081RZu c55081RZu = C55081RZu.A01;
        ECH.A1Y(new C47R[]{AbstractC53297QAy.A00(C55084RZx.A00), c47rArr[28], c47rArr[29], c47rArr[30], c47rArr[31], c47rArr[32], c47rArr[33], c47rArr[34], c47rArr[35], AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c55081RZu), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(oih), AbstractC53297QAy.A00(c5iv), oih, AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iy), AbstractC53297QAy.A00(c5iv), c55081RZu, c55081RZu}, C18O.A1X(new C47R[]{c5iv, c5iv, oih, c47rA00, c47rA002, c47rA003, c47rA004, c47rA005, c47rA006, c47rA007, c47rA008, c47rA009, c47rA0010, c47rA0011, c47rA0012, c47rA0013, c47rA0014, c47rA0015, c47rA0016, c47rA0017, c47rA0018, c47rA0019, c47rA0020, c47rA0021, AbstractC53297QAy.A00(c55081RZu), AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c5iv)}, c47rArr2) ? 1 : 0, c47rArr2);
        return c47rArr2;
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = HighlightsFeedContent.A0t;
        Long l = null;
        Long l2 = null;
        Integer num = null;
        String strA0k = null;
        Long l3 = null;
        String strA0k2 = null;
        String strA0k3 = null;
        Long l4 = null;
        String strA0k4 = null;
        Long l5 = null;
        String strA0k5 = null;
        Boolean bool = null;
        Integer num2 = null;
        String strAND = null;
        String strAND2 = null;
        String strA0k6 = null;
        String strA0k7 = null;
        String strA0k8 = null;
        Long l6 = null;
        String strA0k9 = null;
        String strA0k10 = null;
        String strA0k11 = null;
        Long l7 = null;
        Integer num3 = null;
        Integer num4 = null;
        Long l8 = null;
        Long l9 = null;
        String strA0k12 = null;
        Integer num5 = null;
        Integer num6 = null;
        Integer num7 = null;
        String strA0k13 = null;
        String strA0k14 = null;
        String strA0k15 = null;
        Long l10 = null;
        String strA0k16 = null;
        Boolean bool2 = null;
        String strA0k17 = null;
        String strA0k18 = null;
        Double d = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        List list7 = null;
        List list8 = null;
        int i6 = 0;
        int i7 = 0;
        boolean z = true;
        int iAN0 = 0;
        int iAN02 = 0;
        boolean zAMi = false;
        boolean zAMi2 = false;
        do {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                    i7 |= 1;
                    break;
                case 1:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    i7 |= 2;
                    break;
                case 2:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                    i7 |= 4;
                    break;
                case 3:
                    strA0k6 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 3);
                    i7 |= 8;
                    break;
                case 4:
                    strA0k7 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 4);
                    i7 |= 16;
                    break;
                case 5:
                    strA0k8 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 5);
                    i7 |= 32;
                    break;
                case 6:
                    l6 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 6);
                    i7 |= 64;
                    break;
                case 7:
                    strA0k9 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 7);
                    i = i7 | 128;
                    i7 = i;
                    break;
                case 8:
                    strA0k10 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 8);
                    i = i7 | 256;
                    i7 = i;
                    break;
                case 9:
                    strA0k11 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 9);
                    i = i7 | 512;
                    i7 = i;
                    break;
                case 10:
                    l7 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 10);
                    i = i7 | 1024;
                    i7 = i;
                    break;
                case 11:
                    num3 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 11);
                    i = i7 | EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    i7 = i;
                    break;
                case 12:
                    num4 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 12);
                    i = i7 | 4096;
                    i7 = i;
                    break;
                case 13:
                    l8 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 13);
                    i = i7 | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    i7 = i;
                    break;
                case 14:
                    l9 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 14);
                    i = i7 | Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    i7 = i;
                    break;
                case 15:
                    strA0k12 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 15);
                    i2 = Constants.LOAD_RESULT_PGO;
                    i7 |= i2;
                    break;
                case 16:
                    num5 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 16);
                    i2 = 65536;
                    i7 |= i2;
                    break;
                case 17:
                    num6 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 17);
                    i2 = 131072;
                    i7 |= i2;
                    break;
                case 18:
                    num7 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 18);
                    i2 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                    i7 |= i2;
                    break;
                case 19:
                    strA0k13 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 19);
                    i7 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                    break;
                case 20:
                    strA0k14 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 20);
                    i3 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 21:
                    strA0k15 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 21);
                    i3 = 2097152;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 22:
                    l10 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 22);
                    i3 = 4194304;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 23:
                    strA0k16 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 23);
                    i3 = DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 24:
                    bool2 = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 24);
                    i3 = EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 25:
                    strA0k17 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 25);
                    i3 = 33554432;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 26:
                    strA0k18 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 26);
                    i3 = 67108864;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 27:
                    d = (Double) interfaceC56098RvoABN.AN6(C55084RZx.A00, serialDescriptor, 27);
                    i3 = 134217728;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 28:
                    list = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 28);
                    i3 = 268435456;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 29:
                    list2 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 29);
                    i3 = Kaleidoscope.KS_CLASSIFY_SKIP_FORMAT_IDENTIFICATION;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 30:
                    list3 = (List) interfaceC56098RvoABN.AN8(c47rArr[30], serialDescriptor, 30);
                    i3 = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
                    i = i3 | i7;
                    i7 = i;
                    break;
                case 31:
                    list4 = (List) interfaceC56098RvoABN.AN8(c47rArr[31], serialDescriptor, 31);
                    i2 = Integer.MIN_VALUE;
                    i7 |= i2;
                    break;
                case 32:
                    list5 = (List) interfaceC56098RvoABN.AN8(c47rArr[32], serialDescriptor, 32);
                    i6 |= 1;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    list6 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 33);
                    i6 |= 2;
                    break;
                case 34:
                    list7 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 34);
                    i6 |= 4;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    list8 = (List) ECJ.A0e(serialDescriptor, interfaceC56098RvoABN, c47rArr, 35);
                    i6 |= 8;
                    break;
                case 36:
                    l5 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 36);
                    i6 |= 16;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    strA0k5 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 37);
                    i6 |= 32;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    bool = (Boolean) interfaceC56098RvoABN.AN6(C55081RZu.A01, serialDescriptor, 38);
                    i6 |= 64;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    num2 = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 39);
                    i4 = i6 | 128;
                    i6 = i4;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    l2 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 40);
                    i4 = i6 | 256;
                    i6 = i4;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    l = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 41);
                    i4 = i6 | 512;
                    i6 = i4;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 42);
                    i4 = i6 | 1024;
                    i6 = i4;
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 43);
                    i4 = i6 | EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    i6 = i4;
                    break;
                case 44:
                    iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 44);
                    i4 = i6 | 4096;
                    i6 = i4;
                    break;
                case 45:
                    l3 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 45);
                    i4 = i6 | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                    i6 = i4;
                    break;
                case 46:
                    strA0k2 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 46);
                    i4 = i6 | Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                    i6 = i4;
                    break;
                case 47:
                    strA0k3 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 47);
                    i5 = Constants.LOAD_RESULT_PGO;
                    i6 |= i5;
                    break;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    l4 = (Long) interfaceC56098RvoABN.AN6(C5IY.A01, serialDescriptor, 48);
                    i5 = 65536;
                    i6 |= i5;
                    break;
                case 49:
                    strA0k4 = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 49);
                    i5 = 131072;
                    i6 |= i5;
                    break;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 50);
                    i5 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                    i6 |= i5;
                    break;
                case 51:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 51);
                    i6 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        } while (z);
        interfaceC56098RvoABN.ARV(serialDescriptor);
        if (7 != (i7 & 7)) {
            int[] iArr = {i7, i6};
            int[] iArr2 = {7, 0};
            ArrayList arrayListA0v = AbstractC22355AkG.A0v(serialDescriptor, 2);
            int i8 = 0;
            do {
                int i9 = iArr2[i8] & (iArr[i8] ^ (-1));
                if (i9 != 0) {
                    int i10 = 0;
                    do {
                        if ((i9 & 1) != 0) {
                            arrayListA0v.add(serialDescriptor.AlO((i8 * 32) + i10));
                        }
                        i9 >>>= 1;
                        i10++;
                    } while (i10 < 32);
                }
                i8++;
            } while (i8 < 2);
            throw new C36257HLh(serialDescriptor.BD6(), arrayListA0v);
        }
        HighlightsFeedContent highlightsFeedContent = new HighlightsFeedContent();
        highlightsFeedContent.A0O = strAND2;
        highlightsFeedContent.A0Y = strAND;
        highlightsFeedContent.A01 = iAN0;
        if ((i7 & 8) == 0) {
            highlightsFeedContent.A0d = null;
        } else {
            highlightsFeedContent.A0d = strA0k6;
        }
        if ((i7 & 16) == 0) {
            highlightsFeedContent.A0U = null;
        } else {
            highlightsFeedContent.A0U = strA0k7;
        }
        if ((i7 & 32) == 0) {
            highlightsFeedContent.A0P = null;
        } else {
            highlightsFeedContent.A0P = strA0k8;
        }
        if ((i7 & 64) == 0) {
            highlightsFeedContent.A0L = null;
        } else {
            highlightsFeedContent.A0L = l6;
        }
        if ((i7 & 128) == 0) {
            highlightsFeedContent.A0f = null;
        } else {
            highlightsFeedContent.A0f = strA0k9;
        }
        if ((i7 & 256) == 0) {
            highlightsFeedContent.A0N = null;
        } else {
            highlightsFeedContent.A0N = strA0k10;
        }
        if ((i7 & 512) == 0) {
            highlightsFeedContent.A0c = null;
        } else {
            highlightsFeedContent.A0c = strA0k11;
        }
        if ((i7 & 1024) == 0) {
            highlightsFeedContent.A0F = null;
        } else {
            highlightsFeedContent.A0F = l7;
        }
        if ((i7 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
            highlightsFeedContent.A06 = null;
        } else {
            highlightsFeedContent.A06 = num3;
        }
        if ((i7 & 4096) == 0) {
            highlightsFeedContent.A05 = null;
        } else {
            highlightsFeedContent.A05 = num4;
        }
        if ((i7 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
            highlightsFeedContent.A0H = null;
        } else {
            highlightsFeedContent.A0H = l8;
        }
        if ((i7 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) == 0) {
            highlightsFeedContent.A0G = null;
        } else {
            highlightsFeedContent.A0G = l9;
        }
        if ((i7 & Constants.LOAD_RESULT_PGO) == 0) {
            highlightsFeedContent.A0M = null;
        } else {
            highlightsFeedContent.A0M = strA0k12;
        }
        if ((i7 & 65536) == 0) {
            highlightsFeedContent.A07 = null;
        } else {
            highlightsFeedContent.A07 = num5;
        }
        if ((i7 & 131072) == 0) {
            highlightsFeedContent.A09 = null;
        } else {
            highlightsFeedContent.A09 = num6;
        }
        if ((i7 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) == 0) {
            highlightsFeedContent.A08 = null;
        } else {
            highlightsFeedContent.A08 = num7;
        }
        if ((i7 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) == 0) {
            highlightsFeedContent.A0V = null;
        } else {
            highlightsFeedContent.A0V = strA0k13;
        }
        if ((1048576 & i7) == 0) {
            highlightsFeedContent.A0T = null;
        } else {
            highlightsFeedContent.A0T = strA0k14;
        }
        if ((2097152 & i7) == 0) {
            highlightsFeedContent.A0W = null;
        } else {
            highlightsFeedContent.A0W = strA0k15;
        }
        if ((4194304 & i7) == 0) {
            highlightsFeedContent.A0I = null;
        } else {
            highlightsFeedContent.A0I = l10;
        }
        if ((8388608 & i7) == 0) {
            highlightsFeedContent.A0S = null;
        } else {
            highlightsFeedContent.A0S = strA0k16;
        }
        if ((16777216 & i7) == 0) {
            highlightsFeedContent.A03 = null;
        } else {
            highlightsFeedContent.A03 = bool2;
        }
        if ((33554432 & i7) == 0) {
            highlightsFeedContent.A0Z = null;
        } else {
            highlightsFeedContent.A0Z = strA0k17;
        }
        if ((67108864 & i7) == 0) {
            highlightsFeedContent.A0a = null;
        } else {
            highlightsFeedContent.A0a = strA0k18;
        }
        if ((134217728 & i7) == 0) {
            highlightsFeedContent.A04 = null;
        } else {
            highlightsFeedContent.A04 = d;
        }
        if ((268435456 & i7) == 0) {
            list = C17700kr.A00;
        }
        highlightsFeedContent.A0m = list;
        if ((536870912 & i7) == 0) {
            list2 = C17700kr.A00;
        }
        highlightsFeedContent.A0n = list2;
        if ((1073741824 & i7) == 0) {
            list3 = C17700kr.A00;
        }
        highlightsFeedContent.A0j = list3;
        if ((i7 & Integer.MIN_VALUE) == 0) {
            list4 = C17700kr.A00;
        }
        highlightsFeedContent.A0g = list4;
        if ((i6 & 1) == 0) {
            list5 = C17700kr.A00;
        }
        highlightsFeedContent.A0l = list5;
        if ((i6 & 2) == 0) {
            list6 = C17700kr.A00;
        }
        highlightsFeedContent.A0k = list6;
        if ((i6 & 4) == 0) {
            list7 = C17700kr.A00;
        }
        highlightsFeedContent.A0h = list7;
        if ((i6 & 8) == 0) {
            list8 = C17700kr.A00;
        }
        highlightsFeedContent.A0i = list8;
        if ((i6 & 16) == 0) {
            highlightsFeedContent.A0J = null;
        } else {
            highlightsFeedContent.A0J = l5;
        }
        if ((i6 & 32) == 0) {
            highlightsFeedContent.A0Q = null;
        } else {
            highlightsFeedContent.A0Q = strA0k5;
        }
        if ((i6 & 64) == 0) {
            highlightsFeedContent.A02 = null;
        } else {
            highlightsFeedContent.A02 = bool;
        }
        if ((i6 & 128) == 0) {
            highlightsFeedContent.A0B = null;
        } else {
            highlightsFeedContent.A0B = num2;
        }
        if ((i6 & 256) == 0) {
            highlightsFeedContent.A0E = null;
        } else {
            highlightsFeedContent.A0E = l2;
        }
        if ((i6 & 512) == 0) {
            highlightsFeedContent.A0K = null;
        } else {
            highlightsFeedContent.A0K = l;
        }
        if ((i6 & 1024) == 0) {
            highlightsFeedContent.A0A = null;
        } else {
            highlightsFeedContent.A0A = num;
        }
        if ((i6 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0) {
            highlightsFeedContent.A0b = null;
        } else {
            highlightsFeedContent.A0b = strA0k;
        }
        if ((i6 & 4096) == 0) {
            iAN02 = -1;
        }
        highlightsFeedContent.A00 = iAN02;
        if ((i6 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) == 0) {
            highlightsFeedContent.A0C = null;
        } else {
            highlightsFeedContent.A0C = l3;
        }
        if ((i6 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) == 0) {
            highlightsFeedContent.A0R = null;
        } else {
            highlightsFeedContent.A0R = strA0k2;
        }
        if ((i6 & Constants.LOAD_RESULT_PGO) == 0) {
            highlightsFeedContent.A0e = null;
        } else {
            highlightsFeedContent.A0e = strA0k3;
        }
        if ((i6 & 65536) == 0) {
            highlightsFeedContent.A0D = null;
        } else {
            highlightsFeedContent.A0D = l4;
        }
        if ((i6 & 131072) == 0) {
            highlightsFeedContent.A0X = null;
        } else {
            highlightsFeedContent.A0X = strA0k4;
        }
        if ((i6 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) == 0) {
            highlightsFeedContent.A0r = true;
        } else {
            highlightsFeedContent.A0r = zAMi;
        }
        if ((i6 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) == 0) {
            highlightsFeedContent.A0s = true;
        } else {
            highlightsFeedContent.A0s = zAMi2;
        }
        ECL.A0N(highlightsFeedContent);
        return highlightsFeedContent;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, highlightsFeedContent);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = HighlightsFeedContent.A0t;
        oz0ABO.ARA(highlightsFeedContent.A0O, serialDescriptor, 0);
        oz0ABO.ARA(highlightsFeedContent.A0Y, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, highlightsFeedContent.A01);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || highlightsFeedContent.A0d != null) {
            oz0ABO.AR5(highlightsFeedContent.A0d, C5IV.A01, serialDescriptor, 3);
        }
        if (zD7h || highlightsFeedContent.A0U != null) {
            oz0ABO.AR5(highlightsFeedContent.A0U, C5IV.A01, serialDescriptor, 4);
        }
        if (zD7h || highlightsFeedContent.A0P != null) {
            oz0ABO.AR5(highlightsFeedContent.A0P, C5IV.A01, serialDescriptor, 5);
        }
        if (zD7h || highlightsFeedContent.A0L != null) {
            oz0ABO.AR5(highlightsFeedContent.A0L, C5IY.A01, serialDescriptor, 6);
        }
        if (zD7h || highlightsFeedContent.A0f != null) {
            oz0ABO.AR5(highlightsFeedContent.A0f, C5IV.A01, serialDescriptor, 7);
        }
        if (zD7h || highlightsFeedContent.A0N != null) {
            oz0ABO.AR5(highlightsFeedContent.A0N, C5IV.A01, serialDescriptor, 8);
        }
        if (zD7h || highlightsFeedContent.A0c != null) {
            oz0ABO.AR5(highlightsFeedContent.A0c, C5IV.A01, serialDescriptor, 9);
        }
        if (zD7h || highlightsFeedContent.A0F != null) {
            oz0ABO.AR5(highlightsFeedContent.A0F, C5IY.A01, serialDescriptor, 10);
        }
        if (zD7h || highlightsFeedContent.A06 != null) {
            oz0ABO.AR5(highlightsFeedContent.A06, OIH.A01, serialDescriptor, 11);
        }
        if (zD7h || highlightsFeedContent.A05 != null) {
            oz0ABO.AR5(highlightsFeedContent.A05, OIH.A01, serialDescriptor, 12);
        }
        if (zD7h || highlightsFeedContent.A0H != null) {
            oz0ABO.AR5(highlightsFeedContent.A0H, C5IY.A01, serialDescriptor, 13);
        }
        if (zD7h || highlightsFeedContent.A0G != null) {
            oz0ABO.AR5(highlightsFeedContent.A0G, C5IY.A01, serialDescriptor, 14);
        }
        if (zD7h || highlightsFeedContent.A0M != null) {
            oz0ABO.AR5(highlightsFeedContent.A0M, C5IV.A01, serialDescriptor, 15);
        }
        if (zD7h || highlightsFeedContent.A07 != null) {
            oz0ABO.AR5(highlightsFeedContent.A07, OIH.A01, serialDescriptor, 16);
        }
        if (zD7h || highlightsFeedContent.A09 != null) {
            oz0ABO.AR5(highlightsFeedContent.A09, OIH.A01, serialDescriptor, 17);
        }
        if (zD7h || highlightsFeedContent.A08 != null) {
            oz0ABO.AR5(highlightsFeedContent.A08, OIH.A01, serialDescriptor, 18);
        }
        if (zD7h || highlightsFeedContent.A0V != null) {
            oz0ABO.AR5(highlightsFeedContent.A0V, C5IV.A01, serialDescriptor, 19);
        }
        if (zD7h || highlightsFeedContent.A0T != null) {
            oz0ABO.AR5(highlightsFeedContent.A0T, C5IV.A01, serialDescriptor, 20);
        }
        if (zD7h || highlightsFeedContent.A0W != null) {
            oz0ABO.AR5(highlightsFeedContent.A0W, C5IV.A01, serialDescriptor, 21);
        }
        if (zD7h || highlightsFeedContent.A0I != null) {
            oz0ABO.AR5(highlightsFeedContent.A0I, C5IY.A01, serialDescriptor, 22);
        }
        if (zD7h || highlightsFeedContent.A0S != null) {
            oz0ABO.AR5(highlightsFeedContent.A0S, C5IV.A01, serialDescriptor, 23);
        }
        if (zD7h || highlightsFeedContent.A03 != null) {
            oz0ABO.AR5(highlightsFeedContent.A03, C55081RZu.A01, serialDescriptor, 24);
        }
        if (zD7h || highlightsFeedContent.A0Z != null) {
            oz0ABO.AR5(highlightsFeedContent.A0Z, C5IV.A01, serialDescriptor, 25);
        }
        if (zD7h || highlightsFeedContent.A0a != null) {
            oz0ABO.AR5(highlightsFeedContent.A0a, C5IV.A01, serialDescriptor, 26);
        }
        if (zD7h || highlightsFeedContent.A04 != null) {
            oz0ABO.AR5(highlightsFeedContent.A04, C55084RZx.A00, serialDescriptor, 27);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0m, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0m, c47rArr[28], serialDescriptor, 28);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0n, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0n, c47rArr[29], serialDescriptor, 29);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0j, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0j, c47rArr[30], serialDescriptor, 30);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0g, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0g, c47rArr[31], serialDescriptor, 31);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0l, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0l, c47rArr[32], serialDescriptor, 32);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0k, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0k, c47rArr[33], serialDescriptor, 33);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0h, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0h, c47rArr[34], serialDescriptor, 34);
        }
        if (zD7h || !C24750yX.areEqual(highlightsFeedContent.A0i, C17700kr.A00)) {
            oz0ABO.AR6(highlightsFeedContent.A0i, c47rArr[35], serialDescriptor, 35);
        }
        if (zD7h || highlightsFeedContent.A0J != null) {
            oz0ABO.AR5(highlightsFeedContent.A0J, C5IY.A01, serialDescriptor, 36);
        }
        if (zD7h || highlightsFeedContent.A0Q != null) {
            oz0ABO.AR5(highlightsFeedContent.A0Q, C5IV.A01, serialDescriptor, 37);
        }
        if (zD7h || highlightsFeedContent.A02 != null) {
            oz0ABO.AR5(highlightsFeedContent.A02, C55081RZu.A01, serialDescriptor, 38);
        }
        if (zD7h || highlightsFeedContent.A0B != null) {
            oz0ABO.AR5(highlightsFeedContent.A0B, OIH.A01, serialDescriptor, 39);
        }
        if (zD7h || highlightsFeedContent.A0E != null) {
            oz0ABO.AR5(highlightsFeedContent.A0E, C5IY.A01, serialDescriptor, 40);
        }
        if (zD7h || highlightsFeedContent.A0K != null) {
            oz0ABO.AR5(highlightsFeedContent.A0K, C5IY.A01, serialDescriptor, 41);
        }
        if (zD7h || highlightsFeedContent.A0A != null) {
            oz0ABO.AR5(highlightsFeedContent.A0A, OIH.A01, serialDescriptor, 42);
        }
        if (zD7h || highlightsFeedContent.A0b != null) {
            oz0ABO.AR5(highlightsFeedContent.A0b, C5IV.A01, serialDescriptor, 43);
        }
        if (zD7h || highlightsFeedContent.A00 != -1) {
            oz0ABO.AR1(serialDescriptor, 44, highlightsFeedContent.A00);
        }
        if (zD7h || highlightsFeedContent.A0C != null) {
            oz0ABO.AR5(highlightsFeedContent.A0C, C5IY.A01, serialDescriptor, 45);
        }
        if (zD7h || highlightsFeedContent.A0R != null) {
            oz0ABO.AR5(highlightsFeedContent.A0R, C5IV.A01, serialDescriptor, 46);
        }
        if (zD7h || highlightsFeedContent.A0e != null) {
            oz0ABO.AR5(highlightsFeedContent.A0e, C5IV.A01, serialDescriptor, 47);
        }
        if (zD7h || highlightsFeedContent.A0D != null) {
            oz0ABO.AR5(highlightsFeedContent.A0D, C5IY.A01, serialDescriptor, 48);
        }
        if (zD7h || highlightsFeedContent.A0X != null) {
            oz0ABO.AR5(highlightsFeedContent.A0X, C5IV.A01, serialDescriptor, 49);
        }
        if (zD7h || highlightsFeedContent.A0r != zA0Q) {
            oz0ABO.AQs(serialDescriptor, 50, highlightsFeedContent.A0r);
        }
        if (zD7h || highlightsFeedContent.A0s != zA0Q) {
            oz0ABO.AQs(serialDescriptor, 51, highlightsFeedContent.A0s);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
