package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.RIz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54701RIz implements InterfaceC55843Rqq {
    public static final C52569Ppc A01;
    public final XmlPullParserFactory A00;
    public static final Pattern A07 = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern A08 = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern A03 = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern A06 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern A04 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern A05 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern A02 = Pattern.compile("^(\\d+) (\\d+)$");

    static {
        C52569Ppc c52569Ppc = new C52569Ppc();
        c52569Ppc.A00 = 30.0f;
        c52569Ppc.A01 = 1;
        c52569Ppc.A02 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c52569Ppc;
    }

    public C54701RIz() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.A00 = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw C18N.A0r("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static long A00(C52569Ppc c52569Ppc, String str) throws Pbv, NumberFormatException {
        double d;
        double d2;
        double d3;
        Matcher matcher = A07.matcher(str);
        if (matcher.matches()) {
            double dA0O = (AbstractC50864Ofz.A0O(matcher, 1) * 3600) + (AbstractC50864Ofz.A0O(matcher, 2) * 60) + AbstractC50864Ofz.A0O(matcher, 3);
            String strGroup = matcher.group(4);
            d = dA0O + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r0) / c52569Ppc.A00 : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r0) / c52569Ppc.A01) / c52569Ppc.A00 : 0.0d);
        } else {
            Matcher matcher2 = A08.matcher(str);
            if (!matcher2.matches()) {
                throw new Pbv(AbstractC10760Rg.A0Z("Malformed time expression: ", str));
            }
            d = Double.parseDouble(AbstractC50863Ofy.A0w(matcher2, 1));
            String strA0w = AbstractC50863Ofy.A0w(matcher2, 2);
            switch (strA0w.hashCode()) {
                case 102:
                    if (strA0w.equals("f")) {
                        d2 = c52569Ppc.A00;
                        d /= d2;
                        break;
                    }
                    break;
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    if (strA0w.equals("h")) {
                        d3 = 3600.0d;
                        d *= d3;
                        break;
                    }
                    break;
                case 109:
                    if (strA0w.equals("m")) {
                        d3 = 60.0d;
                        d *= d3;
                        break;
                    }
                    break;
                case 116:
                    if (strA0w.equals("t")) {
                        d2 = c52569Ppc.A02;
                        d /= d2;
                        break;
                    }
                    break;
                case 3494:
                    if (strA0w.equals("ms")) {
                        d2 = 1000.0d;
                        d /= d2;
                        break;
                    }
                    break;
            }
        }
        return (long) (d * 1000000.0d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Layout.Alignment A01(String str) {
        String str2;
        String str3;
        String lowerCase = Ascii.toLowerCase(str);
        switch (lowerCase.hashCode()) {
            case -1364013995:
                if (lowerCase.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                str2 = "end";
                if (lowerCase.equals(str2)) {
                    return null;
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            case 3317767:
                str3 = "left";
                if (lowerCase.equals(str3)) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                str2 = "right";
                if (lowerCase.equals(str2)) {
                }
                break;
            case 109757538:
                str3 = "start";
                if (lowerCase.equals(str3)) {
                }
                break;
            default:
                return null;
        }
    }

    public static C53573QOr A02(C53573QOr c53573QOr, Object obj) {
        return obj == null ? new C53573QOr() : c53573QOr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x001c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x001c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C53573QOr A03(C53573QOr c53573QOr, XmlPullParser xmlPullParser) throws Pbv {
        boolean zEquals;
        char c;
        StringBuilder sbA0k;
        String str;
        int i;
        C678737o c678737oA02;
        int i2;
        int iHashCode;
        boolean zEquals2;
        Pbv pbv;
        Matcher matcher;
        int i3;
        int i4;
        String str2;
        String str3;
        int i5;
        int i6;
        int i7;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i8 = 0; i8 < attributeCount; i8++) {
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            String attributeName = xmlPullParser.getAttributeName(i8);
            switch (attributeName.hashCode()) {
                case -1550943582:
                    zEquals = attributeName.equals("fontStyle");
                    c = 0;
                    if (!zEquals) {
                        c = '\uffff';
                        break;
                    }
                    break;
                case -1289044182:
                    zEquals = attributeName.equals("extent");
                    c = 1;
                    if (!zEquals) {
                    }
                    break;
                case -1224696685:
                    zEquals = attributeName.equals("fontFamily");
                    c = 2;
                    if (!zEquals) {
                    }
                    break;
                case -1065511464:
                    zEquals = attributeName.equals("textAlign");
                    c = 3;
                    if (!zEquals) {
                    }
                    break;
                case -1008619738:
                    zEquals = attributeName.equals("origin");
                    c = 4;
                    if (!zEquals) {
                    }
                    break;
                case -879295043:
                    zEquals = attributeName.equals("textDecoration");
                    c = 5;
                    if (!zEquals) {
                    }
                    break;
                case -734428249:
                    zEquals = attributeName.equals("fontWeight");
                    c = 6;
                    if (!zEquals) {
                    }
                    break;
                case 3355:
                    zEquals = AbstractC44810L6p.A1V(attributeName);
                    c = 7;
                    if (!zEquals) {
                    }
                    break;
                case 3511770:
                    zEquals = attributeName.equals("ruby");
                    c = '\b';
                    if (!zEquals) {
                    }
                    break;
                case 94842723:
                    zEquals = attributeName.equals("color");
                    c = '\t';
                    if (!zEquals) {
                    }
                    break;
                case 109403361:
                    zEquals = attributeName.equals("shear");
                    c = '\n';
                    if (!zEquals) {
                    }
                    break;
                case 110138194:
                    zEquals = attributeName.equals("textCombine");
                    c = 11;
                    if (!zEquals) {
                    }
                    break;
                case 365601008:
                    zEquals = attributeName.equals("fontSize");
                    c = '\f';
                    if (!zEquals) {
                    }
                    break;
                case 921125321:
                    zEquals = attributeName.equals("textEmphasis");
                    c = '\r';
                    if (!zEquals) {
                    }
                    break;
                case 1115953443:
                    zEquals = attributeName.equals("rubyPosition");
                    c = 14;
                    if (!zEquals) {
                    }
                    break;
                case 1287124693:
                    zEquals = attributeName.equals("backgroundColor");
                    c = 15;
                    if (!zEquals) {
                    }
                    break;
                case 1754920356:
                    zEquals = attributeName.equals("multiRowAlign");
                    c = 16;
                    if (!zEquals) {
                    }
                    break;
            }
            switch (c) {
                case 0:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A06 = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    continue;
                case 1:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A0F = attributeValue;
                    continue;
                case 2:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A0G = attributeValue;
                    continue;
                case 3:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A0D = A01(attributeValue);
                    continue;
                case 4:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A0I = attributeValue;
                    continue;
                case 5:
                    String lowerCase = Ascii.toLowerCase(attributeValue);
                    switch (lowerCase.hashCode()) {
                        case -1461280213:
                            if (lowerCase.equals("nounderline")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i7 = 0;
                                c53573QOr.A0B = i7;
                                break;
                            } else {
                                continue;
                            }
                        case -1026963764:
                            if (lowerCase.equals("underline")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i7 = 1;
                                c53573QOr.A0B = i7;
                                break;
                            } else {
                                break;
                            }
                        case 913457136:
                            if (lowerCase.equals("nolinethrough")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i6 = 0;
                                c53573QOr.A07 = i6;
                                break;
                            } else {
                                break;
                            }
                        case 1679736913:
                            if (lowerCase.equals("linethrough")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i6 = 1;
                                c53573QOr.A07 = i6;
                                break;
                            } else {
                                break;
                            }
                    }
                    break;
                case 6:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A03 = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    continue;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        c53573QOr = A02(c53573QOr, c53573QOr);
                        c53573QOr.A0H = attributeValue;
                    } else {
                        continue;
                    }
                case '\b':
                    String lowerCase2 = Ascii.toLowerCase(attributeValue);
                    switch (lowerCase2.hashCode()) {
                        case -618561360:
                            str3 = "baseContainer";
                            if (lowerCase2.equals(str3)) {
                                break;
                            } else {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i5 = 2;
                                c53573QOr.A09 = i5;
                                break;
                            }
                        case -410956671:
                            if (lowerCase2.equals("container")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i5 = 1;
                                c53573QOr.A09 = i5;
                                break;
                            } else {
                                continue;
                            }
                        case -250518009:
                            if (lowerCase2.equals("delimiter")) {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i5 = 4;
                                c53573QOr.A09 = i5;
                                break;
                            } else {
                                break;
                            }
                        case -136074796:
                            str2 = "textContainer";
                            if (lowerCase2.equals(str2)) {
                                break;
                            } else {
                                c53573QOr = A02(c53573QOr, c53573QOr);
                                i5 = 3;
                                c53573QOr.A09 = i5;
                                break;
                            }
                        case 3016401:
                            str3 = "base";
                            if (lowerCase2.equals(str3)) {
                            }
                            break;
                        case 3556653:
                            str2 = "text";
                            if (lowerCase2.equals(str2)) {
                            }
                            break;
                    }
                    break;
                case '\t':
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    try {
                        c53573QOr.A04 = QVP.A00(attributeValue, false);
                        c53573QOr.A0K = true;
                        continue;
                    } catch (IllegalArgumentException unused) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Failed parsing color value: ";
                        break;
                    }
                case '\n':
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    Matcher matcher2 = A06.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            fMin = Math.min(100.0f, Math.max(-100.0f, AbstractC50866Og1.A03(matcher2, 1)));
                        } catch (NumberFormatException e) {
                            AbstractC116545dq.A06("TtmlParser", AbstractC10760Rg.A0Z("Failed to parse shear: ", attributeValue), e);
                        }
                    } else {
                        AbstractC50865Og0.A1V("Invalid value for shear: ", attributeValue, "TtmlParser");
                    }
                    c53573QOr.A01 = fMin;
                    continue;
                case 11:
                    String lowerCase3 = Ascii.toLowerCase(attributeValue);
                    if (lowerCase3.equals("all")) {
                        c53573QOr = A02(c53573QOr, c53573QOr);
                        i4 = 1;
                    } else if (lowerCase3.equals("none")) {
                        c53573QOr = A02(c53573QOr, c53573QOr);
                        i4 = 0;
                    } else {
                        continue;
                    }
                    c53573QOr.A0A = i4;
                case '\f':
                    C53573QOr c53573QOr2 = c53573QOr;
                    if (c53573QOr == null) {
                        try {
                            c53573QOr2 = new C53573QOr();
                        } catch (Pbv unused2) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "Failed parsing fontSize value: ";
                            break;
                        }
                    }
                    c53573QOr = c53573QOr2;
                    String[] strArrA1b = AbstractC50863Ofy.A1b(attributeValue, "\\s+");
                    int length = strArrA1b.length;
                    if (length == 1) {
                        matcher = A03.matcher(attributeValue);
                    } else if (length != 2) {
                        pbv = new Pbv(AbstractC10760Rg.A0i("Invalid number of entries for fontSize: ", ".", length));
                        throw pbv;
                        break;
                    } else {
                        matcher = A03.matcher(strArrA1b[1]);
                        AbstractC116545dq.A04("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                    }
                    if (matcher.matches()) {
                        String strA0w = AbstractC50863Ofy.A0w(matcher, 3);
                        switch (strA0w.hashCode()) {
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                if (strA0w.equals("%")) {
                                    c53573QOr2.A05 = 3;
                                    c53573QOr2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                pbv = new Pbv(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            case 3240:
                                if (strA0w.equals("em")) {
                                    c53573QOr2.A05 = 2;
                                    c53573QOr2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                pbv = new Pbv(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            case 3592:
                                if (strA0w.equals("px")) {
                                    c53573QOr2.A05 = 1;
                                    c53573QOr2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                pbv = new Pbv(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            default:
                                pbv = new Pbv(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                        }
                    } else {
                        pbv = new Pbv(AbstractC10760Rg.A0k("Invalid expression for fontSize: '", attributeValue, "'."));
                    }
                    throw pbv;
                case '\r':
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    ImmutableSet immutableSet = QJQ.A03;
                    QJQ qjq = null;
                    if (attributeValue != null) {
                        String lowerCase4 = Ascii.toLowerCase(attributeValue.trim());
                        if (!lowerCase4.isEmpty()) {
                            ImmutableSet immutableSetA09 = ImmutableSet.A09(TextUtils.split(lowerCase4, QJQ.A07));
                            String str4 = (String) AbstractC53412Zr.A09(C27C.A02(QJQ.A05, immutableSetA09), "outside");
                            int iHashCode2 = str4.hashCode();
                            int i9 = 2;
                            int i10 = -1;
                            if (iHashCode2 == -1392885889) {
                                i = 1;
                                c678737oA02 = C27C.A02(QJQ.A06, immutableSetA09);
                                if (c678737oA02.isEmpty()) {
                                    C678737o c678737oA022 = C27C.A02(QJQ.A03, immutableSetA09);
                                    C678737o c678737oA023 = C27C.A02(QJQ.A04, immutableSetA09);
                                    if (!c678737oA022.isEmpty() || !c678737oA023.isEmpty()) {
                                        String str5 = (String) AbstractC53412Zr.A09(c678737oA022, "filled");
                                        int iHashCode3 = str5.hashCode();
                                        if (iHashCode3 == -1274499742 || iHashCode3 != 3417674) {
                                            i2 = 1;
                                            String str6 = (String) AbstractC53412Zr.A09(c678737oA023, "circle");
                                            iHashCode = str6.hashCode();
                                            if (iHashCode == -1360216880) {
                                                i9 = 1;
                                                qjq = new QJQ();
                                                qjq.A01 = i9;
                                            } else if (iHashCode != -905816648) {
                                                if (iHashCode != 99657 || !str6.equals("dot")) {
                                                }
                                                qjq = new QJQ();
                                                qjq.A01 = i9;
                                            } else {
                                                i9 = 3;
                                                if (!str6.equals("sesame")) {
                                                }
                                                qjq = new QJQ();
                                                qjq.A01 = i9;
                                            }
                                        } else {
                                            boolean zEquals3 = str5.equals("open");
                                            i2 = 2;
                                            if (!zEquals3) {
                                            }
                                            String str62 = (String) AbstractC53412Zr.A09(c678737oA023, "circle");
                                            iHashCode = str62.hashCode();
                                            if (iHashCode == -1360216880) {
                                            }
                                        }
                                    }
                                    qjq.A00 = i2;
                                    qjq.A02 = i;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    String strA0h = AnonymousClass001.A0h(c678737oA02.iterator());
                                    int iHashCode4 = strA0h.hashCode();
                                    if (iHashCode4 != 3005871 && iHashCode4 == 3387192 && strA0h.equals("none")) {
                                        i10 = 0;
                                    }
                                }
                                i2 = 0;
                                qjq = new QJQ();
                                qjq.A01 = i10;
                                qjq.A00 = i2;
                                qjq.A02 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                if (iHashCode2 != -1106037339) {
                                    if (iHashCode2 == 92734940) {
                                        zEquals2 = str4.equals("after");
                                        i = 2;
                                    }
                                    i = 1;
                                    c678737oA02 = C27C.A02(QJQ.A06, immutableSetA09);
                                    if (c678737oA02.isEmpty()) {
                                    }
                                    i2 = 0;
                                    qjq = new QJQ();
                                    qjq.A01 = i10;
                                    qjq.A00 = i2;
                                    qjq.A02 = i;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    zEquals2 = str4.equals("outside");
                                    i = -2;
                                }
                                if (!zEquals2) {
                                }
                                c678737oA02 = C27C.A02(QJQ.A06, immutableSetA09);
                                if (c678737oA02.isEmpty()) {
                                }
                                i2 = 0;
                                qjq = new QJQ();
                                qjq.A01 = i10;
                                qjq.A00 = i2;
                                qjq.A02 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                    c53573QOr.A0E = qjq;
                    continue;
                    break;
                case 14:
                    String lowerCase5 = Ascii.toLowerCase(attributeValue);
                    if (lowerCase5.equals("before")) {
                        c53573QOr = A02(c53573QOr, c53573QOr);
                        i3 = 1;
                    } else if (lowerCase5.equals("after")) {
                        c53573QOr = A02(c53573QOr, c53573QOr);
                        i3 = 2;
                    } else {
                        continue;
                    }
                    c53573QOr.A08 = i3;
                case 15:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    try {
                        c53573QOr.A02 = QVP.A00(attributeValue, false);
                        c53573QOr.A0J = true;
                        continue;
                    } catch (IllegalArgumentException unused3) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Failed parsing background value: ";
                        break;
                    }
                case 16:
                    c53573QOr = A02(c53573QOr, c53573QOr);
                    c53573QOr.A0C = A01(attributeValue);
                    continue;
                default:
            }
            AbstractC116545dq.A04("TtmlParser", C18P.A0n(str, attributeValue, sbA0k));
        }
        return c53573QOr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:221:0x0463. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02da A[Catch: Pbv -> 0x02e9, IOException -> 0x05a4, XmlPullParserException -> 0x05ac, TryCatch #2 {Pbv -> 0x02e9, blocks: (B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:98:0x0228, B:99:0x022d, B:101:0x0235, B:103:0x023f, B:104:0x0242, B:107:0x0246, B:109:0x0250, B:111:0x0258, B:112:0x025d, B:114:0x0265, B:115:0x026a, B:117:0x0272, B:118:0x0277, B:120:0x027f, B:125:0x028f, B:131:0x02a5, B:134:0x02ab, B:139:0x02b4, B:145:0x02c2, B:147:0x02da, B:149:0x02de, B:150:0x02e4, B:143:0x02bc), top: B:283:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a A[Catch: IOException -> 0x05a4, XmlPullParserException -> 0x05ac, TryCatch #7 {IOException -> 0x05a4, XmlPullParserException -> 0x05ac, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0122, B:47:0x012a, B:49:0x0138, B:50:0x013e, B:51:0x014b, B:43:0x011d, B:53:0x0152, B:55:0x0158, B:57:0x0160, B:59:0x0168, B:61:0x0170, B:63:0x0178, B:65:0x0180, B:67:0x0188, B:69:0x0190, B:71:0x0198, B:73:0x01a0, B:75:0x01a8, B:77:0x01b0, B:79:0x01b8, B:81:0x01c0, B:86:0x01ce, B:271:0x0590, B:87:0x01dd, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:98:0x0228, B:99:0x022d, B:101:0x0235, B:103:0x023f, B:104:0x0242, B:107:0x0246, B:109:0x0250, B:111:0x0258, B:112:0x025d, B:114:0x0265, B:115:0x026a, B:117:0x0272, B:118:0x0277, B:120:0x027f, B:125:0x028f, B:131:0x02a5, B:134:0x02ab, B:139:0x02b4, B:145:0x02c2, B:147:0x02da, B:149:0x02de, B:150:0x02e4, B:143:0x02bc, B:154:0x02f5, B:156:0x0300, B:158:0x030f, B:160:0x0319, B:161:0x031c, B:163:0x0320, B:164:0x0330, B:242:0x04cf, B:244:0x04d3, B:245:0x04d8, B:165:0x0337, B:167:0x033f, B:169:0x0347, B:171:0x034f, B:173:0x0355, B:175:0x035f, B:178:0x0367, B:180:0x037b, B:187:0x03a8, B:189:0x03b0, B:191:0x03b6, B:193:0x03c0, B:209:0x0427, B:211:0x042f, B:213:0x043b, B:215:0x0443, B:218:0x044e, B:220:0x045b, B:221:0x0463, B:223:0x0467, B:229:0x0484, B:231:0x049e, B:224:0x0470, B:225:0x0478, B:216:0x0446, B:195:0x03c4, B:197:0x03d8, B:198:0x03e3, B:201:0x03eb, B:203:0x0403, B:207:0x0418, B:204:0x0408, B:206:0x0415, B:202:0x03fe, B:181:0x0386, B:184:0x038e, B:205:0x040f, B:185:0x03a1, B:232:0x04a4, B:234:0x04ac, B:236:0x04b7, B:238:0x04bf, B:239:0x04c8, B:152:0x02ea, B:267:0x0548, B:269:0x0587, B:270:0x058d, B:253:0x04e9, B:255:0x04f3, B:256:0x0524, B:258:0x052a, B:259:0x0534, B:261:0x0539, B:263:0x053f, B:266:0x0545, B:272:0x0599), top: B:291:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0150 A[PHI: r17 r21
      0x0150: PHI (r17v4 int) = (r17v1 int), (r17v5 int), (r17v1 int) binds: [B:46:0x0128, B:51:0x014b, B:49:0x0138] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r21v4 int) = (r21v1 int), (r21v5 int), (r21v1 int) binds: [B:46:0x0128, B:51:0x014b, B:49:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ce A[Catch: IOException -> 0x05a4, XmlPullParserException -> 0x05ac, TRY_ENTER, TryCatch #7 {IOException -> 0x05a4, XmlPullParserException -> 0x05ac, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0122, B:47:0x012a, B:49:0x0138, B:50:0x013e, B:51:0x014b, B:43:0x011d, B:53:0x0152, B:55:0x0158, B:57:0x0160, B:59:0x0168, B:61:0x0170, B:63:0x0178, B:65:0x0180, B:67:0x0188, B:69:0x0190, B:71:0x0198, B:73:0x01a0, B:75:0x01a8, B:77:0x01b0, B:79:0x01b8, B:81:0x01c0, B:86:0x01ce, B:271:0x0590, B:87:0x01dd, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:98:0x0228, B:99:0x022d, B:101:0x0235, B:103:0x023f, B:104:0x0242, B:107:0x0246, B:109:0x0250, B:111:0x0258, B:112:0x025d, B:114:0x0265, B:115:0x026a, B:117:0x0272, B:118:0x0277, B:120:0x027f, B:125:0x028f, B:131:0x02a5, B:134:0x02ab, B:139:0x02b4, B:145:0x02c2, B:147:0x02da, B:149:0x02de, B:150:0x02e4, B:143:0x02bc, B:154:0x02f5, B:156:0x0300, B:158:0x030f, B:160:0x0319, B:161:0x031c, B:163:0x0320, B:164:0x0330, B:242:0x04cf, B:244:0x04d3, B:245:0x04d8, B:165:0x0337, B:167:0x033f, B:169:0x0347, B:171:0x034f, B:173:0x0355, B:175:0x035f, B:178:0x0367, B:180:0x037b, B:187:0x03a8, B:189:0x03b0, B:191:0x03b6, B:193:0x03c0, B:209:0x0427, B:211:0x042f, B:213:0x043b, B:215:0x0443, B:218:0x044e, B:220:0x045b, B:221:0x0463, B:223:0x0467, B:229:0x0484, B:231:0x049e, B:224:0x0470, B:225:0x0478, B:216:0x0446, B:195:0x03c4, B:197:0x03d8, B:198:0x03e3, B:201:0x03eb, B:203:0x0403, B:207:0x0418, B:204:0x0408, B:206:0x0415, B:202:0x03fe, B:181:0x0386, B:184:0x038e, B:205:0x040f, B:185:0x03a1, B:232:0x04a4, B:234:0x04ac, B:236:0x04b7, B:238:0x04bf, B:239:0x04c8, B:152:0x02ea, B:267:0x0548, B:269:0x0587, B:270:0x058d, B:253:0x04e9, B:255:0x04f3, B:256:0x0524, B:258:0x052a, B:259:0x0534, B:261:0x0539, B:263:0x053f, B:266:0x0545, B:272:0x0599), top: B:291:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dd A[Catch: IOException -> 0x05a4, XmlPullParserException -> 0x05ac, TryCatch #7 {IOException -> 0x05a4, XmlPullParserException -> 0x05ac, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0122, B:47:0x012a, B:49:0x0138, B:50:0x013e, B:51:0x014b, B:43:0x011d, B:53:0x0152, B:55:0x0158, B:57:0x0160, B:59:0x0168, B:61:0x0170, B:63:0x0178, B:65:0x0180, B:67:0x0188, B:69:0x0190, B:71:0x0198, B:73:0x01a0, B:75:0x01a8, B:77:0x01b0, B:79:0x01b8, B:81:0x01c0, B:86:0x01ce, B:271:0x0590, B:87:0x01dd, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:98:0x0228, B:99:0x022d, B:101:0x0235, B:103:0x023f, B:104:0x0242, B:107:0x0246, B:109:0x0250, B:111:0x0258, B:112:0x025d, B:114:0x0265, B:115:0x026a, B:117:0x0272, B:118:0x0277, B:120:0x027f, B:125:0x028f, B:131:0x02a5, B:134:0x02ab, B:139:0x02b4, B:145:0x02c2, B:147:0x02da, B:149:0x02de, B:150:0x02e4, B:143:0x02bc, B:154:0x02f5, B:156:0x0300, B:158:0x030f, B:160:0x0319, B:161:0x031c, B:163:0x0320, B:164:0x0330, B:242:0x04cf, B:244:0x04d3, B:245:0x04d8, B:165:0x0337, B:167:0x033f, B:169:0x0347, B:171:0x034f, B:173:0x0355, B:175:0x035f, B:178:0x0367, B:180:0x037b, B:187:0x03a8, B:189:0x03b0, B:191:0x03b6, B:193:0x03c0, B:209:0x0427, B:211:0x042f, B:213:0x043b, B:215:0x0443, B:218:0x044e, B:220:0x045b, B:221:0x0463, B:223:0x0467, B:229:0x0484, B:231:0x049e, B:224:0x0470, B:225:0x0478, B:216:0x0446, B:195:0x03c4, B:197:0x03d8, B:198:0x03e3, B:201:0x03eb, B:203:0x0403, B:207:0x0418, B:204:0x0408, B:206:0x0415, B:202:0x03fe, B:181:0x0386, B:184:0x038e, B:205:0x040f, B:185:0x03a1, B:232:0x04a4, B:234:0x04ac, B:236:0x04b7, B:238:0x04bf, B:239:0x04c8, B:152:0x02ea, B:267:0x0548, B:269:0x0587, B:270:0x058d, B:253:0x04e9, B:255:0x04f3, B:256:0x0524, B:258:0x052a, B:259:0x0534, B:261:0x0539, B:263:0x053f, B:266:0x0545, B:272:0x0599), top: B:291:0x0006 }] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4, types: [float] */
    @Override // p000X.InterfaceC55843Rqq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CgV(InterfaceC56100Rvq interfaceC56100Rvq, QIQ qiq, byte[] bArr, int i, int i2) throws XmlPullParserException, Pbv, NumberFormatException, IOException {
        boolean z;
        long j;
        long j2;
        String strA00;
        float fA03;
        float fA032;
        StringBuilder sbA0n;
        String str;
        StringBuilder sbA0k;
        float fA033;
        float fA0E;
        int i3;
        int i4;
        boolean zEquals;
        String strA002;
        C53573QOr c53573QOr;
        String strA003;
        C53573QOr c53573QOr2;
        float fA01;
        String strA004;
        int iA0E = 0;
        int i5 = 0;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.A00.newPullParser();
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            C52705Prx c52705Prx = new C52705Prx();
            c52705Prx.A02 = -3.4028235E38f;
            c52705Prx.A01 = -3.4028235E38f;
            c52705Prx.A06 = Integer.MIN_VALUE;
            c52705Prx.A05 = Integer.MIN_VALUE;
            c52705Prx.A04 = -3.4028235E38f;
            c52705Prx.A00 = -3.4028235E38f;
            c52705Prx.A07 = Integer.MIN_VALUE;
            c52705Prx.A03 = -3.4028235E38f;
            c52705Prx.A08 = Integer.MIN_VALUE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w2.put("", c52705Prx);
            boolean z2 = false;
            C54691RIp c54691RIp = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
            C52569Ppc c52569Ppc = A01;
            int iA0E2 = 15;
            int i6 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C54065QnX c54065QnX = (C54065QnX) arrayDequeA11.peek();
                if (i6 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
                            int i7 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                AbstractC116205dI.A07(AnonymousClass001.A1P(AbstractC50863Ofy.A1b(attributeValue2, " ").length, 2), "frameRateMultiplier doesn't have 2 parts");
                                fA01 = AbstractC93734aB.A01(0, r11) / AbstractC93734aB.A01(1, r11);
                            } else {
                                fA01 = 1.0f;
                            }
                            int i8 = c52569Ppc.A01;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
                            if (attributeValue3 != null) {
                                i8 = Integer.parseInt(attributeValue3);
                            }
                            int i9 = c52569Ppc.A02;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
                            if (attributeValue4 != null) {
                                i9 = Integer.parseInt(attributeValue4);
                            }
                            float f = i7 * fA01;
                            c52569Ppc = new C52569Ppc();
                            c52569Ppc.A00 = f;
                            c52569Ppc.A01 = i8;
                            c52569Ppc.A02 = i9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
                            if (attributeValue5 != null) {
                                Matcher matcher = A02.matcher(attributeValue5);
                                if (matcher.matches()) {
                                    boolean z3 = true;
                                    try {
                                        int iA0E3 = AbstractC50866Og1.A0E(matcher, 1);
                                        iA0E2 = AbstractC50866Og1.A0E(matcher, 2);
                                        if (iA0E3 == 0 || iA0E2 == 0) {
                                            z3 = false;
                                        }
                                        AbstractC116205dI.A07(z3, AbstractC10760Rg.A0C(iA0E3, iA0E2, "Invalid cell resolution ", " "));
                                    } catch (NumberFormatException unused) {
                                        AbstractC50865Og0.A1V("Ignoring malformed cell resolution: ", attributeValue5, "TtmlParser");
                                    }
                                    strA004 = AbstractC53791QbN.A00("extent", xmlPullParserNewPullParser);
                                    if (strA004 != null) {
                                        Matcher matcher2 = A05.matcher(strA004);
                                        if (matcher2.matches()) {
                                            try {
                                                int iA0E4 = AbstractC50866Og1.A0E(matcher2, 1);
                                                iA0E = AbstractC50866Og1.A0E(matcher2, 2);
                                                i5 = iA0E4;
                                                z2 = true;
                                            } catch (NumberFormatException unused2) {
                                                AbstractC50865Og0.A1V("Ignoring malformed tts extent: ", strA004, "TtmlParser");
                                            }
                                        } else {
                                            AbstractC50865Og0.A1V("Ignoring non-pixel tts extent: ", strA004, "TtmlParser");
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                } else {
                                    AbstractC50865Og0.A1V("Ignoring malformed cell resolution: ", attributeValue5, "TtmlParser");
                                }
                                iA0E2 = 15;
                                strA004 = AbstractC53791QbN.A00("extent", xmlPullParserNewPullParser);
                                if (strA004 != null) {
                                }
                            } else {
                                iA0E2 = 15;
                                strA004 = AbstractC53791QbN.A00("extent", xmlPullParserNewPullParser);
                                if (strA004 != null) {
                                }
                            }
                        }
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals(MDo.__redex_internal_original_name) || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals(ServerW3CShippingAddressConstants.REGION) || name.equals("metadata") || name.equals("image") || name.equals("data")) {
                            z = true;
                            if (z) {
                                AbstractC116545dq.A02(AbstractC10760Rg.A0Z("Ignoring unsupported tag: ", xmlPullParserNewPullParser.getName()));
                            } else if ("head".equals(name)) {
                                do {
                                    xmlPullParserNewPullParser.next();
                                    if (AbstractC53791QbN.A02("style", xmlPullParserNewPullParser)) {
                                        String strA005 = AbstractC53791QbN.A00("style", xmlPullParserNewPullParser);
                                        C53573QOr c53573QOrA03 = A03(new C53573QOr(), xmlPullParserNewPullParser);
                                        if (strA005 != null) {
                                            String strTrim = strA005.trim();
                                            for (String str2 : strTrim.isEmpty() ? new String[0] : AbstractC50863Ofy.A1b(strTrim, "\\s+")) {
                                                c53573QOrA03.A00((C53573QOr) mapA0w.get(str2));
                                            }
                                        }
                                        String str3 = c53573QOrA03.A0H;
                                        if (str3 != null) {
                                            mapA0w.put(str3, c53573QOrA03);
                                        }
                                    } else if (AbstractC53791QbN.A02(ServerW3CShippingAddressConstants.REGION, xmlPullParserNewPullParser)) {
                                        String strA006 = AbstractC53791QbN.A00("id", xmlPullParserNewPullParser);
                                        if (strA006 != null) {
                                            String strA007 = AbstractC53791QbN.A00("origin", xmlPullParserNewPullParser);
                                            if (strA007 == null && (strA003 = AbstractC53791QbN.A00("style", xmlPullParserNewPullParser)) != null && (c53573QOr2 = (C53573QOr) mapA0w.get(strA003)) != null) {
                                                strA007 = c53573QOr2.A0I;
                                            }
                                            if (strA007 != null) {
                                                Matcher matcher3 = A04.matcher(strA007);
                                                Matcher matcher4 = A05.matcher(strA007);
                                                String str4 = "Ignoring region with malformed origin: ";
                                                if (matcher3.matches()) {
                                                    try {
                                                        fA03 = AbstractC50866Og1.A03(matcher3, 1) / 100.0f;
                                                        fA032 = AbstractC50866Og1.A03(matcher3, 2) / 100.0f;
                                                    } catch (NumberFormatException unused3) {
                                                        sbA0k = AnonymousClass001.A0k();
                                                        str = str4;
                                                    }
                                                } else if (matcher4.matches()) {
                                                    if (z2) {
                                                        int iA0E5 = AbstractC50866Og1.A0E(matcher4, 1);
                                                        int iA0E6 = AbstractC50866Og1.A0E(matcher4, 2);
                                                        fA03 = iA0E5 / i5;
                                                        fA032 = iA0E6 / iA0E;
                                                    }
                                                    sbA0n = AnonymousClass001.A0n("Ignoring region with missing tts:extent: ");
                                                    AbstractC116545dq.A04("TtmlParser", AnonymousClass001.A0e(strA007, sbA0n));
                                                } else {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    str = "Ignoring region with unsupported origin: ";
                                                    sbA0k.append(str);
                                                    sbA0n = sbA0k;
                                                    AbstractC116545dq.A04("TtmlParser", AnonymousClass001.A0e(strA007, sbA0n));
                                                }
                                            } else {
                                                fA03 = 0.0f;
                                                fA032 = 0.0f;
                                            }
                                            String strA008 = AbstractC53791QbN.A00("extent", xmlPullParserNewPullParser);
                                            if (strA008 == null && ((strA002 = AbstractC53791QbN.A00("style", xmlPullParserNewPullParser)) == null || (c53573QOr = (C53573QOr) mapA0w.get(strA002)) == null || (strA008 = c53573QOr.A0F) == null)) {
                                                fA033 = 1.0f;
                                                fA0E = 1.0f;
                                            } else {
                                                Matcher matcher5 = A04.matcher(strA008);
                                                Matcher matcher6 = A05.matcher(strA008);
                                                ?? A032 = "Ignoring region with malformed extent: ";
                                                if (matcher5.matches()) {
                                                    try {
                                                        fA033 = AbstractC50866Og1.A03(matcher5, 1) / 100.0f;
                                                        A032 = AbstractC50866Og1.A03(matcher5, 2) / 100.0f;
                                                        fA0E = A032;
                                                    } catch (NumberFormatException unused4) {
                                                        sbA0k = AnonymousClass001.A0k();
                                                        str = A032;
                                                    }
                                                } else if (matcher6.matches()) {
                                                    if (z2) {
                                                        fA033 = AbstractC50866Og1.A0E(matcher6, 1) / i5;
                                                        fA0E = AbstractC50866Og1.A0E(matcher6, 2) / iA0E;
                                                    }
                                                    sbA0n = AnonymousClass001.A0n("Ignoring region with missing tts:extent: ");
                                                    AbstractC116545dq.A04("TtmlParser", AnonymousClass001.A0e(strA007, sbA0n));
                                                } else {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    str = "Ignoring region with unsupported extent: ";
                                                    sbA0k.append(str);
                                                    sbA0n = sbA0k;
                                                    AbstractC116545dq.A04("TtmlParser", AnonymousClass001.A0e(strA007, sbA0n));
                                                }
                                            }
                                            String strA009 = AbstractC53791QbN.A00("displayAlign", xmlPullParserNewPullParser);
                                            if (strA009 != null) {
                                                String lowerCase = Ascii.toLowerCase(strA009);
                                                if (lowerCase.equals("center")) {
                                                    fA032 += fA0E / 2.0f;
                                                    i3 = 1;
                                                } else if (lowerCase.equals("after")) {
                                                    fA032 += fA0E;
                                                    i3 = 2;
                                                } else {
                                                    i3 = 0;
                                                }
                                                float f2 = 1.0f / iA0E2;
                                                String strA0010 = AbstractC53791QbN.A00("writingMode", xmlPullParserNewPullParser);
                                                if (strA0010 != null) {
                                                    String lowerCase2 = Ascii.toLowerCase(strA0010);
                                                    switch (lowerCase2.hashCode()) {
                                                        case 3694:
                                                            zEquals = lowerCase2.equals("tb");
                                                            i4 = 2;
                                                            if (!zEquals) {
                                                                i4 = Integer.MIN_VALUE;
                                                                break;
                                                            }
                                                            break;
                                                        case 3553396:
                                                            zEquals = lowerCase2.equals("tblr");
                                                            i4 = 2;
                                                            if (!zEquals) {
                                                            }
                                                            break;
                                                        case 3553576:
                                                            zEquals = lowerCase2.equals("tbrl");
                                                            i4 = 1;
                                                            if (!zEquals) {
                                                            }
                                                            break;
                                                        default:
                                                            i4 = Integer.MIN_VALUE;
                                                            break;
                                                    }
                                                    C52705Prx c52705Prx2 = new C52705Prx();
                                                    c52705Prx2.A02 = fA03;
                                                    c52705Prx2.A01 = fA032;
                                                    c52705Prx2.A06 = 0;
                                                    c52705Prx2.A05 = i3;
                                                    c52705Prx2.A04 = fA033;
                                                    c52705Prx2.A00 = fA0E;
                                                    c52705Prx2.A07 = 1;
                                                    c52705Prx2.A03 = f2;
                                                    c52705Prx2.A08 = i4;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    mapA0w2.put(strA006, c52705Prx2);
                                                }
                                            }
                                        }
                                    } else if (AbstractC53791QbN.A02("metadata", xmlPullParserNewPullParser)) {
                                        do {
                                            xmlPullParserNewPullParser.next();
                                            if (AbstractC53791QbN.A02("image", xmlPullParserNewPullParser) && (strA00 = AbstractC53791QbN.A00("id", xmlPullParserNewPullParser)) != null) {
                                                mapA0w3.put(strA00, xmlPullParserNewPullParser.nextText());
                                            }
                                        } while (!AbstractC53791QbN.A01("metadata", xmlPullParserNewPullParser));
                                    }
                                } while (!AbstractC53791QbN.A01("head", xmlPullParserNewPullParser));
                            } else {
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    C53573QOr c53573QOrA032 = A03(null, xmlPullParserNewPullParser);
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    String str5 = "";
                                    long jA00 = -9223372036854775807L;
                                    long jA002 = -9223372036854775807L;
                                    long jA003 = -9223372036854775807L;
                                    for (int i10 = 0; i10 < attributeCount; i10++) {
                                        String attributeName = xmlPullParserNewPullParser.getAttributeName(i10);
                                        String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i10);
                                        switch (attributeName.hashCode()) {
                                            case -934795532:
                                                if (!attributeName.equals(ServerW3CShippingAddressConstants.REGION) || !mapA0w2.containsKey(attributeValue6)) {
                                                    break;
                                                } else {
                                                    str5 = attributeValue6;
                                                    break;
                                                }
                                            case 99841:
                                                if (attributeName.equals("dur")) {
                                                    jA003 = A00(c52569Ppc, attributeValue6);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 100571:
                                                if (attributeName.equals("end")) {
                                                    jA002 = A00(c52569Ppc, attributeValue6);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 93616297:
                                                if (attributeName.equals("begin")) {
                                                    jA00 = A00(c52569Ppc, attributeValue6);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 109780401:
                                                if (attributeName.equals("style")) {
                                                    String strTrim2 = attributeValue6.trim();
                                                    String[] strArrA1b = strTrim2.isEmpty() ? new String[0] : AbstractC50863Ofy.A1b(strTrim2, "\\s+");
                                                    if (strArrA1b.length > 0) {
                                                        strArr = strArrA1b;
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            case 1292595405:
                                                if (!attributeName.equals("backgroundImage") || !attributeValue6.startsWith("#")) {
                                                    break;
                                                } else {
                                                    strSubstring = attributeValue6.substring(1);
                                                    break;
                                                }
                                        }
                                    }
                                    if (c54065QnX != null) {
                                        long j3 = c54065QnX.A02;
                                        j = -9223372036854775807L;
                                        if (j3 != -9223372036854775807L) {
                                            if (jA00 != -9223372036854775807L) {
                                                jA00 += j3;
                                            }
                                            if (jA002 != -9223372036854775807L) {
                                                jA002 += j3;
                                            }
                                        }
                                    } else {
                                        j = -9223372036854775807L;
                                    }
                                    if (jA002 != j) {
                                        j2 = jA002;
                                        C54065QnX c54065QnX2 = new C54065QnX(c54065QnX, c53573QOrA032, xmlPullParserNewPullParser.getName(), null, str5, strSubstring, strArr, jA00, j2);
                                        arrayDequeA11.push(c54065QnX2);
                                        if (c54065QnX != null) {
                                            List listA0t = c54065QnX.A00;
                                            if (listA0t == null) {
                                                listA0t = AnonymousClass001.A0t();
                                                c54065QnX.A00 = listA0t;
                                            }
                                            listA0t.add(c54065QnX2);
                                        }
                                    } else {
                                        if (jA003 != j) {
                                            j2 = jA00 + jA003;
                                        } else if (c54065QnX != null) {
                                            j2 = c54065QnX.A01;
                                            if (j2 == j) {
                                            }
                                        }
                                        C54065QnX c54065QnX22 = new C54065QnX(c54065QnX, c53573QOrA032, xmlPullParserNewPullParser.getName(), null, str5, strSubstring, strArr, jA00, j2);
                                        arrayDequeA11.push(c54065QnX22);
                                        if (c54065QnX != null) {
                                        }
                                    }
                                } catch (Pbv e) {
                                    AbstractC116545dq.A06("TtmlParser", "Suppressing parser error", e);
                                }
                            }
                            i6 = 1;
                        } else {
                            z = false;
                            if (name.equals("information")) {
                            }
                            if (z) {
                            }
                            i6 = 1;
                        }
                    } else if (eventType == 4) {
                        AbstractC116205dI.A01(c54065QnX);
                        C54065QnX c54065QnX3 = new C54065QnX(null, null, null, xmlPullParserNewPullParser.getText().replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), "", null, null, -9223372036854775807L, -9223372036854775807L);
                        List listA0t2 = c54065QnX.A00;
                        if (listA0t2 == null) {
                            listA0t2 = AnonymousClass001.A0t();
                            c54065QnX.A00 = listA0t2;
                        }
                        listA0t2.add(c54065QnX3);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            Object objPeek = arrayDequeA11.peek();
                            AbstractC116205dI.A01(objPeek);
                            C54065QnX c54065QnX4 = (C54065QnX) objPeek;
                            c54691RIp = new C54691RIp();
                            c54691RIp.A00 = c54065QnX4;
                            c54691RIp.A03 = mapA0w2;
                            c54691RIp.A02 = mapA0w3;
                            c54691RIp.A01 = Collections.unmodifiableMap(mapA0w);
                            TreeSet treeSet = new TreeSet();
                            int i11 = 0;
                            C54065QnX.A05(c54065QnX4, treeSet, false);
                            long[] jArr = new long[treeSet.size()];
                            Iterator it = treeSet.iterator();
                            while (it.hasNext()) {
                                jArr[i11] = ECI.A07(it);
                                i11++;
                            }
                            c54691RIp.A04 = jArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayDequeA11.pop();
                    }
                } else if (eventType == 2) {
                    i6++;
                } else if (eventType == 3) {
                    i6--;
                }
                xmlPullParserNewPullParser.next();
            }
            AbstractC116205dI.A01(c54691RIp);
            AbstractC53621QTm.A01(interfaceC56100Rvq, c54691RIp, qiq);
        } catch (IOException e2) {
            throw AbstractC50863Ofy.A0h("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw AbstractC50863Ofy.A0h("Unable to decode source", e3);
        }
    }

    @Override // p000X.InterfaceC55843Rqq
    public /* synthetic */ void reset() {
    }
}
