package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import android.util.Xml;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import redex.C$StoreFenceHelper;

/* renamed from: X.RjV */
/* loaded from: classes10.dex */
public class C55504RjV extends DefaultHandler implements InterfaceC55612RlZ {
    public String A02;
    public XmlPullParserFactory A04;
    public static final Pattern A0C = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern A08 = Pattern.compile("CC([1-4])=.*");
    public static final Pattern A09 = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final Pattern A0A = Pattern.compile("^https?:\\/\\/[^\\/]+(\\/.+)$");
    public static final int[] A0B = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public C52419Pn0 A01 = null;
    public long A00 = 0;
    public boolean A07 = false;
    public boolean A05 = false;
    public String A03 = StrictModeDI.empty;
    public boolean A06 = false;

    public C55504RjV() {
        try {
            this.A04 = XmlPullParserFactory.newInstance();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } catch (XmlPullParserException e) {
            throw C18N.A0r("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    public static float A00(XmlPullParser xmlPullParser, float f) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f;
        }
        Matcher matcher = A0C.matcher(attributeValue);
        if (!matcher.matches()) {
            return f;
        }
        int iA0H = AbstractC50864Ofz.A0H(matcher, 1);
        float f2 = iA0H;
        return !TextUtils.isEmpty(matcher.group(2)) ? f2 / Integer.parseInt(r1) : f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0088 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -2060497896:
                    str2 = "subtitle";
                    if (str.equals(str2)) {
                        return 128;
                    }
                    break;
                case -1724546052:
                    if (str.equals("description")) {
                        return 512;
                    }
                    break;
                case -1580883024:
                    if (str.equals("enhanced-audio-intelligibility")) {
                        return EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                    }
                    break;
                case -1574842690:
                    str2 = "forced_subtitle";
                    if (str.equals(str2)) {
                    }
                    break;
                case -1408024454:
                    return !str.equals("alternate") ? 0 : 2;
                case -1396432756:
                    str2 = "forced-subtitle";
                    if (str.equals(str2)) {
                    }
                    break;
                case 99825:
                    if (str.equals("dub")) {
                        return 16;
                    }
                    break;
                case 3343801:
                    if (str.equals("main")) {
                        return 1;
                    }
                    break;
                case 3530173:
                    if (str.equals("sign")) {
                        return 256;
                    }
                    break;
                case 552573414:
                    if (str.equals("caption")) {
                        return 64;
                    }
                    break;
                case 899152809:
                    if (str.equals("commentary")) {
                        return 8;
                    }
                    break;
                case 1629013393:
                    if (str.equals("emergency")) {
                        return 32;
                    }
                    break;
                case 1855372047:
                    if (str.equals(AbstractC93724aA.A00(1624))) {
                        return 4;
                    }
                    break;
            }
        }
        return 0;
    }

    public static int A02(String str, XmlPullParser xmlPullParser, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? Integer.parseInt(attributeValue) : i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00d4 A[PHI: r2
      0x00d4: PHI (r2v6 int) = (r2v3 int), (r2v3 int), (r2v4 int), (r2v7 int), (r2v7 int), (r2v7 int), (r2v8 int), (r2v7 int), (r2v9 int), (r2v7 int) binds: [B:112:0x00cd, B:114:0x00d1, B:115:0x00d3, B:91:0x0075, B:93:0x007f, B:103:0x00a5, B:104:0x00a7, B:100:0x009b, B:101:0x009d, B:97:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String str2;
        int i;
        String attributeValue;
        int iBitCount;
        boolean zEquals;
        String str3 = null;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            str3 = attributeValue2;
        }
        int iA02 = -1;
        switch (str3.hashCode()) {
            case -2128649360:
                str = "urn:dts:dash:audio_channel_configuration:2012";
                if (str3.equals(str)) {
                    i = -1;
                    int iA022 = A02("value", xmlPullParser, -1);
                    if (iA022 > 0 && iA022 < 33) {
                        i = iA022;
                    }
                    iA02 = i;
                    break;
                }
                break;
            case -1352850286:
                if (str3.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    iA02 = A02("value", xmlPullParser, -1);
                    break;
                }
                break;
            case -1138141449:
                str2 = "tag:dolby.com,2014:dash:audio_channel_configuration:2011";
                if (str3.equals(str2)) {
                    String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                    i = -1;
                    if (attributeValue3 != null) {
                        String lowerCase = Ascii.toLowerCase(attributeValue3);
                        switch (lowerCase.hashCode()) {
                            case 1596796:
                                zEquals = lowerCase.equals("4000");
                                iA02 = 1;
                                if (!zEquals) {
                                    iA02 = i;
                                    break;
                                }
                                break;
                            case 2937391:
                                zEquals = lowerCase.equals("a000");
                                iA02 = 2;
                                if (!zEquals) {
                                }
                                break;
                            case 3094035:
                                if (lowerCase.equals("f801")) {
                                    i = 6;
                                }
                                iA02 = i;
                                break;
                            case 3133436:
                                if (lowerCase.equals("fa01")) {
                                    i = 8;
                                }
                                iA02 = i;
                                break;
                        }
                    }
                }
                break;
            case -986633423:
                if (str3.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    int i2 = -1;
                    int iA023 = A02("value", xmlPullParser, -1);
                    if (iA023 >= 0) {
                        int[] iArr = A0B;
                        if (iA023 < 21) {
                            i2 = iArr[iA023];
                        }
                    }
                    iA02 = i2;
                    break;
                }
                break;
            case -79006963:
                str = "tag:dts.com,2014:dash:audio_channel_configuration:2012";
                if (str3.equals(str)) {
                }
                break;
            case 312179081:
                if (str3.equals("tag:dts.com,2018:uhd:audio_channel_configuration") && (attributeValue = xmlPullParser.getAttributeValue(null, "value")) != null && (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) != 0) {
                    iA02 = iBitCount;
                    break;
                }
                break;
            case 2036691300:
                str2 = "urn:dolby:dash:audio_channel_configuration:2011";
                if (str3.equals(str2)) {
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!AbstractC53791QbN.A01("AudioChannelConfiguration", xmlPullParser));
        return iA02;
    }

    public static int A04(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    public static long A05(String str, XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            Matcher matcher = Util.A06.matcher(attributeValue);
            if (!matcher.matches()) {
                return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
            }
            boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
            String strGroup = matcher.group(3);
            double d = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
            String strGroup2 = matcher.group(5);
            double d2 = d + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
            String strGroup3 = matcher.group(7);
            double d3 = d2 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
            String strGroup4 = matcher.group(10);
            double d4 = d3 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
            String strGroup5 = matcher.group(12);
            double d5 = d4 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
            String strGroup6 = matcher.group(14);
            j = (long) ((d5 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
            if (!zIsEmpty) {
                return -j;
            }
        }
        return j;
    }

    public static long A06(String str, XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? Long.parseLong(attributeValue) : j;
    }

    public static long A07(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair A08(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        byte[] bArrA01;
        UUID uuid;
        String attributeValue2;
        String attributeValue3;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue4 != null) {
            String lowerCase = Ascii.toLowerCase(attributeValue4);
            switch (lowerCase.hashCode()) {
                case -1980789791:
                    if (lowerCase.equals("urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e")) {
                        uuid = AbstractC51151Ol2.A00;
                        attributeValue = null;
                        bArrA01 = null;
                        attributeValue2 = null;
                        break;
                    }
                    attributeValue = null;
                    bArrA01 = null;
                    uuid = null;
                    attributeValue2 = null;
                    break;
                case 489446379:
                    if (lowerCase.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        uuid = AbstractC51151Ol2.A02;
                        attributeValue = null;
                        bArrA01 = null;
                        attributeValue2 = null;
                        break;
                    }
                    attributeValue = null;
                    bArrA01 = null;
                    uuid = null;
                    attributeValue2 = null;
                    break;
                case 755418770:
                    if (lowerCase.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        uuid = AbstractC51151Ol2.A04;
                        attributeValue = null;
                        bArrA01 = null;
                        attributeValue2 = null;
                        break;
                    }
                    attributeValue = null;
                    bArrA01 = null;
                    uuid = null;
                    attributeValue2 = null;
                    break;
                case 1812765994:
                    if (lowerCase.equals("urn:mpeg:dash:mp4protection:2011")) {
                        attributeValue = xmlPullParser.getAttributeValue(null, "value");
                        int attributeCount = xmlPullParser.getAttributeCount();
                        int i = 0;
                        while (true) {
                            if (i >= attributeCount) {
                                attributeValue3 = null;
                            } else {
                                String attributeName = xmlPullParser.getAttributeName(i);
                                int iIndexOf = attributeName.indexOf(58);
                                if (iIndexOf != -1) {
                                    attributeName = AnonymousClass001.A0W(iIndexOf, attributeName);
                                }
                                if (attributeName.equals("default_KID")) {
                                    attributeValue3 = xmlPullParser.getAttributeValue(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(attributeValue3) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue3)) {
                            String[] strArrSplit = attributeValue3.split("\\s+");
                            int length = strArrSplit.length;
                            UUID[] uuidArr = new UUID[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                uuidArr[i2] = UUID.fromString(strArrSplit[i2]);
                            }
                            uuid = AbstractC51151Ol2.A01;
                            bArrA01 = QSb.A01(uuid, null, uuidArr);
                            attributeValue2 = null;
                            break;
                        } else {
                            bArrA01 = null;
                        }
                    } else {
                        attributeValue = null;
                        bArrA01 = null;
                    }
                    uuid = null;
                    attributeValue2 = null;
                    break;
            }
        }
        do {
            xmlPullParser.next();
            if (AbstractC53791QbN.A02("clearkey:Laurl", xmlPullParser) && xmlPullParser.next() == 4) {
                attributeValue2 = xmlPullParser.getText();
            } else if (AbstractC53791QbN.A02("ms:laurl", xmlPullParser)) {
                attributeValue2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (bArrA01 != null) {
                A0J(xmlPullParser);
            } else if (xmlPullParser.getEventType() != 2) {
                UUID uuid2 = AbstractC51151Ol2.A02;
                if (uuid2.equals(uuid) && AbstractC53791QbN.A02("mspr:pro", xmlPullParser) && xmlPullParser.next() == 4) {
                    bArrA01 = QSb.A01(uuid2, Base64.decode(xmlPullParser.getText(), 0), null);
                }
            } else {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = AnonymousClass001.A0W(iIndexOf2, name);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    bArrA01 = Base64.decode(xmlPullParser.getText(), 0);
                    C52577Ppk c52577PpkA00 = QSb.A00(bArrA01);
                    uuid = c52577PpkA00 == null ? null : c52577PpkA00.A01;
                    if (uuid == null) {
                        Log.w("MpdParser", "Skipping malformed cenc:pssh data");
                        bArrA01 = null;
                    }
                }
            }
        } while (!AbstractC53791QbN.A01("ContentProtection", xmlPullParser));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(attributeValue2, "video/mp4", uuid, bArrA01) : null);
    }

    public static C52821Pu0 A09(String str, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        String str2 = attributeValue != null ? attributeValue : "";
        String str3 = null;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 != null) {
            str3 = attributeValue2;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str4 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!AbstractC53791QbN.A01(str, xmlPullParser));
        C52821Pu0 c52821Pu0 = new C52821Pu0();
        c52821Pu0.A01 = str2;
        c52821Pu0.A02 = str3;
        c52821Pu0.A00 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52821Pu0;
    }

    private C53607QRo A0A(String str, String str2, XmlPullParser xmlPullParser) {
        long jA0C;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            jA0C = C18N.A0C(strArrSplit, 0);
            long jA0C2 = strArrSplit.length == 2 ? (C18N.A0C(strArrSplit, 1) - jA0C) + 1 : -1L;
            return new C53607QRo(attributeValue, jA0C, jA0C2);
        }
        jA0C = 0;
        return new C53607QRo(attributeValue, jA0C, jA0C2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    private PMA A0B(PMA pma, XmlPullParser xmlPullParser, long j, long j2, long j3, long j4) throws XmlPullParserException, IOException {
        long jA06 = A06("timescale", xmlPullParser, pma != null ? ((AbstractC52556PpP) pma).A01 : 1L);
        long jA062 = A06("presentationTimeOffset", xmlPullParser, pma != null ? ((AbstractC52556PpP) pma).A00 : 0L);
        long jA063 = A06(TraceFieldType.Duration, xmlPullParser, pma != null ? ((PMD) pma).A02 : -9223372036854775807L);
        long jA064 = A06("startNumber", xmlPullParser, pma != null ? pma.A05 : 1L);
        if (j3 != -9223372036854775807L) {
            j2 = j3;
        }
        long j5 = j2 != Long.MAX_VALUE ? j2 : -9223372036854775807L;
        ?? r10 = 0;
        C53607QRo c53607QRoA0A = null;
        C52555PpO c52555PpOA0D = null;
        do {
            xmlPullParser.next();
            if (AbstractC53791QbN.A02("Initialization", xmlPullParser)) {
                c53607QRoA0A = A0A("sourceURL", "range", xmlPullParser);
                r10 = r10;
            } else if (AbstractC53791QbN.A02("SegmentTimeline", xmlPullParser)) {
                c52555PpOA0D = A0D(null, xmlPullParser);
                r10 = r10;
            } else {
                ArrayList arrayListA0t = r10;
                if (AbstractC53791QbN.A02("SegmentURL", xmlPullParser)) {
                    if (r10 == 0) {
                        arrayListA0t = AnonymousClass001.A0t();
                    }
                    arrayListA0t.add(A0A("media", "mediaRange", xmlPullParser));
                    r10 = arrayListA0t;
                } else {
                    A0J(xmlPullParser);
                    r10 = r10;
                }
            }
        } while (!AbstractC53791QbN.A01("SegmentList", xmlPullParser));
        if (pma != null) {
            if (c53607QRoA0A == null) {
                c53607QRoA0A = ((AbstractC52556PpP) pma).A02;
            }
            if (c52555PpOA0D == null || c52555PpOA0D.A02 == null) {
                List list = pma.A07;
                int i = ((PMD) pma).A00;
                long j6 = pma.A03;
                c52555PpOA0D = new C52555PpO();
                c52555PpOA0D.A02 = list;
                c52555PpOA0D.A00 = i;
                c52555PpOA0D.A01 = j6;
            }
            if (r10 == 0) {
                r10 = pma.A00;
            }
        }
        List list2 = c52555PpOA0D.A02;
        int i2 = c52555PpOA0D.A00;
        long j7 = c52555PpOA0D.A01;
        long jA0B = Util.A0B(j4);
        long jA0B2 = Util.A0B(j);
        PMA pma2 = new PMA();
        ((AbstractC52556PpP) pma2).A02 = c53607QRoA0A;
        ((AbstractC52556PpP) pma2).A01 = jA06;
        ((AbstractC52556PpP) pma2).A00 = jA062;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pma2.A05 = jA064;
        ((PMD) pma2).A02 = jA063;
        pma2.A07 = list2;
        ((PMD) pma2).A01 = j5;
        pma2.A06 = jA0B;
        pma2.A04 = jA0B2;
        ((PMD) pma2).A00 = i2;
        pma2.A03 = j7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pma2.A00 = r10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pma2;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PMB A0C(PMB pmb, List list, XmlPullParser xmlPullParser, long j, long j2, long j3, long j4, boolean z) throws XmlPullParserException, NumberFormatException, IOException {
        boolean z2;
        List list2;
        int i;
        long j5;
        long jA06 = A06("timescale", xmlPullParser, pmb != null ? ((AbstractC52556PpP) pmb).A01 : 1L);
        long jA062 = A06("presentationTimeOffset", xmlPullParser, pmb != null ? ((AbstractC52556PpP) pmb).A00 : 0L);
        long jA063 = A06(TraceFieldType.Duration, xmlPullParser, pmb != null ? ((PMD) pmb).A02 : -9223372036854775807L);
        long jA064 = A06("startNumber", xmlPullParser, pmb != null ? pmb.A05 : 1L);
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                break;
            }
            C52821Pu0 c52821Pu0 = (C52821Pu0) list.get(i2);
            if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", c52821Pu0.A01)) {
                Long.parseLong(c52821Pu0.A02);
                break;
            }
            i2++;
        }
        if (j3 != -9223372036854775807L) {
            j2 = j3;
        }
        long j6 = j2 != Long.MAX_VALUE ? j2 : -9223372036854775807L;
        C53607QRo c53607QRoA0A = null;
        C52773Pt9 c52773Pt9A0E = A0E(pmb != null ? pmb.A02 : null, "media", xmlPullParser);
        C52773Pt9 c52773Pt9A0E2 = A0E(pmb != null ? pmb.A01 : null, "initialization", xmlPullParser);
        C52555PpO c52555PpOA0D = null;
        C52612PqJ c52612PqJ = null;
        do {
            xmlPullParser.next();
            if (AbstractC53791QbN.A02("Initialization", xmlPullParser)) {
                c53607QRoA0A = A0A("sourceURL", "range", xmlPullParser);
            } else if (AbstractC53791QbN.A02("SegmentTimeline", xmlPullParser)) {
                c52612PqJ = null;
                C52773Pt9 c52773Pt9A0E3 = A0E(null, "FBPredictedMedia", xmlPullParser);
                int iA02 = A02("FBPredictedMediaEndNumber", xmlPullParser, -1);
                int iA022 = A02("FBPredictedMediaStartNumber", xmlPullParser, -1);
                int iA023 = A02("FBAverageDuration", xmlPullParser, -1);
                if (c52773Pt9A0E3 != null) {
                    boolean z3 = iA02 != -1;
                    AbstractC116205dI.A06(z3);
                    if (c52773Pt9A0E3 != null) {
                        c52612PqJ = new C52612PqJ();
                        c52612PqJ.A03 = c52773Pt9A0E3;
                        c52612PqJ.A01 = iA02;
                        c52612PqJ.A02 = iA022;
                        c52612PqJ.A00 = iA023;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    c52555PpOA0D = A0D(c52612PqJ, xmlPullParser);
                }
            } else {
                A0J(xmlPullParser);
            }
        } while (!AbstractC53791QbN.A01("SegmentTemplate", xmlPullParser));
        if (pmb != null) {
            if (c53607QRoA0A == null) {
                c53607QRoA0A = ((AbstractC52556PpP) pmb).A02;
            }
            if (c52555PpOA0D == null || c52555PpOA0D.A02 == null) {
                List list3 = pmb.A07;
                int i3 = ((PMD) pmb).A00;
                long j7 = ((PMD) pmb).A03;
                c52555PpOA0D = new C52555PpO();
                c52555PpOA0D.A02 = list3;
                c52555PpOA0D.A00 = i3;
                c52555PpOA0D.A01 = j7;
            }
        }
        long jA0B = Util.A0B(j4);
        long jA0B2 = Util.A0B(j);
        if (c52612PqJ == null || !z) {
            z2 = false;
        } else {
            z2 = true;
            if (!this.A05) {
            }
        }
        if (c52555PpOA0D != null) {
            list2 = c52555PpOA0D.A02;
            i = c52555PpOA0D.A00;
            j5 = c52555PpOA0D.A01;
        } else {
            list2 = null;
            i = 0;
            j5 = 0;
        }
        PMB pmb2 = new PMB();
        ((AbstractC52556PpP) pmb2).A02 = c53607QRoA0A;
        ((AbstractC52556PpP) pmb2).A01 = jA06;
        ((AbstractC52556PpP) pmb2).A00 = jA062;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pmb2.A05 = jA064;
        ((PMD) pmb2).A02 = jA063;
        pmb2.A07 = list2;
        ((PMD) pmb2).A01 = j6;
        pmb2.A06 = jA0B;
        pmb2.A04 = jA0B2;
        ((PMD) pmb2).A00 = i;
        ((PMD) pmb2).A03 = j5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        pmb2.A01 = c52773Pt9A0E2;
        pmb2.A02 = c52773Pt9A0E;
        pmb2.A00 = c52612PqJ;
        if (c52612PqJ != null && z) {
            AbstractC116205dI.A01(list2);
        }
        pmb2.A03 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pmb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C52555PpO A0D(C52612PqJ c52612PqJ, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        boolean z;
        int i;
        int i2;
        int i3;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (this.A07) {
            z = c52612PqJ != null;
        }
        long j = 0;
        long jMax = 0;
        int i4 = 0;
        do {
            xmlPullParser.next();
            if (AbstractC53791QbN.A02("S", xmlPullParser)) {
                long jA06 = A06("t", xmlPullParser, j);
                long jA062 = A06("d", xmlPullParser, -9223372036854775807L);
                int iA02 = A02("r", xmlPullParser, 0) + 1;
                int iA022 = A02("id", xmlPullParser, 0);
                jMax = Math.max(jMax, jA062);
                C52873Put c52873Put = new C52873Put();
                c52873Put.A04 = jA06;
                c52873Put.A03 = jA062;
                c52873Put.A02 = iA02;
                c52873Put.A01 = i4;
                c52873Put.A05 = z;
                c52873Put.A00 = iA022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52873Put);
                j = jA06 + (iA02 * jA062);
                i4 += iA02;
            } else {
                A0J(xmlPullParser);
            }
        } while (!AbstractC53791QbN.A01("SegmentTimeline", xmlPullParser));
        arrayListA0t.isEmpty();
        if (!z || (i2 = c52612PqJ.A02) <= 0 || (i3 = c52612PqJ.A00) <= 0) {
            i = i4;
        } else {
            int i5 = c52612PqJ.A01;
            if (((i5 - i2) - i4) + 1 > 0) {
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int i6 = i5 + 1;
                int i7 = (i6 - i2) - i4;
                long j2 = ((C52873Put) arrayListA0t.get(0)).A04 - (i3 * i7);
                C52873Put c52873Put2 = new C52873Put();
                c52873Put2.A04 = j2;
                c52873Put2.A03 = i3;
                c52873Put2.A02 = i7;
                c52873Put2.A01 = 0;
                c52873Put2.A05 = true;
                c52873Put2.A00 = i5 - i4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t2.add(c52873Put2);
                i = i4 + i7;
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C52873Put c52873Put3 = (C52873Put) it.next();
                    int i8 = c52873Put3.A00;
                    if (i8 <= 0) {
                        i8 = i6 - (i4 - c52873Put3.A01);
                    }
                    long j3 = c52873Put3.A04;
                    long j4 = c52873Put3.A03;
                    int i9 = c52873Put3.A02;
                    int i10 = c52873Put3.A01 + i7;
                    C52873Put c52873Put4 = new C52873Put();
                    c52873Put4.A04 = j3;
                    c52873Put4.A03 = j4;
                    c52873Put4.A02 = i9;
                    c52873Put4.A01 = i10;
                    c52873Put4.A05 = true;
                    c52873Put4.A00 = i8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t2.add(c52873Put4);
                }
                arrayListA0t = arrayListA0t2;
            }
        }
        C52555PpO c52555PpO = new C52555PpO();
        c52555PpO.A02 = arrayListA0t;
        c52555PpO.A00 = i;
        c52555PpO.A01 = jMax;
        return c52555PpO;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C52773Pt9 A0E(C52773Pt9 c52773Pt9, String str, XmlPullParser xmlPullParser) {
        String strSubstring;
        int i;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return c52773Pt9;
        }
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        strArr[0] = "";
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int length = attributeValue.length();
            if (i2 >= length) {
                C52773Pt9 c52773Pt92 = new C52773Pt9();
                c52773Pt92.A03 = strArr;
                c52773Pt92.A01 = iArr;
                c52773Pt92.A02 = strArr2;
                c52773Pt92.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52773Pt92;
            }
            int iIndexOf = attributeValue.indexOf("$", i2);
            if (iIndexOf == -1) {
                strArr[i3] = AbstractC10760Rg.A0Z(strArr[i3], attributeValue.substring(i2));
                i2 = length;
            } else if (iIndexOf != i2) {
                strArr[i3] = AbstractC10760Rg.A0Z(strArr[i3], attributeValue.substring(i2, iIndexOf));
                i2 = iIndexOf;
            } else if (attributeValue.startsWith("$$", i2)) {
                strArr[i3] = AbstractC10760Rg.A0Z(strArr[i3], "$");
                i2 += 2;
            } else {
                int i4 = i2 + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i4);
                String strSubstring2 = attributeValue.substring(i4, iIndexOf2);
                if (!strSubstring2.equals("RepresentationID")) {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = AbstractC10760Rg.A0Z(strSubstring, "d");
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    switch (strSubstring2.hashCode()) {
                        case -1950496919:
                            if (!strSubstring2.equals("Number")) {
                                break;
                            } else {
                                iArr[i3] = 2;
                                strArr2[i3] = strSubstring;
                                break;
                            }
                        case 2606829:
                            if (!strSubstring2.equals("Time")) {
                                break;
                            } else {
                                i = 4;
                                iArr[i3] = i;
                                strArr2[i3] = strSubstring;
                                break;
                            }
                        case 38199441:
                            if (!strSubstring2.equals("Bandwidth")) {
                                break;
                            } else {
                                i = 3;
                                iArr[i3] = i;
                                strArr2[i3] = strSubstring;
                                break;
                            }
                    }
                } else {
                    iArr[i3] = 1;
                }
                i3++;
                strArr[i3] = "";
                i2 = iIndexOf2 + 1;
            }
        }
        throw AbstractC10760Rg.A04("Invalid template: ", attributeValue);
    }

    private String A0F(StringBuilder sb, List list) {
        String strA0Z = "";
        sb.append(AbstractC10760Rg.A0k("VideoId: ", this.A03, "\n"));
        sb.append("++++++++++++++++++++++++++++++++++++++++\n");
        sb.append("Is MCM: ");
        sb.append(A0M(list));
        sb.append("\n");
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Iterator it2 = ((QOF) it.next()).A03.iterator();
            int i = 0;
            while (it2.hasNext()) {
                QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                    AbstractC50864Ofz.A1R("Adaptation set ", "\n", sb, i);
                    i++;
                    Iterator it3 = qxxA0Z.A0D.iterator();
                    int i2 = 0;
                    while (it3.hasNext()) {
                        AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it3);
                        sb.append("  [");
                        sb.append(i2);
                        sb.append("]");
                        C132756Mc c132756Mc = abstractC54000QlNA0b.A03;
                        String str = c132756Mc.A0b;
                        sb.append(str);
                        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sb.append(c132756Mc.A0Q);
                        sb.append("x");
                        sb.append(c132756Mc.A0D);
                        sb.append(",aoai: ");
                        C6PB c6pbA00 = C6PB.A00(c132756Mc);
                        sb.append(c6pbA00.A0B);
                        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sb.append(c6pbA00.A07);
                        sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        sb.append(c132756Mc.A05);
                        sb.append("bps\n");
                        i2++;
                        Number num = new Integer(0);
                        if (mapA0w.containsKey(str) && (num = AbstractC50863Ofy.A0j(str, mapA0w)) == null) {
                            num = new Integer(0);
                        }
                        AnonymousClass001.A1E(str, mapA0w, num.intValue() + 1);
                    }
                }
            }
        }
        sb.append("----------------------------------------\n");
        if (!mapA0w.isEmpty()) {
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                strA0Z = AbstractC10760Rg.A0Z(AbstractC10760Rg.A0Z(strA0Z, String.format(Locale.US, "%d%s", entryA13.getValue(), entryA13.getKey())), "+");
            }
            int length = strA0Z.length();
            if (length > 1) {
                return strA0Z.substring(0, length - 1);
            }
        }
        return strA0Z;
    }

    public static ArrayList A0G(List list, XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, NumberFormatException, IOException {
        int i;
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        if (attributeValue != null) {
            i = Integer.parseInt(attributeValue);
        } else {
            i = Integer.MIN_VALUE;
            if (z) {
                i = 1;
            }
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                A0J(xmlPullParser);
            }
        } while (!AbstractC53791QbN.A01("BaseURL", xmlPullParser));
        if (text != null && AbstractC53790QbM.A02(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            C52825Pu4 c52825Pu4 = new C52825Pu4();
            c52825Pu4.A03 = text;
            c52825Pu4.A02 = attributeValue3;
            c52825Pu4.A00 = i;
            c52825Pu4.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC29301Ir.A03(c52825Pu4);
        }
        int iA09 = 0;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (iA09 < list.size()) {
            C52825Pu4 c52825Pu42 = (C52825Pu4) list.get(iA09);
            String strA00 = AbstractC53790QbM.A00(c52825Pu42.A03, text);
            String str = attributeValue3;
            if (attributeValue3 == null) {
                str = strA00;
            }
            if (z) {
                i = c52825Pu42.A00;
                i2 = c52825Pu42.A01;
                str = c52825Pu42.A02;
            }
            C52825Pu4 c52825Pu43 = new C52825Pu4();
            c52825Pu43.A03 = strA00;
            c52825Pu43.A02 = str;
            c52825Pu43.A00 = i;
            c52825Pu43.A01 = i2;
            iA09 = ECK.A09(c52825Pu43, arrayListA0t, iA09);
        }
        return arrayListA0t;
    }

    public static void A0H(ArrayList arrayList) {
        String str;
        for (int i = 0; i < arrayList.size(); i++) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(i);
            UUID uuid = AbstractC51151Ol2.A00;
            if (uuid.equals(schemeData.A02) && (str = schemeData.A00) != null) {
                arrayList.remove(i);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) arrayList.get(i2);
                    if (AbstractC51151Ol2.A01.equals(schemeData2.A02) && schemeData2.A00 == null) {
                        arrayList.set(i2, new DrmInitData.SchemeData(str, schemeData2.A01, uuid, schemeData2.A03));
                    }
                }
                return;
            }
        }
    }

    public static void A0I(ArrayList arrayList) {
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) arrayList.get(size);
            if (schemeData.A03 == null) {
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) arrayList.get(i);
                        if (schemeData2.A03 != null && schemeData.A03 == null && schemeData2.A00(schemeData.A02)) {
                            arrayList.remove(size);
                            break;
                        }
                        i++;
                    }
                }
            }
        }
    }

    public static void A0J(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            return;
        }
        int i = 1;
        while (true) {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 2) {
                i++;
            } else if (xmlPullParser.getEventType() == 3) {
                i--;
            } else {
                continue;
            }
            if (i == 0) {
                return;
            }
        }
    }

    public static boolean A0K(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QOF qof = (QOF) it.next();
            if (qof != null) {
                Iterator it2 = qof.A03.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                    if (qxxA0Z != null && qxxA0Z.A05 == i && (i2 = i2 + 1) > 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean A0L(String str, XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue != null) {
            return attributeValue.equals("true");
        }
        return false;
    }

    public static boolean A0M(List list) {
        String str;
        if (A0K(2, list)) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            QOF qof = (QOF) it.next();
            if (qof != null) {
                Iterator it2 = qof.A03.iterator();
                while (it2.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                    if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                        Iterator it3 = qxxA0Z.A0D.iterator();
                        String str2 = "";
                        while (it3.hasNext()) {
                            AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it3);
                            if (abstractC54000QlNA0b != null && (str = abstractC54000QlNA0b.A03.A0b) != null && !TextUtils.isEmpty(str)) {
                                if (TextUtils.isEmpty(str2)) {
                                    str2 = str;
                                } else if (!str2.equals(str)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1147:0x0032 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1379:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x0621 A[Catch: XmlPullParserException -> 0x15b5, PHI: r96
      0x0621: PHI (r96v15 boolean) = (r96v0 boolean), (r96v16 boolean) binds: [B:1380:0x061f, B:1378:0x061b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1383:0x062b A[PHI: r96
      0x062b: PHI (r96v14 boolean) = (r96v0 boolean), (r96v15 boolean) binds: [B:1380:0x061f, B:1382:0x0629] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1385:0x062f A[Catch: XmlPullParserException -> 0x15b5, PHI: r95 r96
      0x062f: PHI (r95v0 boolean) = (r95v13 boolean), (r95v14 boolean) binds: [B:1384:0x062d, B:1382:0x0629] A[DONT_GENERATE, DONT_INLINE]
      0x062f: PHI (r96v1 boolean) = (r96v14 boolean), (r96v15 boolean) binds: [B:1384:0x062d, B:1382:0x0629] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1387:0x0639 A[PHI: r95 r96
      0x0639: PHI (r95v12 boolean) = (r95v0 boolean), (r95v13 boolean) binds: [B:1386:0x0637, B:1384:0x062d] A[DONT_GENERATE, DONT_INLINE]
      0x0639: PHI (r96v13 boolean) = (r96v1 boolean), (r96v14 boolean) binds: [B:1386:0x0637, B:1384:0x062d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x063d A[Catch: XmlPullParserException -> 0x15b5, PHI: r88 r95 r96
      0x063d: PHI (r88v12 boolean) = (r88v1 boolean), (r88v13 boolean) binds: [B:1386:0x0637, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE]
      0x063d: PHI (r95v11 boolean) = (r95v0 boolean), (r95v12 boolean) binds: [B:1386:0x0637, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE]
      0x063d: PHI (r96v12 boolean) = (r96v1 boolean), (r96v13 boolean) binds: [B:1386:0x0637, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1391:0x0647 A[PHI: r88 r95 r96
      0x0647: PHI (r88v2 boolean) = (r88v12 boolean), (r88v13 boolean) binds: [B:1390:0x0645, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE]
      0x0647: PHI (r95v1 boolean) = (r95v11 boolean), (r95v12 boolean) binds: [B:1390:0x0645, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE]
      0x0647: PHI (r96v2 boolean) = (r96v12 boolean), (r96v13 boolean) binds: [B:1390:0x0645, B:1388:0x063b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1393:0x064b A[Catch: XmlPullParserException -> 0x15b5, PHI: r87 r88 r95 r96
      0x064b: PHI (r87v9 boolean) = (r87v0 boolean), (r87v10 boolean) binds: [B:1392:0x0649, B:1390:0x0645] A[DONT_GENERATE, DONT_INLINE]
      0x064b: PHI (r88v11 boolean) = (r88v2 boolean), (r88v12 boolean) binds: [B:1392:0x0649, B:1390:0x0645] A[DONT_GENERATE, DONT_INLINE]
      0x064b: PHI (r95v10 boolean) = (r95v1 boolean), (r95v11 boolean) binds: [B:1392:0x0649, B:1390:0x0645] A[DONT_GENERATE, DONT_INLINE]
      0x064b: PHI (r96v11 boolean) = (r96v2 boolean), (r96v12 boolean) binds: [B:1392:0x0649, B:1390:0x0645] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1395:0x0659 A[PHI: r87 r88 r95 r96
      0x0659: PHI (r87v8 boolean) = (r87v0 boolean), (r87v9 boolean) binds: [B:1392:0x0649, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x0659: PHI (r88v10 boolean) = (r88v2 boolean), (r88v11 boolean) binds: [B:1392:0x0649, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x0659: PHI (r95v9 boolean) = (r95v1 boolean), (r95v10 boolean) binds: [B:1392:0x0649, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x0659: PHI (r96v10 boolean) = (r96v2 boolean), (r96v11 boolean) binds: [B:1392:0x0649, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1397:0x065d A[Catch: XmlPullParserException -> 0x15b5, PHI: r86 r87 r88 r95 r96
      0x065d: PHI (r86v1 boolean) = (r86v8 boolean), (r86v9 boolean) binds: [B:1396:0x065b, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x065d: PHI (r87v1 boolean) = (r87v8 boolean), (r87v9 boolean) binds: [B:1396:0x065b, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x065d: PHI (r88v3 boolean) = (r88v10 boolean), (r88v11 boolean) binds: [B:1396:0x065b, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x065d: PHI (r95v2 boolean) = (r95v9 boolean), (r95v10 boolean) binds: [B:1396:0x065b, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE]
      0x065d: PHI (r96v3 boolean) = (r96v10 boolean), (r96v11 boolean) binds: [B:1396:0x065b, B:1394:0x0657] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1399:0x066b A[PHI: r86 r87 r88 r95 r96
      0x066b: PHI (r86v7 boolean) = (r86v1 boolean), (r86v8 boolean) binds: [B:1398:0x0669, B:1396:0x065b] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r87v7 boolean) = (r87v1 boolean), (r87v8 boolean) binds: [B:1398:0x0669, B:1396:0x065b] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r88v9 boolean) = (r88v3 boolean), (r88v10 boolean) binds: [B:1398:0x0669, B:1396:0x065b] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r95v8 boolean) = (r95v2 boolean), (r95v9 boolean) binds: [B:1398:0x0669, B:1396:0x065b] A[DONT_GENERATE, DONT_INLINE]
      0x066b: PHI (r96v9 boolean) = (r96v3 boolean), (r96v10 boolean) binds: [B:1398:0x0669, B:1396:0x065b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1401:0x066f A[Catch: XmlPullParserException -> 0x15b5, PHI: r85 r86 r87 r88 r95 r96
      0x066f: PHI (r85v5 boolean) = (r85v0 boolean), (r85v6 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x066f: PHI (r86v6 boolean) = (r86v1 boolean), (r86v7 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x066f: PHI (r87v6 boolean) = (r87v1 boolean), (r87v7 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x066f: PHI (r88v8 boolean) = (r88v3 boolean), (r88v9 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x066f: PHI (r95v7 boolean) = (r95v2 boolean), (r95v8 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x066f: PHI (r96v8 boolean) = (r96v3 boolean), (r96v9 boolean) binds: [B:1398:0x0669, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1403:0x067d A[PHI: r85 r86 r87 r88 r95 r96
      0x067d: PHI (r85v1 boolean) = (r85v5 boolean), (r85v6 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x067d: PHI (r86v2 boolean) = (r86v6 boolean), (r86v7 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x067d: PHI (r87v2 boolean) = (r87v6 boolean), (r87v7 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x067d: PHI (r88v4 boolean) = (r88v8 boolean), (r88v9 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x067d: PHI (r95v3 boolean) = (r95v7 boolean), (r95v8 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]
      0x067d: PHI (r96v4 boolean) = (r96v8 boolean), (r96v9 boolean) binds: [B:1402:0x067b, B:1400:0x066d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1405:0x0681 A[Catch: XmlPullParserException -> 0x15b5, PHI: r83 r85 r86 r87 r88 r95 r96
      0x0681: PHI (r83v4 boolean) = (r83v1 boolean), (r83v5 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r85v4 boolean) = (r85v1 boolean), (r85v5 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r86v5 boolean) = (r86v2 boolean), (r86v6 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r87v5 boolean) = (r87v2 boolean), (r87v6 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r88v7 boolean) = (r88v4 boolean), (r88v8 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r95v6 boolean) = (r95v3 boolean), (r95v7 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE]
      0x0681: PHI (r96v7 boolean) = (r96v4 boolean), (r96v8 boolean) binds: [B:1404:0x067f, B:1402:0x067b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1407:0x068f A[PHI: r83 r85 r86 r87 r88 r95 r96
      0x068f: PHI (r83v3 boolean) = (r83v1 boolean), (r83v4 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r85v3 boolean) = (r85v1 boolean), (r85v4 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r86v4 boolean) = (r86v2 boolean), (r86v5 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r87v4 boolean) = (r87v2 boolean), (r87v5 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r88v6 boolean) = (r88v4 boolean), (r88v7 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r95v5 boolean) = (r95v3 boolean), (r95v6 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]
      0x068f: PHI (r96v6 boolean) = (r96v4 boolean), (r96v7 boolean) binds: [B:1404:0x067f, B:1406:0x068d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1428:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:1522:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:1537:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:1544:0x08db A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1559:0x0911 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1566:0x0936 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1590:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:1597:0x09aa A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1604:0x09ca A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1611:0x09ea A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1624:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:1625:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:1629:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:1630:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:1634:0x0a71 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1637:0x0ae1 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1674:0x0c10 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:1677:0x0c1b  */
    /* JADX WARN: Removed duplicated region for block: B:1680:0x0c56  */
    /* JADX WARN: Removed duplicated region for block: B:1984:0x13c3  */
    /* JADX WARN: Removed duplicated region for block: B:2018:0x144d A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:2021:0x1457 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:2036:0x1492 A[Catch: XmlPullParserException -> 0x15b5, TryCatch #2 {XmlPullParserException -> 0x15b5, blocks: (B:1132:0x0005, B:1134:0x000f, B:1136:0x0019, B:1146:0x0031, B:1141:0x002b, B:1145:0x0030, B:1147:0x0032, B:1149:0x0049, B:1151:0x0057, B:1153:0x0069, B:1154:0x006f, B:1156:0x0075, B:1159:0x0081, B:1161:0x0086, B:1163:0x0098, B:1164:0x009c, B:1166:0x00b5, B:1168:0x00bd, B:1169:0x00d4, B:1171:0x00e1, B:1176:0x0102, B:1179:0x010f, B:1181:0x0135, B:1182:0x0139, B:1185:0x0173, B:1188:0x0187, B:1191:0x019e, B:1193:0x01a4, B:1197:0x01b3, B:1200:0x01bf, B:1203:0x01d3, B:1207:0x01e4, B:1210:0x01f2, B:1212:0x01f6, B:1214:0x0202, B:1215:0x0207, B:1221:0x0226, B:1846:0x1135, B:1847:0x113d, B:1848:0x114a, B:1856:0x115d, B:1858:0x1163, B:1860:0x1186, B:1862:0x118f, B:1864:0x1197, B:1865:0x119f, B:1867:0x11a5, B:1941:0x12d9, B:1870:0x11b0, B:1872:0x11b6, B:1874:0x11c0, B:1875:0x11d9, B:1877:0x11dd, B:1878:0x11e1, B:1881:0x11e8, B:1882:0x1201, B:1884:0x1205, B:1885:0x1209, B:1888:0x1210, B:1889:0x1216, B:1891:0x121c, B:1893:0x1222, B:1895:0x1228, B:1896:0x122e, B:1898:0x1234, B:1900:0x123a, B:1902:0x1244, B:1903:0x124a, B:1905:0x1250, B:1907:0x1256, B:1909:0x125c, B:1910:0x1262, B:1912:0x1268, B:1914:0x126e, B:1916:0x1274, B:1919:0x1279, B:1923:0x1281, B:1927:0x129c, B:1928:0x12a6, B:1930:0x12aa, B:1931:0x12ae, B:1926:0x1295, B:1934:0x12b5, B:1935:0x12ca, B:1937:0x12ce, B:1938:0x12d2, B:1945:0x12fa, B:1946:0x1317, B:1948:0x1328, B:1950:0x132d, B:1953:0x133f, B:1954:0x1347, B:1956:0x134d, B:1957:0x135f, B:1959:0x1365, B:1961:0x136f, B:1962:0x1372, B:1963:0x1375, B:1968:0x1381, B:1970:0x138f, B:1972:0x1395, B:1973:0x1399, B:1975:0x139f, B:1977:0x13ab, B:1979:0x13b1, B:1981:0x13bb, B:2033:0x1484, B:2034:0x148c, B:2036:0x1492, B:2038:0x1498, B:2041:0x14a6, B:2040:0x14a2, B:2044:0x14ac, B:1985:0x13c5, B:1987:0x13d3, B:1988:0x13e1, B:1990:0x13e7, B:1991:0x13eb, B:1993:0x13f1, B:1995:0x13fd, B:1997:0x1403, B:1999:0x140d, B:2001:0x1415, B:2003:0x141b, B:2004:0x1421, B:2005:0x1427, B:2007:0x142d, B:2009:0x1437, B:2011:0x143d, B:2014:0x1444, B:2018:0x144d, B:2019:0x1451, B:2021:0x1457, B:2023:0x1463, B:2025:0x1469, B:2032:0x1480, B:2029:0x1476, B:2031:0x147c, B:2066:0x1595, B:2067:0x159a, B:2051:0x14be, B:2053:0x1543, B:2055:0x1549, B:2059:0x1557, B:2070:0x159d, B:1944:0x12e4, B:2071:0x159e, B:2072:0x15aa, B:1225:0x0237, B:1227:0x023f, B:1228:0x0249, B:1230:0x0254, B:1231:0x0257, B:1233:0x025d, B:1234:0x0261, B:1236:0x0269, B:1237:0x026d, B:1239:0x0275, B:1240:0x0279, B:1241:0x027d, B:1243:0x0285, B:1244:0x02a1, B:1246:0x02a9, B:1247:0x02b3, B:1250:0x02d0, B:1252:0x02df, B:1253:0x02f0, B:1255:0x02f6, B:1256:0x030b, B:1258:0x0313, B:1260:0x031c, B:1261:0x0320, B:1263:0x0329, B:1264:0x032e, B:1267:0x033a, B:1270:0x0344, B:1272:0x035a, B:1274:0x0362, B:1275:0x0385, B:1820:0x10a3, B:1821:0x10ab, B:1822:0x10b8, B:1825:0x10c2, B:1827:0x10c8, B:1830:0x10d5, B:1832:0x10dd, B:1833:0x10ed, B:1834:0x10f0, B:1844:0x112e, B:2064:0x1580, B:2065:0x1594, B:1841:0x1122, B:1840:0x1120, B:1279:0x0394, B:1281:0x039e, B:1284:0x03a8, B:1287:0x03bf, B:1290:0x03cb, B:1293:0x03d7, B:1296:0x0430, B:1298:0x0446, B:1299:0x044a, B:1301:0x0454, B:1302:0x0458, B:1305:0x0464, B:1308:0x0470, B:1309:0x049d, B:1710:0x0d0e, B:1711:0x0d16, B:1712:0x0d23, B:1714:0x0d2b, B:1715:0x0d34, B:1717:0x0d3a, B:1720:0x0d50, B:1721:0x0d54, B:1724:0x0d5c, B:1726:0x0d62, B:1728:0x0d75, B:1729:0x0d7c, B:1730:0x0d7f, B:1731:0x0d81, B:1733:0x0d87, B:1734:0x0d8b, B:1746:0x0de1, B:1748:0x0dee, B:1749:0x0dfc, B:1751:0x0e0d, B:1752:0x0e34, B:1757:0x0e91, B:1753:0x0e38, B:1755:0x0e3c, B:1756:0x0e6e, B:1738:0x0d94, B:1739:0x0d98, B:1742:0x0d9e, B:1744:0x0dab, B:1745:0x0db9, B:1758:0x0e95, B:1313:0x04ac, B:1315:0x04b6, B:1317:0x04be, B:1318:0x04c2, B:1320:0x04c6, B:1321:0x04cd, B:1323:0x04d5, B:1326:0x04df, B:1328:0x04ea, B:1333:0x04f9, B:1336:0x0503, B:1338:0x050b, B:1339:0x0516, B:1341:0x051e, B:1342:0x0524, B:1344:0x052c, B:1345:0x0537, B:1347:0x053f, B:1348:0x054a, B:1350:0x0552, B:1351:0x055d, B:1353:0x0565, B:1356:0x056f, B:1358:0x0577, B:1361:0x0593, B:1362:0x059d, B:1365:0x05ad, B:1368:0x05b7, B:1371:0x05f5, B:1374:0x0605, B:1377:0x0613, B:1381:0x0621, B:1389:0x063d, B:1393:0x064b, B:1401:0x066f, B:1405:0x0681, B:1408:0x0691, B:1411:0x069d, B:1414:0x06a9, B:1417:0x06b5, B:1420:0x06c1, B:1422:0x06cf, B:1426:0x06dd, B:1430:0x06f4, B:1433:0x0701, B:1434:0x0706, B:1438:0x071f, B:1440:0x0725, B:1479:0x07fb, B:1483:0x0806, B:1485:0x080c, B:1486:0x0810, B:1489:0x0820, B:1491:0x0828, B:1494:0x082f, B:1487:0x0813, B:1520:0x088b, B:1525:0x0897, B:1527:0x089d, B:1529:0x08b0, B:1532:0x08bc, B:1538:0x08cd, B:1535:0x08c6, B:1542:0x08d5, B:1544:0x08db, B:1546:0x08ee, B:1548:0x08f3, B:1550:0x08fb, B:1554:0x0905, B:1555:0x0906, B:1557:0x090b, B:1559:0x0911, B:1561:0x0924, B:1562:0x092b, B:1564:0x0930, B:1566:0x0936, B:1568:0x0949, B:1592:0x099d, B:1593:0x099e, B:1569:0x0950, B:1571:0x095b, B:1573:0x095f, B:1574:0x0964, B:1576:0x0968, B:1579:0x0973, B:1582:0x097e, B:1585:0x0987, B:1588:0x0990, B:1594:0x09a1, B:1595:0x09a4, B:1597:0x09aa, B:1600:0x09be, B:1601:0x09c1, B:1602:0x09c4, B:1604:0x09ca, B:1607:0x09de, B:1608:0x09e1, B:1609:0x09e4, B:1611:0x09ea, B:1613:0x09fc, B:1615:0x0a06, B:1617:0x0a0a, B:1619:0x0a18, B:1622:0x0a33, B:1626:0x0a5a, B:1627:0x0a5e, B:1631:0x0a65, B:1632:0x0a69, B:1634:0x0a71, B:1635:0x0ad4, B:1636:0x0adb, B:1674:0x0c10, B:1675:0x0c15, B:1678:0x0c1d, B:1682:0x0c5c, B:1684:0x0c61, B:1637:0x0ae1, B:1639:0x0ae7, B:1640:0x0b15, B:1642:0x0b1b, B:1644:0x0b23, B:1669:0x0bab, B:1647:0x0b2d, B:1649:0x0b33, B:1651:0x0b46, B:1653:0x0b4a, B:1655:0x0b58, B:1668:0x0ba5, B:1656:0x0b65, B:1657:0x0b68, B:1659:0x0b6e, B:1661:0x0b81, B:1663:0x0b85, B:1665:0x0b93, B:1666:0x0ba0, B:1670:0x0baf, B:1672:0x0bb5, B:1495:0x0832, B:1498:0x083a, B:1500:0x0840, B:1501:0x0844, B:1505:0x0856, B:1503:0x0852, B:1507:0x085e, B:1502:0x0847, B:1511:0x0868, B:1513:0x086e, B:1515:0x0874, B:1517:0x087c, B:1435:0x0714, B:1437:0x071a, B:1443:0x072d, B:1445:0x0735, B:1447:0x073f, B:1449:0x0747, B:1450:0x0761, B:1452:0x076a, B:1453:0x0783, B:1455:0x078b, B:1457:0x0793, B:1458:0x0797, B:1460:0x079b, B:1461:0x07a2, B:1463:0x07aa, B:1464:0x07b5, B:1466:0x07bb, B:1467:0x07c6, B:1469:0x07cc, B:1470:0x07d7, B:1472:0x07df, B:1473:0x07e5, B:1475:0x07ed, B:1476:0x07f3, B:1397:0x065d, B:1385:0x062f, B:1685:0x0c6b, B:1687:0x0c73, B:1688:0x0c83, B:1690:0x0c8b, B:1691:0x0ca8, B:1693:0x0cb0, B:1694:0x0ccd, B:1696:0x0cd5, B:1697:0x0cdf, B:1700:0x0ce9, B:1702:0x0cf3, B:1703:0x0cf7, B:1706:0x0cfe, B:1707:0x0d02, B:1709:0x0d0a, B:1759:0x0eaf, B:1761:0x0eb7, B:1764:0x0ec5, B:1767:0x0ed0, B:1768:0x0eec, B:1770:0x0efa, B:1773:0x0f2c, B:1774:0x0f3c, B:1776:0x0f45, B:1777:0x0f4a, B:1779:0x0f4e, B:1780:0x0f56, B:1781:0x0f5a, B:1782:0x0f65, B:1784:0x0f6b, B:1785:0x0f7d, B:1786:0x0f89, B:1787:0x0f91, B:1788:0x0f99, B:1789:0x0fa1, B:1790:0x0fa9, B:1791:0x0fb1, B:1792:0x0fb9, B:1793:0x0fc2, B:1795:0x0fcf, B:1796:0x0fd3, B:1798:0x0fe8, B:1800:0x0ff5, B:1802:0x0ffb, B:1803:0x1008, B:1805:0x100e, B:1806:0x1025, B:1799:0x0ff2, B:1807:0x103e, B:1809:0x1046, B:1810:0x104f, B:1812:0x1057, B:1813:0x106f, B:1815:0x1077, B:1816:0x1092, B:1818:0x109a, B:1819:0x109f, B:1845:0x1131, B:1206:0x01de, B:2073:0x15ab, B:2074:0x15b4, B:2056:0x154a, B:2058:0x1550, B:1137:0x001a, B:1140:0x0021), top: B:2083:0x0005, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:2050:0x14bd  */
    /* JADX WARN: Removed duplicated region for block: B:2162:0x1476 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2208:0x0a32 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55612RlZ
    /* renamed from: A0N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6NL CgQ(Uri uri, InputStream inputStream) throws XmlPullParserException, IllegalStateException, IOException, IllegalArgumentException {
        XmlPullParser xmlPullParserNewPullParser;
        boolean z;
        long jA05;
        long jA052;
        long jA053;
        String str;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Pair pairCreate;
        C6PC c6pc;
        Matcher matcher;
        int iA0H;
        int i7;
        int iA01;
        AbstractC54000QlN abstractC54000QlNA02;
        C55504RjV c55504RjV;
        boolean zA0M;
        ArrayList<QOF> arrayListA0t;
        C6NL c6nl;
        ArrayList arrayListA0t2;
        Iterator it;
        Object obj;
        int iA0D;
        int i8;
        AccessibilityManager accessibilityManager;
        PM2 pm2;
        InterfaceC55746Rnq[] interfaceC55746RnqArr;
        int i9;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C52419Pn0 c52419Pn0 = this.A01;
            if (c52419Pn0 != null) {
                String str2 = this.A03;
                if (TextUtils.isEmpty(str2)) {
                    xmlPullParserNewPullParser = this.A04.newPullParser();
                    xmlPullParserNewPullParser.setInput(inputStream, null);
                    if (xmlPullParserNewPullParser.next() == 2) {
                    }
                    throw new C152217Ae("inputStream does not contain a valid media presentation description", null, 4, true);
                }
                synchronized (c52419Pn0) {
                    if (!TextUtils.isEmpty(str2)) {
                        c6nl = (C6NL) c52419Pn0.A00.get(str2);
                        if (c6nl == null) {
                        }
                    }
                }
                xmlPullParserNewPullParser = this.A04.newPullParser();
                xmlPullParserNewPullParser.setInput(inputStream, null);
                if (xmlPullParserNewPullParser.next() == 2 || !"MPD".equals(xmlPullParserNewPullParser.getName())) {
                    throw new C152217Ae("inputStream does not contain a valid media presentation description", null, 4, true);
                }
                String[] strArrSplit = new String[0];
                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, AbstractC76793hO.A00(86));
                if (attributeValue != null) {
                    strArrSplit = attributeValue.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                }
                int length = strArrSplit.length;
                boolean z3 = false;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (strArrSplit[i10].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                        z3 = true;
                        break;
                    }
                    i10++;
                }
                String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "availabilityStartTime");
                long jA0E = attributeValue2 != null ? Util.A0E(attributeValue2) : -9223372036854775807L;
                long jA054 = A05("mediaPresentationDuration", xmlPullParserNewPullParser, -9223372036854775807L);
                long jA055 = A05("minBufferTime", xmlPullParserNewPullParser, -9223372036854775807L);
                String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "type");
                if (attributeValue3 == null || !"dynamic".equals(attributeValue3)) {
                    z = false;
                    jA05 = -9223372036854775807L;
                    jA052 = -9223372036854775807L;
                    jA053 = -9223372036854775807L;
                } else {
                    z = true;
                    jA05 = A05("minimumUpdatePeriod", xmlPullParserNewPullParser, -9223372036854775807L);
                    jA052 = A05("timeShiftBufferDepth", xmlPullParserNewPullParser, -9223372036854775807L);
                    jA053 = A05("suggestedPresentationDelay", xmlPullParserNewPullParser, -9223372036854775807L);
                }
                String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(null, "publishTime");
                long jA0E2 = attributeValue4 != null ? Util.A0E(attributeValue4) : -9223372036854775807L;
                long jA07 = z ? 0L : -9223372036854775807L;
                String string = uri.toString();
                String string2 = uri.toString();
                int i11 = z3 ? 1 : Integer.MIN_VALUE;
                C52825Pu4 c52825Pu4 = new C52825Pu4();
                c52825Pu4.A03 = string;
                c52825Pu4.A02 = string2;
                c52825Pu4.A00 = i11;
                c52825Pu4.A01 = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ArrayList arrayListA03 = AbstractC29301Ir.A03(c52825Pu4);
                String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(null, "availabilityEndTime");
                long jA0E3 = attributeValue5 != null ? Util.A0E(attributeValue5) : -9223372036854775807L;
                long jA06 = A06("firstAvTimeMs", xmlPullParserNewPullParser, -1L);
                long jA062 = A06("currentServerTimeMs", xmlPullParserNewPullParser, -1L);
                long jA063 = A06("lastVideoFrameTs", xmlPullParserNewPullParser, -1L);
                long jA064 = A06("publishFrameTime", xmlPullParserNewPullParser, 0L);
                boolean zA0L = A0L("FBWasLive", xmlPullParserNewPullParser);
                boolean zA0L2 = A0L("FBIsLiveTemplated", xmlPullParserNewPullParser);
                boolean zA0L3 = A0L("FBMS", xmlPullParserNewPullParser);
                String str3 = ConstantsKt.CAMERA_ID_FRONT;
                String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(null, "usingASRCaptions");
                if (attributeValue6 != null) {
                    str3 = attributeValue6;
                }
                boolean zEquals = str3.equals(ConstantsKt.CAMERA_ID_BACK);
                String attributeValue7 = xmlPullParserNewPullParser.getAttributeValue(null, "loapStreamId");
                String str4 = attributeValue7 != null ? attributeValue7 : null;
                int iA02 = A02("loapStreamType", xmlPullParserNewPullParser, 0);
                String attributeValue8 = xmlPullParserNewPullParser.getAttributeValue(null, "validationErrors");
                String str5 = attributeValue8 != null ? attributeValue8 : "";
                if (this.A06) {
                    str = null;
                    String attributeValue9 = xmlPullParserNewPullParser.getAttributeValue(null, "FBManifestIdentifier");
                    if (attributeValue9 != null) {
                        str = attributeValue9;
                    }
                } else {
                    str = null;
                }
                String attributeValue10 = xmlPullParserNewPullParser.getAttributeValue(null, "FBTagsetUsed");
                String str6 = attributeValue10 != null ? attributeValue10 : null;
                long jA065 = A06("FBPacingRate", xmlPullParserNewPullParser, -1L);
                String attributeValue11 = xmlPullParserNewPullParser.getAttributeValue(null, "FBDeliveryExperimentName");
                String str7 = attributeValue11 != null ? attributeValue11 : null;
                String attributeValue12 = xmlPullParserNewPullParser.getAttributeValue(null, "FBDeliveryExperimentGroup");
                String strA0b = attributeValue12 == null ? null : AbstractC10760Rg.A0b(str7, attributeValue12, ':');
                String attributeValue13 = xmlPullParserNewPullParser.getAttributeValue(null, "FBManifestTimestamp");
                String str8 = attributeValue13 != null ? attributeValue13 : null;
                String str9 = c52825Pu4.A03;
                if (str9 != null) {
                    Matcher matcher2 = A0A.matcher(str9);
                    if (matcher2.find()) {
                        matcher2.group(1);
                    }
                }
                ArrayList<QOF> arrayListA0t3 = AnonymousClass001.A0t();
                ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                long j = z ? -9223372036854775807L : 0L;
                C52759Psu c52759Psu = null;
                Uri uri2 = null;
                C52657Pr5 c52657Pr5 = null;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                do {
                    xmlPullParserNewPullParser.next();
                    if (AbstractC53791QbN.A02("BaseURL", xmlPullParserNewPullParser)) {
                        if (!z5) {
                            jA07 = A07(xmlPullParserNewPullParser, jA07);
                            z5 = true;
                        }
                        arrayListA0t4.addAll(A0G(arrayListA03, xmlPullParserNewPullParser, z3));
                    } else if (AbstractC53791QbN.A02("ProgramInformation", xmlPullParserNewPullParser)) {
                        xmlPullParserNewPullParser.getAttributeValue(null, "moreInformationURL");
                        xmlPullParserNewPullParser.getAttributeValue(null, "lang");
                        do {
                            xmlPullParserNewPullParser.next();
                            if (AbstractC53791QbN.A02("Title", xmlPullParserNewPullParser) || AbstractC53791QbN.A02("Source", xmlPullParserNewPullParser) || AbstractC53791QbN.A02("Copyright", xmlPullParserNewPullParser)) {
                                xmlPullParserNewPullParser.nextText();
                            } else {
                                A0J(xmlPullParserNewPullParser);
                            }
                        } while (!AbstractC53791QbN.A01("ProgramInformation", xmlPullParserNewPullParser));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (AbstractC53791QbN.A02("UTCTiming", xmlPullParserNewPullParser)) {
                        String attributeValue14 = xmlPullParserNewPullParser.getAttributeValue(null, "schemeIdUri");
                        String attributeValue15 = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                        c52759Psu = new C52759Psu();
                        c52759Psu.A00 = attributeValue14;
                        c52759Psu.A01 = attributeValue15;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (AbstractC53791QbN.A02("Location", xmlPullParserNewPullParser)) {
                        uri2 = Uri.parse(xmlPullParserNewPullParser.nextText());
                    } else if (AbstractC53791QbN.A02("ServiceDescription", xmlPullParserNewPullParser)) {
                        long jA066 = -9223372036854775807L;
                        long jA067 = -9223372036854775807L;
                        long jA068 = -9223372036854775807L;
                        float f = -3.4028235E38f;
                        float f2 = -3.4028235E38f;
                        do {
                            xmlPullParserNewPullParser.next();
                            if (AbstractC53791QbN.A02("Latency", xmlPullParserNewPullParser)) {
                                jA066 = A06("target", xmlPullParserNewPullParser, -9223372036854775807L);
                                jA067 = A06("min", xmlPullParserNewPullParser, -9223372036854775807L);
                                jA068 = A06("max", xmlPullParserNewPullParser, -9223372036854775807L);
                            } else if (AbstractC53791QbN.A02("PlaybackRate", xmlPullParserNewPullParser)) {
                                String attributeValue16 = xmlPullParserNewPullParser.getAttributeValue(null, "min");
                                f = attributeValue16 != null ? Float.parseFloat(attributeValue16) : -3.4028235E38f;
                                f2 = -3.4028235E38f;
                                String attributeValue17 = xmlPullParserNewPullParser.getAttributeValue(null, "max");
                                if (attributeValue17 != null) {
                                    f2 = Float.parseFloat(attributeValue17);
                                }
                            }
                        } while (!AbstractC53791QbN.A01("ServiceDescription", xmlPullParserNewPullParser));
                        c52657Pr5 = new C52657Pr5();
                        c52657Pr5.A04 = jA066;
                        c52657Pr5.A03 = jA067;
                        c52657Pr5.A02 = jA068;
                        c52657Pr5.A01 = f;
                        c52657Pr5.A00 = f2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else if (!AbstractC53791QbN.A02("Period", xmlPullParserNewPullParser) || z4) {
                        A0J(xmlPullParserNewPullParser);
                    } else {
                        ArrayList arrayList = arrayListA03;
                        if (!arrayListA0t4.isEmpty()) {
                            arrayList = arrayListA0t4;
                        }
                        String attributeValue18 = xmlPullParserNewPullParser.getAttributeValue(null, "id");
                        long jA056 = A05("start", xmlPullParserNewPullParser, j);
                        long j2 = jA0E != -9223372036854775807L ? jA0E + jA056 : -9223372036854775807L;
                        long jA057 = A05(TraceFieldType.Duration, xmlPullParserNewPullParser, -9223372036854775807L);
                        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                        long jA072 = jA07;
                        long jA073 = -9223372036854775807L;
                        AbstractC52556PpP abstractC52556PpPA0C = null;
                        C52821Pu0 c52821Pu0A09 = null;
                        boolean z7 = false;
                        do {
                            xmlPullParserNewPullParser.next();
                            if (AbstractC53791QbN.A02("BaseURL", xmlPullParserNewPullParser)) {
                                if (!z7) {
                                    jA072 = A07(xmlPullParserNewPullParser, jA072);
                                    z7 = true;
                                }
                                arrayListA0t7.addAll(A0G(arrayList, xmlPullParserNewPullParser, z3));
                            } else if (AbstractC53791QbN.A02("AdaptationSet", xmlPullParserNewPullParser)) {
                                ArrayList arrayList2 = arrayList;
                                if (!arrayListA0t7.isEmpty()) {
                                    arrayList2 = arrayListA0t7;
                                }
                                int iA022 = A02("id", xmlPullParserNewPullParser, -1);
                                int iA04 = A04(xmlPullParserNewPullParser);
                                String attributeValue19 = xmlPullParserNewPullParser.getAttributeValue(null, "FBUploadResolutionMos");
                                String str10 = attributeValue19 != null ? attributeValue19 : null;
                                String attributeValue20 = xmlPullParserNewPullParser.getAttributeValue(null, "FBUploadResolutionMosConfidenceLevel");
                                String str11 = attributeValue20 != null ? attributeValue20 : null;
                                String attributeValue21 = xmlPullParserNewPullParser.getAttributeValue(null, "FBUnifiedUploadResolutionMos");
                                String str12 = attributeValue21 != null ? attributeValue21 : null;
                                boolean zA0L4 = A0L("subsegmentAlignment", xmlPullParserNewPullParser);
                                boolean zA0L5 = A0L("bitstreamSwitching", xmlPullParserNewPullParser);
                                String attributeValue22 = xmlPullParserNewPullParser.getAttributeValue(null, "mimeType");
                                String attributeValue23 = xmlPullParserNewPullParser.getAttributeValue(null, "codecs");
                                int iA023 = A02(Property.ICON_TEXT_FIT_WIDTH, xmlPullParserNewPullParser, -1);
                                int iA024 = A02(Property.ICON_TEXT_FIT_HEIGHT, xmlPullParserNewPullParser, -1);
                                float fA00 = A00(xmlPullParserNewPullParser, -1.0f);
                                int iA025 = A02("audioSamplingRate", xmlPullParserNewPullParser, -1);
                                String attributeValue24 = xmlPullParserNewPullParser.getAttributeValue(null, "lang");
                                String attributeValue25 = xmlPullParserNewPullParser.getAttributeValue(null, "label");
                                String attributeValue26 = xmlPullParserNewPullParser.getAttributeValue(null, AbstractC165597oP.A00(322));
                                String str13 = attributeValue26 != null ? attributeValue26 : null;
                                int iA026 = A02("FBCellQualityProfile", xmlPullParserNewPullParser, -1);
                                int iA027 = A02("FBQualityProfile", xmlPullParserNewPullParser, -1);
                                String attributeValue27 = xmlPullParserNewPullParser.getAttributeValue(null, "FBStallProfile");
                                float f3 = attributeValue27 != null ? Float.parseFloat(attributeValue27) : -1.0f;
                                String attributeValue28 = xmlPullParserNewPullParser.getAttributeValue(null, "FBCellStallProfile");
                                float f4 = attributeValue28 != null ? Float.parseFloat(attributeValue28) : -1.0f;
                                String attributeValue29 = xmlPullParserNewPullParser.getAttributeValue(null, "FBQualityRewardCurve");
                                String str14 = attributeValue29 != null ? attributeValue29 : "";
                                String attributeValue30 = xmlPullParserNewPullParser.getAttributeValue(null, "FBCellQualityRewardCurve");
                                String str15 = attributeValue30 != null ? attributeValue30 : "";
                                ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t11 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t12 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t13 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t14 = AnonymousClass001.A0t();
                                ArrayList arrayListA0t15 = AnonymousClass001.A0t();
                                AbstractC52556PpP abstractC52556PpPA0C2 = abstractC52556PpPA0C;
                                boolean z8 = true;
                                int iA03 = -1;
                                boolean z9 = false;
                                String str16 = null;
                                long jA074 = jA073;
                                long jA075 = jA072;
                                do {
                                    xmlPullParserNewPullParser.next();
                                    if (AbstractC53791QbN.A02("BaseURL", xmlPullParserNewPullParser)) {
                                        if (!z9) {
                                            jA075 = A07(xmlPullParserNewPullParser, jA075);
                                            z9 = true;
                                        }
                                        arrayListA0t15.addAll(A0G(arrayList2, xmlPullParserNewPullParser, z3));
                                    } else if (AbstractC53791QbN.A02("ContentProtection", xmlPullParserNewPullParser)) {
                                        Pair pairA08 = A08(xmlPullParserNewPullParser);
                                        Object obj2 = pairA08.first;
                                        if (obj2 != null) {
                                            str16 = (String) obj2;
                                        }
                                        Object obj3 = pairA08.second;
                                        if (obj3 != null) {
                                            arrayListA0t8.add(obj3);
                                        }
                                    } else if (AbstractC53791QbN.A02("ContentComponent", xmlPullParserNewPullParser)) {
                                        String attributeValue31 = xmlPullParserNewPullParser.getAttributeValue(null, "lang");
                                        if (attributeValue24 != null) {
                                            if (attributeValue31 != null) {
                                                AbstractC116205dI.A06(attributeValue24.equals(attributeValue31));
                                            }
                                            attributeValue31 = attributeValue24;
                                        }
                                        int iA042 = A04(xmlPullParserNewPullParser);
                                        int i12 = iA04;
                                        if (i12 == -1) {
                                            iA04 = iA042;
                                        } else if (iA042 != -1) {
                                            AbstractC116205dI.A06(AnonymousClass001.A1P(i12, iA042));
                                        }
                                        attributeValue24 = attributeValue31;
                                    } else if (AbstractC53791QbN.A02("Role", xmlPullParserNewPullParser)) {
                                        arrayListA0t11.add(A09("Role", xmlPullParserNewPullParser));
                                    } else if (AbstractC53791QbN.A02("AudioChannelConfiguration", xmlPullParserNewPullParser)) {
                                        iA03 = A03(xmlPullParserNewPullParser);
                                    } else if (AbstractC53791QbN.A02("Accessibility", xmlPullParserNewPullParser)) {
                                        arrayListA0t10.add(A09("Accessibility", xmlPullParserNewPullParser));
                                    } else if (AbstractC53791QbN.A02("EssentialProperty", xmlPullParserNewPullParser)) {
                                        arrayListA0t12.add(A09("EssentialProperty", xmlPullParserNewPullParser));
                                    } else if (AbstractC53791QbN.A02("SupplementalProperty", xmlPullParserNewPullParser)) {
                                        arrayListA0t13.add(A09("SupplementalProperty", xmlPullParserNewPullParser));
                                    } else if (AbstractC53791QbN.A02("Representation", xmlPullParserNewPullParser)) {
                                        ArrayList arrayList3 = arrayList2;
                                        if (!arrayListA0t15.isEmpty()) {
                                            arrayList3 = arrayListA0t15;
                                        }
                                        boolean zA1T = C18O.A1T(arrayListA0t8.size());
                                        String str17 = attributeValue22;
                                        String str18 = attributeValue23;
                                        int iA032 = iA03;
                                        AbstractC52556PpP abstractC52556PpPA0C3 = abstractC52556PpPA0C2;
                                        long jA076 = jA074;
                                        String strA02 = null;
                                        String attributeValue32 = xmlPullParserNewPullParser.getAttributeValue(null, "id");
                                        if (AbstractC116625dy.A02(EnumC116615dx.A19) && attributeValue32 != null) {
                                            attributeValue32 = attributeValue32.replaceAll("\\(.*\\)", "");
                                        }
                                        int iA028 = A02("bandwidth", xmlPullParserNewPullParser, -1);
                                        String attributeValue33 = xmlPullParserNewPullParser.getAttributeValue(null, "mimeType");
                                        if (attributeValue33 != null) {
                                            str17 = attributeValue33;
                                        }
                                        String attributeValue34 = xmlPullParserNewPullParser.getAttributeValue(null, "codecs");
                                        if (attributeValue34 != null) {
                                            str18 = attributeValue34;
                                        }
                                        int iA029 = A02(Property.ICON_TEXT_FIT_WIDTH, xmlPullParserNewPullParser, iA023);
                                        int iA0210 = A02(Property.ICON_TEXT_FIT_HEIGHT, xmlPullParserNewPullParser, iA024);
                                        float fA002 = A00(xmlPullParserNewPullParser, fA00);
                                        int iA0211 = A02("audioSamplingRate", xmlPullParserNewPullParser, iA025);
                                        ArrayList arrayListA0t16 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0t17 = AnonymousClass001.A0t();
                                        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t12);
                                        ArrayList arrayListA0v2 = AnonymousClass001.A0v(arrayListA0t13);
                                        ArrayList arrayListA0t18 = AnonymousClass001.A0t();
                                        String attributeValue35 = xmlPullParserNewPullParser.getAttributeValue(null, "FBQualityLabel");
                                        String str19 = attributeValue35 != null ? attributeValue35 : null;
                                        int iA0212 = A02("FBMaxBandwidth", xmlPullParserNewPullParser, -1);
                                        String attributeValue36 = xmlPullParserNewPullParser.getAttributeValue(null, "FBAbrPolicyTags");
                                        String str20 = attributeValue36 != null ? attributeValue36 : null;
                                        boolean zA1P = AnonymousClass001.A1P(A02("FBDynamicQualityDropped", xmlPullParserNewPullParser, -1), 1);
                                        if (str20 != null) {
                                            boolean z10 = true;
                                            if (!str20.contains("hvq_mobile_landscape")) {
                                                z10 = false;
                                                if (str20 != null) {
                                                    boolean z11 = true;
                                                    if (!str20.contains("hvq_mobile_portrait")) {
                                                        z11 = false;
                                                        if (str20 != null) {
                                                            boolean z12 = true;
                                                            if (!str20.contains("avoid_on_cellular")) {
                                                                z12 = false;
                                                                if (str20 != null) {
                                                                    boolean z13 = true;
                                                                    if (!str20.contains("avoid_on_cellular_intentional")) {
                                                                        z13 = false;
                                                                        if (str20 != null) {
                                                                            boolean z14 = true;
                                                                            if (!str20.contains(AbstractC93724aA.A00(988))) {
                                                                                z14 = false;
                                                                                if (str20 != null) {
                                                                                    boolean z15 = true;
                                                                                    if (!str20.contains(AbstractC93724aA.A00(989))) {
                                                                                        z15 = false;
                                                                                        if (str20 != null) {
                                                                                            boolean z16 = true;
                                                                                            if (!str20.contains(AbstractC93724aA.A00(986))) {
                                                                                                z16 = false;
                                                                                                if (str20 != null) {
                                                                                                    boolean z17 = str20.contains(AbstractC93724aA.A00(987));
                                                                                                    String attributeValue37 = xmlPullParserNewPullParser.getAttributeValue(null, "FBPlaybackResolutionMos");
                                                                                                    String str21 = attributeValue37 != null ? attributeValue37 : null;
                                                                                                    String attributeValue38 = xmlPullParserNewPullParser.getAttributeValue(null, "FBPlaybackResolutionMosConfidenceLevel");
                                                                                                    String str22 = attributeValue38 != null ? attributeValue38 : null;
                                                                                                    String attributeValue39 = xmlPullParserNewPullParser.getAttributeValue(null, "FBPlaybackResolutionCsvqm");
                                                                                                    String str23 = attributeValue39 != null ? attributeValue39 : null;
                                                                                                    String attributeValue40 = xmlPullParserNewPullParser.getAttributeValue(null, "FBEncodingTag");
                                                                                                    String str24 = attributeValue40 != null ? attributeValue40 : null;
                                                                                                    boolean zA1P2 = AnonymousClass001.A1P(A02("FBUltraLowLatencyEncoding", xmlPullParserNewPullParser, 0), 1);
                                                                                                    String attributeValue41 = xmlPullParserNewPullParser.getAttributeValue(null, "FBPaqMos");
                                                                                                    String str25 = attributeValue41 != null ? attributeValue41 : null;
                                                                                                    if (!z8) {
                                                                                                        boolean z18 = A02("FBDefaultQuality", xmlPullParserNewPullParser, 0) != 0;
                                                                                                        long jA077 = jA075;
                                                                                                        String str26 = null;
                                                                                                        String strNextText = null;
                                                                                                        String strNextText2 = null;
                                                                                                        boolean z19 = false;
                                                                                                        do {
                                                                                                            xmlPullParserNewPullParser.next();
                                                                                                            if (AbstractC53791QbN.A02("BaseURL", xmlPullParserNewPullParser)) {
                                                                                                                if (!z19) {
                                                                                                                    jA077 = A07(xmlPullParserNewPullParser, jA077);
                                                                                                                    z19 = true;
                                                                                                                }
                                                                                                                arrayListA0t18.addAll(A0G(arrayList3, xmlPullParserNewPullParser, z3));
                                                                                                            } else if (AbstractC53791QbN.A02("AudioChannelConfiguration", xmlPullParserNewPullParser)) {
                                                                                                                iA032 = A03(xmlPullParserNewPullParser);
                                                                                                                z2 = false;
                                                                                                            } else if (AbstractC53791QbN.A02("SegmentBase", xmlPullParserNewPullParser)) {
                                                                                                                abstractC52556PpPA0C3 = A0O((PME) abstractC52556PpPA0C3, xmlPullParserNewPullParser);
                                                                                                            } else if (AbstractC53791QbN.A02("SegmentList", xmlPullParserNewPullParser)) {
                                                                                                                jA076 = A07(xmlPullParserNewPullParser, jA076);
                                                                                                                z2 = false;
                                                                                                                abstractC52556PpPA0C3 = A0B((PMA) abstractC52556PpPA0C3, xmlPullParserNewPullParser, j2, jA077, jA076, jA052);
                                                                                                            } else {
                                                                                                                z2 = false;
                                                                                                                if (AbstractC53791QbN.A02("SegmentTemplate", xmlPullParserNewPullParser)) {
                                                                                                                    jA076 = A07(xmlPullParserNewPullParser, jA076);
                                                                                                                    abstractC52556PpPA0C3 = A0C((PMB) abstractC52556PpPA0C3, arrayListA0t13, xmlPullParserNewPullParser, j2, jA077, jA076, jA052, z);
                                                                                                                } else if (AbstractC53791QbN.A02("ContentProtection", xmlPullParserNewPullParser)) {
                                                                                                                    Pair pairA082 = A08(xmlPullParserNewPullParser);
                                                                                                                    Object obj4 = pairA082.first;
                                                                                                                    if (obj4 != null) {
                                                                                                                        str26 = (String) obj4;
                                                                                                                    }
                                                                                                                    Object obj5 = pairA082.second;
                                                                                                                    if (obj5 != null) {
                                                                                                                        arrayListA0t16.add(obj5);
                                                                                                                    }
                                                                                                                } else if (AbstractC53791QbN.A02("InbandEventStream", xmlPullParserNewPullParser)) {
                                                                                                                    arrayListA0t17.add(A09("InbandEventStream", xmlPullParserNewPullParser));
                                                                                                                } else if (AbstractC53791QbN.A02("EssentialProperty", xmlPullParserNewPullParser)) {
                                                                                                                    arrayListA0v.add(A09("EssentialProperty", xmlPullParserNewPullParser));
                                                                                                                } else if (AbstractC53791QbN.A02("SupplementalProperty", xmlPullParserNewPullParser)) {
                                                                                                                    arrayListA0v2.add(A09("SupplementalProperty", xmlPullParserNewPullParser));
                                                                                                                } else if (AbstractC53791QbN.A02("FBInitializationBinary", xmlPullParserNewPullParser)) {
                                                                                                                    strNextText = xmlPullParserNewPullParser.nextText();
                                                                                                                } else if (AbstractC53791QbN.A02("FBSegmentIndexBinary", xmlPullParserNewPullParser)) {
                                                                                                                    strNextText2 = xmlPullParserNewPullParser.nextText();
                                                                                                                } else {
                                                                                                                    A0J(xmlPullParserNewPullParser);
                                                                                                                }
                                                                                                            }
                                                                                                            z2 = false;
                                                                                                        } while (!AbstractC53791QbN.A01("Representation", xmlPullParserNewPullParser));
                                                                                                        if (arrayListA0t16.size() > 0 || zA1T) {
                                                                                                            z2 = true;
                                                                                                        }
                                                                                                        String strA022 = str17;
                                                                                                        if (AbstractC116985ea.A05(str17)) {
                                                                                                            strA022 = null;
                                                                                                            if (str18 != null) {
                                                                                                                for (String str27 : TextUtils.isEmpty(str18) ? new String[0] : str18.trim().split("(\\s*,\\s*)", -1)) {
                                                                                                                    strA02 = AbstractC116985ea.A02(str27);
                                                                                                                    if (strA02 != null && AbstractC116985ea.A05(strA02)) {
                                                                                                                        strA022 = strA02;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            if ("audio/eac3".equals(strA022)) {
                                                                                                                int i13 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i13 < arrayListA0v2.size()) {
                                                                                                                        C52821Pu0 c52821Pu0 = (C52821Pu0) arrayListA0v2.get(i13);
                                                                                                                        if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(c52821Pu0.A01) && "ec+3".equals(c52821Pu0.A02)) {
                                                                                                                            strA022 = "audio/eac3-joc";
                                                                                                                        } else {
                                                                                                                            i13++;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        strA022 = "audio/eac3";
                                                                                                                    }
                                                                                                                }
                                                                                                                if ("audio/eac3-joc".equals(strA022)) {
                                                                                                                    str18 = "ec+3";
                                                                                                                }
                                                                                                            }
                                                                                                            if (!TextUtils.isEmpty(null)) {
                                                                                                                strA022 = null;
                                                                                                            }
                                                                                                            int i14 = 0;
                                                                                                            for (i = 0; i < arrayListA0t11.size(); i++) {
                                                                                                                C52821Pu0 c52821Pu02 = (C52821Pu0) arrayListA0t11.get(i);
                                                                                                                if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", c52821Pu02.A01)) {
                                                                                                                    String str28 = c52821Pu02.A02;
                                                                                                                    int i15 = 0;
                                                                                                                    if (str28 != null && (str28.equals("forced_subtitle") || str28.equals("forced-subtitle"))) {
                                                                                                                        i15 = 2;
                                                                                                                    }
                                                                                                                    i14 |= i15;
                                                                                                                }
                                                                                                            }
                                                                                                            int iA012 = 0;
                                                                                                            for (i2 = 0; i2 < arrayListA0t11.size(); i2++) {
                                                                                                                C52821Pu0 c52821Pu03 = (C52821Pu0) arrayListA0t11.get(i2);
                                                                                                                if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", c52821Pu03.A01)) {
                                                                                                                    iA012 |= A01(c52821Pu03.A02);
                                                                                                                }
                                                                                                            }
                                                                                                            int i16 = 0;
                                                                                                            for (i3 = 0; i3 < arrayListA0t10.size(); i3++) {
                                                                                                                C52821Pu0 c52821Pu04 = (C52821Pu0) arrayListA0t10.get(i3);
                                                                                                                if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", c52821Pu04.A01)) {
                                                                                                                    iA01 = A01(c52821Pu04.A02);
                                                                                                                } else if (Ascii.equalsIgnoreCase("urn:tva:metadata:cs:AudioPurposeCS:2007", c52821Pu04.A01)) {
                                                                                                                    String str29 = c52821Pu04.A02;
                                                                                                                    if (str29 != null) {
                                                                                                                        iA01 = 4;
                                                                                                                        switch (str29.hashCode()) {
                                                                                                                            case 49:
                                                                                                                                if (str29.equals(ConstantsKt.CAMERA_ID_BACK)) {
                                                                                                                                    iA01 = 512;
                                                                                                                                    break;
                                                                                                                                } else {
                                                                                                                                    iA01 = 0;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                                                                                                                                if (str29.equals("2")) {
                                                                                                                                    iA01 = EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 51:
                                                                                                                                if (!str29.equals("3")) {
                                                                                                                                    iA01 = 0;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 52:
                                                                                                                                if (str29.equals("4")) {
                                                                                                                                    iA01 = 8;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 53:
                                                                                                                            default:
                                                                                                                                iA01 = 0;
                                                                                                                                break;
                                                                                                                            case 54:
                                                                                                                                iA01 = 1;
                                                                                                                                if (!str29.equals("6")) {
                                                                                                                                }
                                                                                                                                break;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                i16 |= iA01;
                                                                                                            }
                                                                                                            int i17 = iA012 | i16;
                                                                                                            int i18 = 0;
                                                                                                            for (i4 = 0; i4 < arrayListA0v.size(); i4++) {
                                                                                                                if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", ((C52821Pu0) arrayListA0v.get(i4)).A01)) {
                                                                                                                    i18 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                                                                                }
                                                                                                            }
                                                                                                            int i19 = i17 | i18;
                                                                                                            int i20 = 0;
                                                                                                            for (i5 = 0; i5 < arrayListA0v2.size(); i5++) {
                                                                                                                if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", ((C52821Pu0) arrayListA0v2.get(i5)).A01)) {
                                                                                                                    i20 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                                                                                }
                                                                                                            }
                                                                                                            int i21 = i19 | i20;
                                                                                                            int i22 = 0;
                                                                                                            i6 = 0;
                                                                                                            while (true) {
                                                                                                                if (i6 >= arrayListA0v.size()) {
                                                                                                                    C52821Pu0 c52821Pu05 = (C52821Pu0) arrayListA0v.get(i6);
                                                                                                                    if ((Ascii.equalsIgnoreCase("http://dashif.org/thumbnail_tile", c52821Pu05.A01) || Ascii.equalsIgnoreCase("http://dashif.org/guidelines/thumbnail_tile", c52821Pu05.A01)) && c52821Pu05.A02 != null) {
                                                                                                                        String[] strArrSplit2 = c52821Pu05.A02.split("x", -1);
                                                                                                                        if (strArrSplit2.length == 2) {
                                                                                                                            try {
                                                                                                                                pairCreate = Pair.create(Integer.valueOf(AbstractC93734aB.A01(0, strArrSplit2)), Integer.valueOf(AbstractC93734aB.A01(1, strArrSplit2)));
                                                                                                                            } catch (NumberFormatException unused) {
                                                                                                                                continue;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            continue;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    i6++;
                                                                                                                } else {
                                                                                                                    pairCreate = null;
                                                                                                                }
                                                                                                            }
                                                                                                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                                                                                            c133136NoA0M.A0W = attributeValue32;
                                                                                                            c133136NoA0M.A01(str17);
                                                                                                            c133136NoA0M.A02(strA022);
                                                                                                            c133136NoA0M.A0U = str18;
                                                                                                            c133136NoA0M.A03 = iA028;
                                                                                                            c133136NoA0M.A0G = iA028;
                                                                                                            c133136NoA0M.A0K = i14;
                                                                                                            c133136NoA0M.A0H = i21;
                                                                                                            c133136NoA0M.A0Y = attributeValue24;
                                                                                                            c133136NoA0M.A0M = pairCreate == null ? AbstractC50864Ofz.A07(pairCreate) : -1;
                                                                                                            c133136NoA0M.A0N = pairCreate == null ? AbstractC50864Ofz.A06(pairCreate) : -1;
                                                                                                            if (!AbstractC116985ea.A09(strA022)) {
                                                                                                                c133136NoA0M.A0O = iA029;
                                                                                                                c133136NoA0M.A0B = iA0210;
                                                                                                                c133136NoA0M.A00 = fA002;
                                                                                                                c6pc = new C6PC();
                                                                                                                c6pc.A06 = str19;
                                                                                                                c6pc.A0I = z10;
                                                                                                                c6pc.A0J = z11;
                                                                                                                c6pc.A0F = z12;
                                                                                                                c6pc.A0E = z13;
                                                                                                                c6pc.A0D = z14;
                                                                                                                c6pc.A0C = z15;
                                                                                                                c6pc.A0B = z16;
                                                                                                                c6pc.A0A = z17;
                                                                                                                c6pc.A0K = z2;
                                                                                                                c6pc.A04 = str21;
                                                                                                                c6pc.A05 = str22;
                                                                                                                c6pc.A03 = str23;
                                                                                                                c6pc.A07 = str12;
                                                                                                                c6pc.A01 = str24;
                                                                                                                c6pc.A0H = z18;
                                                                                                                c6pc.A00 = iA0212;
                                                                                                                c6pc.A0G = zA1P;
                                                                                                                c6pc.A0L = zA1P2;
                                                                                                                c6pc.A09 = attributeValue24;
                                                                                                                c6pc.A08 = str13;
                                                                                                            } else if (AbstractC116985ea.A05(strA022)) {
                                                                                                                c133136NoA0M.A04 = iA032;
                                                                                                                c133136NoA0M.A0J = iA0211;
                                                                                                                c6pc = new C6PC();
                                                                                                                c6pc.A0F = z12;
                                                                                                                c6pc.A0E = z13;
                                                                                                                c6pc.A01 = str24;
                                                                                                                c6pc.A0H = z18;
                                                                                                                c6pc.A00 = iA0212;
                                                                                                                c6pc.A0L = zA1P2;
                                                                                                                c6pc.A02 = str25;
                                                                                                                c6pc.A09 = attributeValue24;
                                                                                                            } else {
                                                                                                                if (AbstractC116985ea.A08(strA022)) {
                                                                                                                    if ("application/cea-608".equals(strA022)) {
                                                                                                                        while (i22 < arrayListA0t10.size()) {
                                                                                                                            C52821Pu0 c52821Pu06 = (C52821Pu0) arrayListA0t10.get(i22);
                                                                                                                            if ("urn:scte:dash:cc:cea-608:2015".equals(c52821Pu06.A01) && c52821Pu06.A02 != null) {
                                                                                                                                matcher = A08.matcher(c52821Pu06.A02);
                                                                                                                                if (matcher.matches()) {
                                                                                                                                    iA0H = AbstractC50864Ofz.A0H(matcher, 1);
                                                                                                                                } else {
                                                                                                                                    Log.w("MpdParser", AbstractC10760Rg.A0Z("Unable to parse CEA-608 channel number from: ", c52821Pu06.A02));
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i22++;
                                                                                                                        }
                                                                                                                        iA0H = -1;
                                                                                                                    } else if ("application/cea-708".equals(strA022)) {
                                                                                                                        while (i22 < arrayListA0t10.size()) {
                                                                                                                            C52821Pu0 c52821Pu07 = (C52821Pu0) arrayListA0t10.get(i22);
                                                                                                                            if ("urn:scte:dash:cc:cea-708:2015".equals(c52821Pu07.A01) && c52821Pu07.A02 != null) {
                                                                                                                                matcher = A09.matcher(c52821Pu07.A02);
                                                                                                                                if (matcher.matches()) {
                                                                                                                                    iA0H = AbstractC50864Ofz.A0H(matcher, 1);
                                                                                                                                } else {
                                                                                                                                    Log.w("MpdParser", AbstractC10760Rg.A0Z("Unable to parse CEA-708 service block number from: ", c52821Pu07.A02));
                                                                                                                                }
                                                                                                                            }
                                                                                                                            i22++;
                                                                                                                        }
                                                                                                                        iA0H = -1;
                                                                                                                    } else {
                                                                                                                        iA0H = -1;
                                                                                                                    }
                                                                                                                    c133136NoA0M.A02 = iA0H;
                                                                                                                } else if (AbstractC116985ea.A06(strA022)) {
                                                                                                                    c133136NoA0M.A0O = iA029;
                                                                                                                    c133136NoA0M.A0B = iA0210;
                                                                                                                    c6pc = new C6PC();
                                                                                                                    c6pc.A06 = str19;
                                                                                                                    c6pc.A0I = z10;
                                                                                                                    c6pc.A0J = z11;
                                                                                                                    c6pc.A0F = z12;
                                                                                                                    c6pc.A0E = z13;
                                                                                                                    c6pc.A0D = z14;
                                                                                                                    c6pc.A0C = z15;
                                                                                                                    c6pc.A0B = z16;
                                                                                                                    c6pc.A0A = z17;
                                                                                                                    c6pc.A0K = z2;
                                                                                                                    c6pc.A04 = str21;
                                                                                                                    c6pc.A05 = str22;
                                                                                                                    c6pc.A03 = str23;
                                                                                                                    c6pc.A07 = str12;
                                                                                                                    c6pc.A01 = str24;
                                                                                                                    c6pc.A0H = z18;
                                                                                                                    c6pc.A00 = iA0212;
                                                                                                                    c6pc.A0G = zA1P;
                                                                                                                    c6pc.A0L = zA1P2;
                                                                                                                }
                                                                                                                C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                                                                                if (abstractC52556PpPA0C3 == null) {
                                                                                                                    abstractC52556PpPA0C3 = new PME();
                                                                                                                }
                                                                                                                if (arrayListA0t18.isEmpty()) {
                                                                                                                    arrayListA0t18 = arrayList3;
                                                                                                                }
                                                                                                                C52717Ps9 c52717Ps9 = new C52717Ps9();
                                                                                                                c52717Ps9.A01 = c132756McA0O;
                                                                                                                c52717Ps9.A08 = arrayListA0t18;
                                                                                                                c52717Ps9.A02 = abstractC52556PpPA0C3;
                                                                                                                c52717Ps9.A03 = str26;
                                                                                                                c52717Ps9.A06 = arrayListA0t16;
                                                                                                                c52717Ps9.A07 = arrayListA0t17;
                                                                                                                c52717Ps9.A09 = arrayListA0v;
                                                                                                                c52717Ps9.A0A = arrayListA0v2;
                                                                                                                c52717Ps9.A00 = -1L;
                                                                                                                c52717Ps9.A05 = strNextText;
                                                                                                                c52717Ps9.A04 = strNextText2;
                                                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                int iA00 = AbstractC116985ea.A00(c132756McA0O.A0b);
                                                                                                                i7 = iA04;
                                                                                                                if (i7 != -1) {
                                                                                                                    if (iA00 != -1) {
                                                                                                                        AbstractC116205dI.A06(AnonymousClass001.A1P(i7, iA00));
                                                                                                                    }
                                                                                                                    iA00 = iA04;
                                                                                                                }
                                                                                                                arrayListA0t14.add(c52717Ps9);
                                                                                                                iA04 = iA00;
                                                                                                                z8 = false;
                                                                                                            }
                                                                                                            c133136NoA0M.A0T = new C6PB(c6pc);
                                                                                                            C132756Mc c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0M);
                                                                                                            if (abstractC52556PpPA0C3 == null) {
                                                                                                            }
                                                                                                            if (arrayListA0t18.isEmpty()) {
                                                                                                            }
                                                                                                            C52717Ps9 c52717Ps92 = new C52717Ps9();
                                                                                                            c52717Ps92.A01 = c132756McA0O2;
                                                                                                            c52717Ps92.A08 = arrayListA0t18;
                                                                                                            c52717Ps92.A02 = abstractC52556PpPA0C3;
                                                                                                            c52717Ps92.A03 = str26;
                                                                                                            c52717Ps92.A06 = arrayListA0t16;
                                                                                                            c52717Ps92.A07 = arrayListA0t17;
                                                                                                            c52717Ps92.A09 = arrayListA0v;
                                                                                                            c52717Ps92.A0A = arrayListA0v2;
                                                                                                            c52717Ps92.A00 = -1L;
                                                                                                            c52717Ps92.A05 = strNextText;
                                                                                                            c52717Ps92.A04 = strNextText2;
                                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                            int iA002 = AbstractC116985ea.A00(c132756McA0O2.A0b);
                                                                                                            i7 = iA04;
                                                                                                            if (i7 != -1) {
                                                                                                            }
                                                                                                            arrayListA0t14.add(c52717Ps92);
                                                                                                            iA04 = iA002;
                                                                                                            z8 = false;
                                                                                                        } else {
                                                                                                            if (AbstractC116985ea.A09(str17)) {
                                                                                                                if (str18 == null) {
                                                                                                                    strA022 = strA02;
                                                                                                                } else {
                                                                                                                    for (String str30 : TextUtils.isEmpty(str18) ? new String[0] : str18.trim().split("(\\s*,\\s*)", -1)) {
                                                                                                                        strA022 = AbstractC116985ea.A02(str30);
                                                                                                                        if (strA022 == null || !AbstractC116985ea.A09(strA022)) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    strA022 = strA02;
                                                                                                                }
                                                                                                            } else if (!AbstractC116985ea.A08(str17) && !AbstractC116985ea.A06(str17)) {
                                                                                                                if ("application/mp4".equals(strA022)) {
                                                                                                                    strA022 = AbstractC116985ea.A02(str18);
                                                                                                                    if ("text/vtt".equals(strA022)) {
                                                                                                                        strA022 = "application/x-mp4-vtt";
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    strA022 = null;
                                                                                                                }
                                                                                                            }
                                                                                                            if ("audio/eac3".equals(strA022)) {
                                                                                                            }
                                                                                                            if (!TextUtils.isEmpty(null)) {
                                                                                                            }
                                                                                                            int i142 = 0;
                                                                                                            while (i < arrayListA0t11.size()) {
                                                                                                            }
                                                                                                            int iA0122 = 0;
                                                                                                            while (i2 < arrayListA0t11.size()) {
                                                                                                            }
                                                                                                            int i162 = 0;
                                                                                                            while (i3 < arrayListA0t10.size()) {
                                                                                                            }
                                                                                                            int i172 = iA0122 | i162;
                                                                                                            int i182 = 0;
                                                                                                            while (i4 < arrayListA0v.size()) {
                                                                                                            }
                                                                                                            int i192 = i172 | i182;
                                                                                                            int i202 = 0;
                                                                                                            while (i5 < arrayListA0v2.size()) {
                                                                                                            }
                                                                                                            int i212 = i192 | i202;
                                                                                                            int i222 = 0;
                                                                                                            i6 = 0;
                                                                                                            while (true) {
                                                                                                                if (i6 >= arrayListA0v.size()) {
                                                                                                                }
                                                                                                                i6++;
                                                                                                            }
                                                                                                            C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                                                                                            c133136NoA0M2.A0W = attributeValue32;
                                                                                                            c133136NoA0M2.A01(str17);
                                                                                                            c133136NoA0M2.A02(strA022);
                                                                                                            c133136NoA0M2.A0U = str18;
                                                                                                            c133136NoA0M2.A03 = iA028;
                                                                                                            c133136NoA0M2.A0G = iA028;
                                                                                                            c133136NoA0M2.A0K = i142;
                                                                                                            c133136NoA0M2.A0H = i212;
                                                                                                            c133136NoA0M2.A0Y = attributeValue24;
                                                                                                            c133136NoA0M2.A0M = pairCreate == null ? AbstractC50864Ofz.A07(pairCreate) : -1;
                                                                                                            c133136NoA0M2.A0N = pairCreate == null ? AbstractC50864Ofz.A06(pairCreate) : -1;
                                                                                                            if (!AbstractC116985ea.A09(strA022)) {
                                                                                                            }
                                                                                                            c133136NoA0M2.A0T = new C6PB(c6pc);
                                                                                                            C132756Mc c132756McA0O22 = AbstractC50863Ofy.A0O(c133136NoA0M2);
                                                                                                            if (abstractC52556PpPA0C3 == null) {
                                                                                                            }
                                                                                                            if (arrayListA0t18.isEmpty()) {
                                                                                                            }
                                                                                                            C52717Ps9 c52717Ps922 = new C52717Ps9();
                                                                                                            c52717Ps922.A01 = c132756McA0O22;
                                                                                                            c52717Ps922.A08 = arrayListA0t18;
                                                                                                            c52717Ps922.A02 = abstractC52556PpPA0C3;
                                                                                                            c52717Ps922.A03 = str26;
                                                                                                            c52717Ps922.A06 = arrayListA0t16;
                                                                                                            c52717Ps922.A07 = arrayListA0t17;
                                                                                                            c52717Ps922.A09 = arrayListA0v;
                                                                                                            c52717Ps922.A0A = arrayListA0v2;
                                                                                                            c52717Ps922.A00 = -1L;
                                                                                                            c52717Ps922.A05 = strNextText;
                                                                                                            c52717Ps922.A04 = strNextText2;
                                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                            int iA0022 = AbstractC116985ea.A00(c132756McA0O22.A0b);
                                                                                                            i7 = iA04;
                                                                                                            if (i7 != -1) {
                                                                                                            }
                                                                                                            arrayListA0t14.add(c52717Ps922);
                                                                                                            iA04 = iA0022;
                                                                                                            z8 = false;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (AbstractC53791QbN.A02("SegmentBase", xmlPullParserNewPullParser)) {
                                        abstractC52556PpPA0C2 = A0O((PME) abstractC52556PpPA0C2, xmlPullParserNewPullParser);
                                    } else if (AbstractC53791QbN.A02("SegmentList", xmlPullParserNewPullParser)) {
                                        jA074 = A07(xmlPullParserNewPullParser, jA074);
                                        abstractC52556PpPA0C2 = A0B((PMA) abstractC52556PpPA0C2, xmlPullParserNewPullParser, j2, jA075, jA074, jA052);
                                    } else if (AbstractC53791QbN.A02("SegmentTemplate", xmlPullParserNewPullParser)) {
                                        jA074 = A07(xmlPullParserNewPullParser, jA074);
                                        abstractC52556PpPA0C2 = A0C((PMB) abstractC52556PpPA0C2, arrayListA0t13, xmlPullParserNewPullParser, j2, jA075, jA074, jA052, z);
                                    } else if (AbstractC53791QbN.A02("InbandEventStream", xmlPullParserNewPullParser)) {
                                        arrayListA0t9.add(A09("InbandEventStream", xmlPullParserNewPullParser));
                                    } else if (AbstractC53791QbN.A02("Label", xmlPullParserNewPullParser)) {
                                        attributeValue25 = "";
                                        do {
                                            xmlPullParserNewPullParser.next();
                                            if (xmlPullParserNewPullParser.getEventType() == 4) {
                                                attributeValue25 = xmlPullParserNewPullParser.getText();
                                            } else {
                                                A0J(xmlPullParserNewPullParser);
                                            }
                                        } while (!AbstractC53791QbN.A01("Label", xmlPullParserNewPullParser));
                                    } else if (xmlPullParserNewPullParser.getEventType() == 2) {
                                        A0J(xmlPullParserNewPullParser);
                                    }
                                } while (!AbstractC53791QbN.A01("AdaptationSet", xmlPullParserNewPullParser));
                                ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA0t14.size());
                                for (int i23 = 0; i23 < arrayListA0t14.size(); i23++) {
                                    C52717Ps9 c52717Ps93 = (C52717Ps9) arrayListA0t14.get(i23);
                                    boolean z20 = this instanceof PM5;
                                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c52717Ps93.A01);
                                    if (z20) {
                                        if (attributeValue25 != null) {
                                            c133136NoA0N.A0X = attributeValue25;
                                        }
                                        if (!arrayListA0t11.isEmpty()) {
                                            int iA013 = 0;
                                            for (int i24 = 0; i24 < arrayListA0t11.size(); i24++) {
                                                C52821Pu0 c52821Pu08 = (C52821Pu0) arrayListA0t11.get(i24);
                                                if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", c52821Pu08.A01)) {
                                                    iA013 |= A01(c52821Pu08.A02);
                                                }
                                            }
                                            c133136NoA0N.A0H = iA013;
                                        }
                                        if (!TextUtils.isEmpty(attributeValue24)) {
                                            c133136NoA0N.A0Y = attributeValue24;
                                        }
                                        String str31 = c52717Ps93.A03;
                                        if (str31 == null) {
                                            str31 = str16;
                                        }
                                        ArrayList arrayList4 = c52717Ps93.A06;
                                        arrayList4.addAll(arrayListA0t8);
                                        if (!arrayList4.isEmpty()) {
                                            A0H(arrayList4);
                                            A0I(arrayList4);
                                            c133136NoA0N.A00(new DrmInitData(str31, arrayList4));
                                        }
                                        ArrayList arrayList5 = c52717Ps93.A07;
                                        arrayList5.addAll(arrayListA0t9);
                                        C132756Mc c132756McA0O3 = AbstractC50863Ofy.A0O(c133136NoA0N);
                                        AbstractC52556PpP abstractC52556PpP = c52717Ps93.A02;
                                        if (abstractC52556PpP instanceof PMC) {
                                            abstractC54000QlNA02 = new PM7(c132756McA0O3, (PMC) abstractC52556PpP, c52717Ps93.A05, c52717Ps93.A04, c52717Ps93.A08, arrayList5, c52717Ps93.A09, c52717Ps93.A0A, c52717Ps93.A00);
                                        } else if (abstractC52556PpP instanceof PMD) {
                                            long j3 = c52717Ps93.A00;
                                            List list = c52717Ps93.A08;
                                            PMD pmd = (PMD) abstractC52556PpP;
                                            List list2 = c52717Ps93.A09;
                                            List list3 = c52717Ps93.A0A;
                                            String str32 = c52717Ps93.A05;
                                            PM6 pm6 = new PM6(c132756McA0O3, pmd, list, arrayList5, list2, list3, j3);
                                            ((PM9) pm6).A00 = pmd;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            pm6.A00 = AbstractC51090Ojr.A00(c132756McA0O3.A0Z, j3, c132756McA0O3.A0Y);
                                            pm6.A01 = str32;
                                            abstractC54000QlNA02 = pm6;
                                        } else {
                                            long j4 = c52717Ps93.A00;
                                            abstractC54000QlNA02 = AbstractC54000QlN.A02(c132756McA0O3, abstractC52556PpP, AbstractC51090Ojr.A00(c132756McA0O3.A0Z, j4, c132756McA0O3.A0Y), c52717Ps93.A08, arrayList5, c52717Ps93.A09, c52717Ps93.A0A, j4);
                                        }
                                    } else {
                                        if (attributeValue25 != null) {
                                            c133136NoA0N.A0X = attributeValue25;
                                        }
                                        String str33 = c52717Ps93.A03;
                                        if (str33 == null) {
                                            str33 = str16;
                                        }
                                        ArrayList arrayList6 = c52717Ps93.A06;
                                        arrayList6.addAll(arrayListA0t8);
                                        if (!arrayList6.isEmpty()) {
                                            A0H(arrayList6);
                                            A0I(arrayList6);
                                            c133136NoA0N.A00(new DrmInitData(str33, arrayList6));
                                        }
                                        ArrayList arrayList7 = c52717Ps93.A07;
                                        arrayList7.addAll(arrayListA0t9);
                                        abstractC54000QlNA02 = AbstractC54000QlN.A02(AbstractC50863Ofy.A0O(c133136NoA0N), c52717Ps93.A02, null, c52717Ps93.A08, arrayList7, c52717Ps93.A09, c52717Ps93.A0A, c52717Ps93.A00);
                                    }
                                    arrayListA0u.add(abstractC54000QlNA02);
                                }
                                arrayListA0t5.add(new QXX(str10, str11, str12, str14, str15, arrayListA0u, arrayListA0t10, arrayListA0t12, arrayListA0t13, f3, f4, iA022, iA04, iA027, iA026, zA0L5, zA0L4));
                            } else if (AbstractC53791QbN.A02("EventStream", xmlPullParserNewPullParser)) {
                                String attributeValue42 = xmlPullParserNewPullParser.getAttributeValue(null, "schemeIdUri");
                                String str34 = attributeValue42 != null ? attributeValue42 : "";
                                String attributeValue43 = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                                String str35 = attributeValue43 != null ? attributeValue43 : "";
                                long jA069 = A06("timescale", xmlPullParserNewPullParser, 1L);
                                long jA0610 = A06("presentationTimeOffset", xmlPullParserNewPullParser, 0L);
                                ArrayList arrayListA0t19 = AnonymousClass001.A0t();
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                                do {
                                    xmlPullParserNewPullParser.next();
                                    String strA00 = AbstractC56223RyW.A00(1);
                                    if (AbstractC53791QbN.A02(strA00, xmlPullParserNewPullParser)) {
                                        long jA0611 = A06("id", xmlPullParserNewPullParser, 0L);
                                        long jA0612 = A06(TraceFieldType.Duration, xmlPullParserNewPullParser, -9223372036854775807L);
                                        long jA0613 = A06("presentationTime", xmlPullParserNewPullParser, 0L);
                                        long jA0F = Util.A0F(RoundingMode.DOWN, jA0612, 1000L, jA069);
                                        long jA0D = Util.A0D(jA0613 - jA0610, jA069);
                                        String attributeValue44 = xmlPullParserNewPullParser.getAttributeValue(null, "messageData");
                                        String str36 = attributeValue44 != null ? attributeValue44 : null;
                                        byteArrayOutputStream.reset();
                                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, Charsets.UTF_8.name());
                                        while (true) {
                                            xmlPullParserNewPullParser.nextToken();
                                            if (!AbstractC53791QbN.A01(strA00, xmlPullParserNewPullParser)) {
                                                switch (xmlPullParserNewPullParser.getEventType()) {
                                                    case 0:
                                                        xmlSerializerNewSerializer.startDocument(null, false);
                                                        break;
                                                    case 1:
                                                        xmlSerializerNewSerializer.endDocument();
                                                        break;
                                                    case 2:
                                                        xmlSerializerNewSerializer.startTag(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName());
                                                        for (int i25 = 0; i25 < xmlPullParserNewPullParser.getAttributeCount(); i25++) {
                                                            xmlSerializerNewSerializer.attribute(xmlPullParserNewPullParser.getAttributeNamespace(i25), xmlPullParserNewPullParser.getAttributeName(i25), xmlPullParserNewPullParser.getAttributeValue(i25));
                                                        }
                                                        break;
                                                    case 3:
                                                        xmlSerializerNewSerializer.endTag(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName());
                                                        break;
                                                    case 4:
                                                        xmlSerializerNewSerializer.text(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 5:
                                                        xmlSerializerNewSerializer.cdsect(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 6:
                                                        xmlSerializerNewSerializer.entityRef(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 7:
                                                        xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 8:
                                                        xmlSerializerNewSerializer.processingInstruction(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 9:
                                                        xmlSerializerNewSerializer.comment(xmlPullParserNewPullParser.getText());
                                                        break;
                                                    case 10:
                                                        xmlSerializerNewSerializer.docdecl(xmlPullParserNewPullParser.getText());
                                                        break;
                                                }
                                            } else {
                                                xmlSerializerNewSerializer.flush();
                                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                Long lValueOf = Long.valueOf(jA0D);
                                                if (str36 != null) {
                                                    byteArray = AbstractC50863Ofy.A1W(str36);
                                                }
                                                C54209QyN c54209QyN = new C54209QyN();
                                                c54209QyN.A02 = str34;
                                                c54209QyN.A03 = str35;
                                                c54209QyN.A00 = jA0F;
                                                c54209QyN.A01 = jA0611;
                                                c54209QyN.A04 = byteArray;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA0t19.add(Pair.create(lValueOf, c54209QyN));
                                            }
                                        }
                                    } else {
                                        A0J(xmlPullParserNewPullParser);
                                    }
                                } while (!AbstractC53791QbN.A01("EventStream", xmlPullParserNewPullParser));
                                long[] jArr = new long[arrayListA0t19.size()];
                                C54209QyN[] c54209QyNArr = new C54209QyN[arrayListA0t19.size()];
                                for (int i26 = 0; i26 < arrayListA0t19.size(); i26++) {
                                    Pair pair = (Pair) arrayListA0t19.get(i26);
                                    jArr[i26] = AnonymousClass001.A07(pair.first);
                                    c54209QyNArr[i26] = pair.second;
                                }
                                C52611PqI c52611PqI = new C52611PqI();
                                c52611PqI.A00 = str34;
                                c52611PqI.A01 = str35;
                                c52611PqI.A02 = jArr;
                                c52611PqI.A03 = c54209QyNArr;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t6.add(c52611PqI);
                            } else if (AbstractC53791QbN.A02("SegmentBase", xmlPullParserNewPullParser)) {
                                abstractC52556PpPA0C = A0O(null, xmlPullParserNewPullParser);
                            } else if (AbstractC53791QbN.A02("SegmentList", xmlPullParserNewPullParser)) {
                                jA073 = A07(xmlPullParserNewPullParser, -9223372036854775807L);
                                abstractC52556PpPA0C = A0B(null, xmlPullParserNewPullParser, j2, jA072, jA073, jA052);
                            } else if (AbstractC53791QbN.A02("SegmentTemplate", xmlPullParserNewPullParser)) {
                                jA073 = A07(xmlPullParserNewPullParser, -9223372036854775807L);
                                abstractC52556PpPA0C = A0C(null, C17700kr.A00, xmlPullParserNewPullParser, j2, jA072, jA073, jA052, z);
                            } else if (AbstractC53791QbN.A02("AssetIdentifier", xmlPullParserNewPullParser)) {
                                c52821Pu0A09 = A09("AssetIdentifier", xmlPullParserNewPullParser);
                            } else {
                                A0J(xmlPullParserNewPullParser);
                            }
                        } while (!AbstractC53791QbN.A01("Period", xmlPullParserNewPullParser));
                        boolean zA0A = false;
                        for (int i27 = 0; i27 < arrayListA0t5.size(); i27++) {
                            QXX qxx = (QXX) arrayListA0t5.get(i27);
                            if (qxx.A0D != null) {
                                for (int i28 = 0; i28 < qxx.A0D.size(); i28++) {
                                    zA0A |= ((AbstractC54000QlN) qxx.A0D.get(i28)).A0A();
                                }
                            }
                        }
                        QOF qof = new QOF();
                        qof.A02 = attributeValue18;
                        qof.A00 = jA056;
                        qof.A03 = Collections.unmodifiableList(arrayListA0t5);
                        qof.A04 = Collections.unmodifiableList(arrayListA0t6);
                        qof.A01 = c52821Pu0A09;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        long j5 = qof.A00;
                        if (j5 != -9223372036854775807L) {
                            long j6 = jA057 == -9223372036854775807L ? -9223372036854775807L : j5 + jA057;
                            arrayListA0t3.add(qof);
                            j = j6;
                        } else {
                            if (!z) {
                                throw new C152217Ae(AbstractC10760Rg.A0V("Unable to determine start of period ", arrayListA0t3.size()), null, 4, true);
                            }
                            z4 = true;
                        }
                        z6 |= zA0A;
                    }
                } while (!AbstractC53791QbN.A01("MPD", xmlPullParserNewPullParser));
                if (jA054 != -9223372036854775807L || j == -9223372036854775807L) {
                    j = jA054;
                }
                if (arrayListA0t3.isEmpty()) {
                    throw new C152217Ae("No periods found.", null, 4, true);
                }
                boolean zA0M2 = A0M(arrayListA0t3);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Before filterPeriod() for ");
                String str37 = this.A03;
                sbA0k.append(str37);
                sbA0k.append("\n");
                String strA0F = A0F(sbA0k, arrayListA0t3);
                if (zA0M2) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (this instanceof PM5) {
                        HeroPlayerSetting heroPlayerSetting = ((PM5) this).A01;
                        if (heroPlayerSetting.disableVideoFilteringInManifestParser) {
                            arrayListA0t = arrayListA0t3;
                        } else {
                            arrayListA0t = AnonymousClass001.A0t();
                            for (QOF qofATx : arrayListA0t3) {
                                if (qofATx == null) {
                                    qofATx = null;
                                } else if (heroPlayerSetting.gen.filter_lanes_according_to_dav1d_decoder) {
                                    InterfaceC55746Rnq[] interfaceC55746RnqArr2 = new InterfaceC55746Rnq[2];
                                    if (AbstractC157567aF.A00()) {
                                        PM0 pm0 = new PM0();
                                        pm0.A01 = "av01";
                                        pm0.A00 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                                        int i29 = 0;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC55746RnqArr2[0] = pm0;
                                        interfaceC55746RnqArr2[1] = new PM1();
                                        do {
                                            InterfaceC55746Rnq interfaceC55746Rnq = interfaceC55746RnqArr2[i29];
                                            if (interfaceC55746Rnq != null) {
                                                qofATx = interfaceC55746Rnq.ATx(qofATx);
                                            }
                                            i29++;
                                        } while (i29 < 2);
                                    } else {
                                        PLz pLz = new PLz();
                                        pLz.A01 = "av01";
                                        pLz.A00 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                                        int i30 = 0;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC55746RnqArr2[0] = pLz;
                                        interfaceC55746RnqArr2[1] = new PM1();
                                        do {
                                            InterfaceC55746Rnq interfaceC55746Rnq2 = interfaceC55746RnqArr2[i30];
                                            if (interfaceC55746Rnq2 != null) {
                                                qofATx = interfaceC55746Rnq2.ATx(qofATx);
                                            }
                                            i30++;
                                        } while (i30 < 2);
                                    }
                                } else {
                                    Iterator it2 = qofATx.A03.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            break;
                                        }
                                        QXX qxxA0Z = AbstractC50863Ofy.A0Z(it2);
                                        if (qxxA0Z != null && qxxA0Z.A05 == 2) {
                                            Iterator it3 = qxxA0Z.A0D.iterator();
                                            while (it3.hasNext()) {
                                                AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it3);
                                                if (abstractC54000QlNA0b != null && C6PB.A00(abstractC54000QlNA0b.A03).A0B) {
                                                    Iterator it4 = qofATx.A03.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            QXX qxxA0Z2 = AbstractC50863Ofy.A0Z(it4);
                                                            if (qxxA0Z2 != null && qxxA0Z2.A05 == 2) {
                                                                Iterator it5 = qxxA0Z2.A0D.iterator();
                                                                while (it5.hasNext()) {
                                                                    AbstractC54000QlN abstractC54000QlNA0b2 = AbstractC50863Ofy.A0b(it5);
                                                                    if (abstractC54000QlNA0b2 == null || (i9 = abstractC54000QlNA0b2.A03.A0J) <= 0 || (i9 & 1) != 0) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            int i31 = heroPlayerSetting.forceRdx2AV1MCMFilteringMode;
                                                            if (i31 > 0) {
                                                                if (i31 == 1) {
                                                                    PM4 pm4 = new PM4();
                                                                    pm4.A00 = false;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    interfaceC55746RnqArr = new InterfaceC55746Rnq[2];
                                                                    pm2 = pm4;
                                                                } else if (i31 == 2) {
                                                                    interfaceC55746RnqArr = new InterfaceC55746Rnq[2];
                                                                    pm2 = new PM2();
                                                                }
                                                                interfaceC55746RnqArr[0] = pm2;
                                                                interfaceC55746RnqArr[1] = new PM1();
                                                                int i32 = 0;
                                                                do {
                                                                    InterfaceC55746Rnq interfaceC55746Rnq3 = interfaceC55746RnqArr[i32];
                                                                    if (interfaceC55746Rnq3 != null) {
                                                                        qofATx = interfaceC55746Rnq3.ATx(qofATx);
                                                                    }
                                                                    i32++;
                                                                } while (i32 < 2);
                                                            } else {
                                                                PM4 pm42 = new PM4();
                                                                pm42.A00 = false;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                InterfaceC55746Rnq[] interfaceC55746RnqArr3 = {pm42, new PM3()};
                                                                int i33 = 0;
                                                                do {
                                                                    InterfaceC55746Rnq interfaceC55746Rnq4 = interfaceC55746RnqArr3[i33];
                                                                    if (interfaceC55746Rnq4 != null) {
                                                                        qofATx = interfaceC55746Rnq4.ATx(qofATx);
                                                                    }
                                                                    i33++;
                                                                } while (i33 < 2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                arrayListA0t.add(qofATx);
                            }
                        }
                    } else {
                        arrayListA0t = arrayListA0t3;
                    }
                    AnonymousClass001.A1F("filterPeriod() for ", str37, "\n", sbA0k);
                    String strA0F2 = A0F(sbA0k, arrayListA0t);
                    zA0M = A0M(arrayListA0t);
                    c55504RjV = this;
                    c55504RjV.A00 = AbstractC50863Ofy.A0K(jCurrentTimeMillis2);
                    c55504RjV.A02 = AbstractC10760Rg.A0k(strA0F, "->", strA0F2);
                } else {
                    AnonymousClass001.A1F("Skip filterPeriod() for ", str37, "\n", sbA0k);
                    c55504RjV = this;
                    c55504RjV.A00 = 0L;
                    c55504RjV.A02 = AbstractC10760Rg.A0k(strA0F, "->", strA0F);
                    zA0M = false;
                    arrayListA0t = arrayListA0t3;
                }
                sbA0k.append("Finish filterPeriod() for ");
                String strA0n = C18P.A0n(str37, "\n", sbA0k);
                if (A0K(1, arrayListA0t)) {
                    C55504RjV c55504RjV2 = c55504RjV;
                    if (c55504RjV instanceof PM5) {
                        PM5 pm5 = (PM5) c55504RjV2;
                        HeroPlayerSetting heroPlayerSetting2 = pm5.A01;
                        int i34 = heroPlayerSetting2.audioTrackFilteringMode;
                        boolean z21 = heroPlayerSetting2.enableAudioDubbingSupport;
                        boolean z22 = heroPlayerSetting2.enableInPlayAudioDubbingSwitch;
                        Context context = pm5.A00;
                        if (i34 == 0) {
                            arrayListA0t2 = arrayListA0t;
                        } else {
                            arrayListA0t2 = AnonymousClass001.A0t();
                            for (QOF qof2 : arrayListA0t) {
                                String str38 = qof2.A02;
                                long j7 = qof2.A00;
                                List list4 = qof2.A03;
                                ArrayList arrayListA0t20 = AnonymousClass001.A0t();
                                for (int i35 = 0; i35 < list4.size(); i35++) {
                                    if (AbstractC50863Ofy.A0a(list4, i35).A05 == 1) {
                                        AnonymousClass001.A1J(arrayListA0t20, i35);
                                    }
                                }
                                if (!AbstractC50863Ofy.A1T(arrayListA0t20)) {
                                    throw new AssertionError();
                                }
                                if (i34 == 1 && context != null && (accessibilityManager = (AccessibilityManager) context.getSystemService(AnonymousClass000.A00(191))) != null && accessibilityManager.isTouchExplorationEnabled()) {
                                    Iterator it6 = arrayListA0t20.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            int iA08 = C18P.A08(it6);
                                            List list5 = AbstractC50863Ofy.A0a(list4, iA08).A0D;
                                            if (list5 != null && list5.size() > 0 && AbstractC54000QlN.A00(list5, 0).A0J == 512) {
                                                Object obj6 = list4.get(iA08);
                                                obj = obj6;
                                                if (obj6 == null) {
                                                }
                                            }
                                        }
                                    }
                                    if (!z21) {
                                    }
                                } else if (!z21) {
                                    it = arrayListA0t20.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            iA0D = C18P.A08(it);
                                            List list6 = AbstractC50863Ofy.A0a(list4, iA0D).A0D;
                                            if (list6 != null && list6.size() > 0 && (i8 = AbstractC54000QlN.A00(list6, 0).A0J) != 1 && i8 != 0) {
                                            }
                                        } else if (arrayListA0t20.size() > 0) {
                                            iA0D = AbstractC50864Ofz.A0D(arrayListA0t20, 0);
                                        } else {
                                            obj = null;
                                        }
                                    }
                                    obj = list4.get(iA0D);
                                    C0OO.A00(obj);
                                    ArrayList arrayListA0t21 = AnonymousClass001.A0t();
                                    boolean z23 = false;
                                    for (int i36 = 0; i36 < list4.size(); i36++) {
                                        if (!C18O.A1Z(arrayListA0t20, i36)) {
                                            arrayListA0t21.add(list4.get(i36));
                                        } else if (!z23) {
                                            arrayListA0t21.add(obj);
                                            z23 = true;
                                        }
                                    }
                                    list4 = arrayListA0t21;
                                } else if (!z22) {
                                    String strA002 = C116885eQ.A02.A00();
                                    if ("device".equals(strA002)) {
                                        strA002 = Resources.getSystem().getConfiguration().locale.getLanguage();
                                    }
                                    if (!TextUtils.isEmpty(strA002)) {
                                        Iterator it7 = arrayListA0t20.iterator();
                                        while (it7.hasNext()) {
                                            int iA082 = C18P.A08(it7);
                                            List list7 = AbstractC50863Ofy.A0a(list4, iA082).A0D;
                                            if (list7 != null && list7.size() > 0 && AbstractC54000QlN.A00(list7, 0).A0J == 16) {
                                                QXX qxxA0a = AbstractC50863Ofy.A0a(list4, iA082);
                                                List list8 = qxxA0a.A0D;
                                                String str39 = (list8 == null || list8.size() <= 0) ? null : AbstractC54000QlN.A00(list8, 0).A0a;
                                                Iterator it8 = AbstractC69283Fc.A00.iterator();
                                                while (true) {
                                                    if (it8.hasNext()) {
                                                        String strA0h = AnonymousClass001.A0h(it8);
                                                        if (strA002.startsWith(strA0h) && !TextUtils.isEmpty(str39) && str39.startsWith(strA0h)) {
                                                            obj = qxxA0a;
                                                        }
                                                    } else if (strA002.equals(str39)) {
                                                        obj = qxxA0a;
                                                    }
                                                }
                                                C0OO.A00(obj);
                                                ArrayList arrayListA0t212 = AnonymousClass001.A0t();
                                                boolean z232 = false;
                                                while (i36 < list4.size()) {
                                                }
                                                list4 = arrayListA0t212;
                                            }
                                        }
                                        it = arrayListA0t20.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                            }
                                        }
                                        obj = list4.get(iA0D);
                                        C0OO.A00(obj);
                                        ArrayList arrayListA0t2122 = AnonymousClass001.A0t();
                                        boolean z2322 = false;
                                        while (i36 < list4.size()) {
                                        }
                                        list4 = arrayListA0t2122;
                                    }
                                }
                                arrayListA0t2.add(new QOF(str38, list4, j7));
                            }
                        }
                        arrayListA0t = arrayListA0t2;
                    }
                }
                if (!zA0L) {
                    boolean z24 = zA0L2;
                    c6nl = new C6NL();
                    c6nl.A02 = jA0E;
                    c6nl.A04 = j;
                    c6nl.A08 = jA055;
                    c6nl.A0Q = z;
                    c6nl.A09 = jA05;
                    c6nl.A0D = jA052;
                    c6nl.A0C = jA053;
                    c6nl.A0B = jA0E2;
                    c6nl.A0G = c52759Psu;
                    c6nl.A0E = uri2;
                    c6nl.A0F = c52657Pr5;
                    c6nl.A0P = arrayListA0t;
                    c6nl.A01 = jA0E3;
                    c6nl.A06 = jA06;
                    c6nl.A03 = jA062;
                    c6nl.A07 = jA063;
                    c6nl.A0A = jA064;
                    c6nl.A0T = z24;
                    c6nl.A0R = zA0L2;
                    c6nl.A0V = z6;
                    c6nl.A0U = zA0L3;
                    c6nl.A0W = zEquals;
                    c6nl.A0N = str4;
                    c6nl.A00 = iA02;
                    c6nl.A0J = str;
                    c6nl.A0L = str6;
                    c6nl.A0I = strA0b;
                    c6nl.A0K = str8;
                    c6nl.A0M = str5;
                    c6nl.A0S = zA0M;
                    c6nl.A05 = jA065;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c6nl.A0O = strA0n;
                    if (c52419Pn0 != null && !TextUtils.isEmpty(str37)) {
                        synchronized (c52419Pn0) {
                            if (!TextUtils.isEmpty(str37)) {
                                c52419Pn0.A00.put(str37, c6nl);
                            }
                        }
                    }
                }
            }
            c6nl.A0H = String.format(Locale.US, "parse:%dms;filter:%dms;%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Long.valueOf(this.A00), this.A02);
            return c6nl;
        } catch (XmlPullParserException e) {
            throw new C152217Ae(null, e, 4, true);
        }
    }

    public PME A0O(PME pme, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jA0C;
        long jA06 = A06("timescale", xmlPullParser, pme != null ? ((AbstractC52556PpP) pme).A01 : 1L);
        long jA0C2 = 0;
        long jA062 = A06("presentationTimeOffset", xmlPullParser, pme != null ? ((AbstractC52556PpP) pme).A00 : 0L);
        if (pme != null) {
            jA0C = pme.A01;
            jA0C2 = pme.A00;
        } else {
            jA0C = 0;
        }
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            jA0C = C18N.A0C(strArrSplit, 0);
            jA0C2 = (C18N.A0C(strArrSplit, 1) - jA0C) + 1;
        }
        C53607QRo c53607QRoA0A = pme != null ? pme.A02 : null;
        do {
            xmlPullParser.next();
            if (AbstractC53791QbN.A02("Initialization", xmlPullParser)) {
                c53607QRoA0A = A0A("sourceURL", "range", xmlPullParser);
            } else {
                A0J(xmlPullParser);
            }
        } while (!AbstractC53791QbN.A01("SegmentBase", xmlPullParser));
        return new PME(c53607QRoA0A, jA06, jA062, jA0C, jA0C2);
    }
}
