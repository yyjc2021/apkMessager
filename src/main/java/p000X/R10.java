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

/* loaded from: classes10.dex */
public final class R10 implements InterfaceC55784RpY {
    public static final C52522Pop A01;
    public final XmlPullParserFactory A00;
    public static final Pattern A07 = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern A08 = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern A03 = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern A06 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern A04 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern A05 = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern A02 = Pattern.compile("^(\\d+) (\\d+)$");

    static {
        C52522Pop c52522Pop = new C52522Pop();
        c52522Pop.A00 = 30.0f;
        c52522Pop.A01 = 1;
        c52522Pop.A02 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c52522Pop;
    }

    public R10() throws XmlPullParserException {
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
    public static long A00(C52522Pop c52522Pop, String str) throws C51435OtI, NumberFormatException {
        double d;
        double d2;
        double d3;
        Matcher matcher = A07.matcher(str);
        if (matcher.matches()) {
            double dA0O = (AbstractC50864Ofz.A0O(matcher, 1) * 3600) + (AbstractC50864Ofz.A0O(matcher, 2) * 60) + AbstractC50864Ofz.A0O(matcher, 3);
            String strGroup = matcher.group(4);
            d = dA0O + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r0) / c52522Pop.A00 : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r0) / c52522Pop.A01) / c52522Pop.A00 : 0.0d);
        } else {
            Matcher matcher2 = A08.matcher(str);
            if (!matcher2.matches()) {
                throw new C51435OtI(AbstractC10760Rg.A0Z("Malformed time expression: ", str));
            }
            d = Double.parseDouble(AbstractC50863Ofy.A0w(matcher2, 1));
            String strA0w = AbstractC50863Ofy.A0w(matcher2, 2);
            switch (strA0w.hashCode()) {
                case 102:
                    if (strA0w.equals("f")) {
                        d2 = c52522Pop.A00;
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
                        d2 = c52522Pop.A02;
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

    public static C53572QOq A02(C53572QOq c53572QOq, Object obj) {
        return obj == null ? new C53572QOq() : c53572QOq;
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
    public static C53572QOq A03(C53572QOq c53572QOq, XmlPullParser xmlPullParser) throws C51435OtI {
        boolean zEquals;
        char c;
        StringBuilder sbA0k;
        String str;
        int i;
        C678737o c678737oA02;
        int i2;
        int iHashCode;
        boolean zEquals2;
        C51435OtI c51435OtI;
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
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A06 = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    continue;
                case 1:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A0F = attributeValue;
                    continue;
                case 2:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A0G = attributeValue;
                    continue;
                case 3:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A0D = A01(attributeValue);
                    continue;
                case 4:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A0I = attributeValue;
                    continue;
                case 5:
                    String lowerCase = Ascii.toLowerCase(attributeValue);
                    switch (lowerCase.hashCode()) {
                        case -1461280213:
                            if (lowerCase.equals("nounderline")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i7 = 0;
                                c53572QOq.A0B = i7;
                                break;
                            } else {
                                continue;
                            }
                        case -1026963764:
                            if (lowerCase.equals("underline")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i7 = 1;
                                c53572QOq.A0B = i7;
                                break;
                            } else {
                                break;
                            }
                        case 913457136:
                            if (lowerCase.equals("nolinethrough")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i6 = 0;
                                c53572QOq.A07 = i6;
                                break;
                            } else {
                                break;
                            }
                        case 1679736913:
                            if (lowerCase.equals("linethrough")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i6 = 1;
                                c53572QOq.A07 = i6;
                                break;
                            } else {
                                break;
                            }
                    }
                    break;
                case 6:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A03 = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    continue;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        c53572QOq = A02(c53572QOq, c53572QOq);
                        c53572QOq.A0H = attributeValue;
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
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i5 = 2;
                                c53572QOq.A09 = i5;
                                break;
                            }
                        case -410956671:
                            if (lowerCase2.equals("container")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i5 = 1;
                                c53572QOq.A09 = i5;
                                break;
                            } else {
                                continue;
                            }
                        case -250518009:
                            if (lowerCase2.equals("delimiter")) {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i5 = 4;
                                c53572QOq.A09 = i5;
                                break;
                            } else {
                                break;
                            }
                        case -136074796:
                            str2 = "textContainer";
                            if (lowerCase2.equals(str2)) {
                                break;
                            } else {
                                c53572QOq = A02(c53572QOq, c53572QOq);
                                i5 = 3;
                                c53572QOq.A09 = i5;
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
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    try {
                        c53572QOq.A04 = QVP.A00(attributeValue, false);
                        c53572QOq.A0K = true;
                        continue;
                    } catch (IllegalArgumentException unused) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Failed parsing color value: ";
                        break;
                    }
                case '\n':
                    c53572QOq = A02(c53572QOq, c53572QOq);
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
                    c53572QOq.A01 = fMin;
                    continue;
                case 11:
                    String lowerCase3 = Ascii.toLowerCase(attributeValue);
                    if (lowerCase3.equals("all")) {
                        c53572QOq = A02(c53572QOq, c53572QOq);
                        i4 = 1;
                    } else if (lowerCase3.equals("none")) {
                        c53572QOq = A02(c53572QOq, c53572QOq);
                        i4 = 0;
                    } else {
                        continue;
                    }
                    c53572QOq.A0A = i4;
                case '\f':
                    C53572QOq c53572QOq2 = c53572QOq;
                    if (c53572QOq == null) {
                        try {
                            c53572QOq2 = new C53572QOq();
                        } catch (C51435OtI unused2) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "Failed parsing fontSize value: ";
                            break;
                        }
                    }
                    c53572QOq = c53572QOq2;
                    String[] strArrA1b = AbstractC50863Ofy.A1b(attributeValue, "\\s+");
                    int length = strArrA1b.length;
                    if (length == 1) {
                        matcher = A03.matcher(attributeValue);
                    } else if (length != 2) {
                        c51435OtI = new C51435OtI(AbstractC10760Rg.A0i("Invalid number of entries for fontSize: ", ".", length));
                        throw c51435OtI;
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
                                    c53572QOq2.A05 = 3;
                                    c53572QOq2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                c51435OtI = new C51435OtI(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            case 3240:
                                if (strA0w.equals("em")) {
                                    c53572QOq2.A05 = 2;
                                    c53572QOq2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                c51435OtI = new C51435OtI(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            case 3592:
                                if (strA0w.equals("px")) {
                                    c53572QOq2.A05 = 1;
                                    c53572QOq2.A00 = AbstractC50866Og1.A03(matcher, 1);
                                    continue;
                                }
                                c51435OtI = new C51435OtI(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                            default:
                                c51435OtI = new C51435OtI(AbstractC10760Rg.A0k("Invalid unit for fontSize: '", strA0w, "'."));
                                break;
                        }
                    } else {
                        c51435OtI = new C51435OtI(AbstractC10760Rg.A0k("Invalid expression for fontSize: '", attributeValue, "'."));
                    }
                    throw c51435OtI;
                case '\r':
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    ImmutableSet immutableSet = QJP.A03;
                    QJP qjp = null;
                    if (attributeValue != null) {
                        String lowerCase4 = Ascii.toLowerCase(attributeValue.trim());
                        if (!lowerCase4.isEmpty()) {
                            ImmutableSet immutableSetA09 = ImmutableSet.A09(TextUtils.split(lowerCase4, QJP.A07));
                            String str4 = (String) AbstractC53412Zr.A09(C27C.A02(QJP.A05, immutableSetA09), "outside");
                            int iHashCode2 = str4.hashCode();
                            int i9 = 2;
                            int i10 = -1;
                            if (iHashCode2 == -1392885889) {
                                i = 1;
                                c678737oA02 = C27C.A02(QJP.A06, immutableSetA09);
                                if (c678737oA02.isEmpty()) {
                                    C678737o c678737oA022 = C27C.A02(QJP.A03, immutableSetA09);
                                    C678737o c678737oA023 = C27C.A02(QJP.A04, immutableSetA09);
                                    if (!c678737oA022.isEmpty() || !c678737oA023.isEmpty()) {
                                        String str5 = (String) AbstractC53412Zr.A09(c678737oA022, "filled");
                                        int iHashCode3 = str5.hashCode();
                                        if (iHashCode3 == -1274499742 || iHashCode3 != 3417674) {
                                            i2 = 1;
                                            String str6 = (String) AbstractC53412Zr.A09(c678737oA023, "circle");
                                            iHashCode = str6.hashCode();
                                            if (iHashCode == -1360216880) {
                                                i9 = 1;
                                                qjp = new QJP();
                                                qjp.A01 = i9;
                                            } else if (iHashCode != -905816648) {
                                                if (iHashCode != 99657 || !str6.equals("dot")) {
                                                }
                                                qjp = new QJP();
                                                qjp.A01 = i9;
                                            } else {
                                                i9 = 3;
                                                if (!str6.equals("sesame")) {
                                                }
                                                qjp = new QJP();
                                                qjp.A01 = i9;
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
                                    qjp.A00 = i2;
                                    qjp.A02 = i;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    String strA0h = AnonymousClass001.A0h(c678737oA02.iterator());
                                    int iHashCode4 = strA0h.hashCode();
                                    if (iHashCode4 != 3005871 && iHashCode4 == 3387192 && strA0h.equals("none")) {
                                        i10 = 0;
                                    }
                                }
                                i2 = 0;
                                qjp = new QJP();
                                qjp.A01 = i10;
                                qjp.A00 = i2;
                                qjp.A02 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                if (iHashCode2 != -1106037339) {
                                    if (iHashCode2 == 92734940) {
                                        zEquals2 = str4.equals("after");
                                        i = 2;
                                    }
                                    i = 1;
                                    c678737oA02 = C27C.A02(QJP.A06, immutableSetA09);
                                    if (c678737oA02.isEmpty()) {
                                    }
                                    i2 = 0;
                                    qjp = new QJP();
                                    qjp.A01 = i10;
                                    qjp.A00 = i2;
                                    qjp.A02 = i;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    zEquals2 = str4.equals("outside");
                                    i = -2;
                                }
                                if (!zEquals2) {
                                }
                                c678737oA02 = C27C.A02(QJP.A06, immutableSetA09);
                                if (c678737oA02.isEmpty()) {
                                }
                                i2 = 0;
                                qjp = new QJP();
                                qjp.A01 = i10;
                                qjp.A00 = i2;
                                qjp.A02 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                    c53572QOq.A0E = qjp;
                    continue;
                    break;
                case 14:
                    String lowerCase5 = Ascii.toLowerCase(attributeValue);
                    if (lowerCase5.equals("before")) {
                        c53572QOq = A02(c53572QOq, c53572QOq);
                        i3 = 1;
                    } else if (lowerCase5.equals("after")) {
                        c53572QOq = A02(c53572QOq, c53572QOq);
                        i3 = 2;
                    } else {
                        continue;
                    }
                    c53572QOq.A08 = i3;
                case 15:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    try {
                        c53572QOq.A02 = QVP.A00(attributeValue, false);
                        c53572QOq.A0J = true;
                        continue;
                    } catch (IllegalArgumentException unused3) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Failed parsing background value: ";
                        break;
                    }
                case 16:
                    c53572QOq = A02(c53572QOq, c53572QOq);
                    c53572QOq.A0C = A01(attributeValue);
                    continue;
                default:
            }
            AbstractC116545dq.A04("TtmlParser", C18P.A0n(str, attributeValue, sbA0k));
        }
        return c53572QOq;
    }

    @Override // p000X.InterfaceC55784RpY
    public void CgT(InterfaceC56100Rvq interfaceC56100Rvq, C53427QGw c53427QGw, byte[] bArr, int i, int i2) {
        AbstractC52903PvR.A00(interfaceC56100Rvq, CgY(bArr, i, i2), c53427QGw);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:248:0x0528. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d9 A[Catch: OtI -> 0x02e8, IOException -> 0x059b, XmlPullParserException -> 0x05a3, TryCatch #0 {OtI -> 0x02e8, blocks: (B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:99:0x022b, B:101:0x0233, B:102:0x0238, B:104:0x0240, B:105:0x0245, B:107:0x024d, B:108:0x0252, B:110:0x025a, B:112:0x0264, B:113:0x0267, B:116:0x026b, B:117:0x0272, B:119:0x027a, B:121:0x0282, B:125:0x028f, B:129:0x029e, B:132:0x02a4, B:138:0x02b3, B:144:0x02c1, B:146:0x02d9, B:148:0x02dd, B:149:0x02e3, B:142:0x02bb), top: B:277:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012c A[Catch: IOException -> 0x059b, XmlPullParserException -> 0x05a3, TryCatch #7 {IOException -> 0x059b, XmlPullParserException -> 0x05a3, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0124, B:47:0x012c, B:49:0x013a, B:50:0x0140, B:51:0x014d, B:43:0x011f, B:53:0x0154, B:55:0x015a, B:57:0x0162, B:59:0x016a, B:61:0x0172, B:63:0x017a, B:65:0x0182, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:77:0x01b2, B:79:0x01ba, B:81:0x01c2, B:86:0x01d0, B:180:0x03b4, B:87:0x01df, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:99:0x022b, B:101:0x0233, B:102:0x0238, B:104:0x0240, B:105:0x0245, B:107:0x024d, B:108:0x0252, B:110:0x025a, B:112:0x0264, B:113:0x0267, B:116:0x026b, B:117:0x0272, B:119:0x027a, B:121:0x0282, B:125:0x028f, B:129:0x029e, B:132:0x02a4, B:138:0x02b3, B:144:0x02c1, B:146:0x02d9, B:148:0x02dd, B:149:0x02e3, B:142:0x02bb, B:181:0x03bd, B:183:0x03c8, B:185:0x03d7, B:187:0x03e1, B:188:0x03e4, B:191:0x03f0, B:189:0x03e7, B:192:0x0400, B:178:0x03ae, B:194:0x0404, B:195:0x040a, B:197:0x0412, B:199:0x041a, B:201:0x0422, B:203:0x0428, B:205:0x0432, B:208:0x043a, B:210:0x044e, B:217:0x047c, B:219:0x0484, B:221:0x048a, B:223:0x0494, B:236:0x04ea, B:238:0x04f2, B:240:0x04fe, B:242:0x0506, B:245:0x0511, B:247:0x0520, B:248:0x0528, B:250:0x052c, B:256:0x054a, B:258:0x0564, B:251:0x0534, B:252:0x053c, B:243:0x0509, B:225:0x0498, B:227:0x04ac, B:228:0x04b7, B:231:0x04bf, B:233:0x04d8, B:177:0x03a5, B:234:0x04de, B:176:0x03a2, B:232:0x04d2, B:211:0x0459, B:175:0x039c, B:214:0x0461, B:215:0x0474, B:259:0x056b, B:261:0x0573, B:263:0x057e, B:265:0x0586, B:266:0x058f, B:151:0x02e9, B:155:0x02f7, B:157:0x0330, B:158:0x0336, B:161:0x033d, B:163:0x0347, B:164:0x0378, B:166:0x037e, B:167:0x0388, B:169:0x038d, B:171:0x0393, B:174:0x0399, B:269:0x0597), top: B:287:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152 A[PHI: r18 r22
      0x0152: PHI (r18v4 int) = (r18v1 int), (r18v5 int), (r18v1 int) binds: [B:46:0x012a, B:51:0x014d, B:49:0x013a] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r22v4 int) = (r22v1 int), (r22v5 int), (r22v1 int) binds: [B:46:0x012a, B:51:0x014d, B:49:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d0 A[Catch: IOException -> 0x059b, XmlPullParserException -> 0x05a3, TRY_ENTER, TryCatch #7 {IOException -> 0x059b, XmlPullParserException -> 0x05a3, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0124, B:47:0x012c, B:49:0x013a, B:50:0x0140, B:51:0x014d, B:43:0x011f, B:53:0x0154, B:55:0x015a, B:57:0x0162, B:59:0x016a, B:61:0x0172, B:63:0x017a, B:65:0x0182, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:77:0x01b2, B:79:0x01ba, B:81:0x01c2, B:86:0x01d0, B:180:0x03b4, B:87:0x01df, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:99:0x022b, B:101:0x0233, B:102:0x0238, B:104:0x0240, B:105:0x0245, B:107:0x024d, B:108:0x0252, B:110:0x025a, B:112:0x0264, B:113:0x0267, B:116:0x026b, B:117:0x0272, B:119:0x027a, B:121:0x0282, B:125:0x028f, B:129:0x029e, B:132:0x02a4, B:138:0x02b3, B:144:0x02c1, B:146:0x02d9, B:148:0x02dd, B:149:0x02e3, B:142:0x02bb, B:181:0x03bd, B:183:0x03c8, B:185:0x03d7, B:187:0x03e1, B:188:0x03e4, B:191:0x03f0, B:189:0x03e7, B:192:0x0400, B:178:0x03ae, B:194:0x0404, B:195:0x040a, B:197:0x0412, B:199:0x041a, B:201:0x0422, B:203:0x0428, B:205:0x0432, B:208:0x043a, B:210:0x044e, B:217:0x047c, B:219:0x0484, B:221:0x048a, B:223:0x0494, B:236:0x04ea, B:238:0x04f2, B:240:0x04fe, B:242:0x0506, B:245:0x0511, B:247:0x0520, B:248:0x0528, B:250:0x052c, B:256:0x054a, B:258:0x0564, B:251:0x0534, B:252:0x053c, B:243:0x0509, B:225:0x0498, B:227:0x04ac, B:228:0x04b7, B:231:0x04bf, B:233:0x04d8, B:177:0x03a5, B:234:0x04de, B:176:0x03a2, B:232:0x04d2, B:211:0x0459, B:175:0x039c, B:214:0x0461, B:215:0x0474, B:259:0x056b, B:261:0x0573, B:263:0x057e, B:265:0x0586, B:266:0x058f, B:151:0x02e9, B:155:0x02f7, B:157:0x0330, B:158:0x0336, B:161:0x033d, B:163:0x0347, B:164:0x0378, B:166:0x037e, B:167:0x0388, B:169:0x038d, B:171:0x0393, B:174:0x0399, B:269:0x0597), top: B:287:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01df A[Catch: IOException -> 0x059b, XmlPullParserException -> 0x05a3, TryCatch #7 {IOException -> 0x059b, XmlPullParserException -> 0x05a3, blocks: (B:3:0x0006, B:5:0x0038, B:8:0x0063, B:10:0x006c, B:13:0x0075, B:15:0x007b, B:17:0x0085, B:18:0x0089, B:20:0x0091, B:24:0x00a5, B:25:0x00b5, B:27:0x00c1, B:28:0x00c5, B:30:0x00d2, B:31:0x00d6, B:33:0x00ee, B:35:0x00fe, B:37:0x0103, B:42:0x0111, B:45:0x0124, B:47:0x012c, B:49:0x013a, B:50:0x0140, B:51:0x014d, B:43:0x011f, B:53:0x0154, B:55:0x015a, B:57:0x0162, B:59:0x016a, B:61:0x0172, B:63:0x017a, B:65:0x0182, B:67:0x018a, B:69:0x0192, B:71:0x019a, B:73:0x01a2, B:75:0x01aa, B:77:0x01b2, B:79:0x01ba, B:81:0x01c2, B:86:0x01d0, B:180:0x03b4, B:87:0x01df, B:89:0x01e7, B:91:0x0208, B:92:0x0214, B:123:0x0289, B:94:0x0218, B:96:0x0220, B:99:0x022b, B:101:0x0233, B:102:0x0238, B:104:0x0240, B:105:0x0245, B:107:0x024d, B:108:0x0252, B:110:0x025a, B:112:0x0264, B:113:0x0267, B:116:0x026b, B:117:0x0272, B:119:0x027a, B:121:0x0282, B:125:0x028f, B:129:0x029e, B:132:0x02a4, B:138:0x02b3, B:144:0x02c1, B:146:0x02d9, B:148:0x02dd, B:149:0x02e3, B:142:0x02bb, B:181:0x03bd, B:183:0x03c8, B:185:0x03d7, B:187:0x03e1, B:188:0x03e4, B:191:0x03f0, B:189:0x03e7, B:192:0x0400, B:178:0x03ae, B:194:0x0404, B:195:0x040a, B:197:0x0412, B:199:0x041a, B:201:0x0422, B:203:0x0428, B:205:0x0432, B:208:0x043a, B:210:0x044e, B:217:0x047c, B:219:0x0484, B:221:0x048a, B:223:0x0494, B:236:0x04ea, B:238:0x04f2, B:240:0x04fe, B:242:0x0506, B:245:0x0511, B:247:0x0520, B:248:0x0528, B:250:0x052c, B:256:0x054a, B:258:0x0564, B:251:0x0534, B:252:0x053c, B:243:0x0509, B:225:0x0498, B:227:0x04ac, B:228:0x04b7, B:231:0x04bf, B:233:0x04d8, B:177:0x03a5, B:234:0x04de, B:176:0x03a2, B:232:0x04d2, B:211:0x0459, B:175:0x039c, B:214:0x0461, B:215:0x0474, B:259:0x056b, B:261:0x0573, B:263:0x057e, B:265:0x0586, B:266:0x058f, B:151:0x02e9, B:155:0x02f7, B:157:0x0330, B:158:0x0336, B:161:0x033d, B:163:0x0347, B:164:0x0378, B:166:0x037e, B:167:0x0388, B:169:0x038d, B:171:0x0393, B:174:0x0399, B:269:0x0597), top: B:287:0x0006 }] */
    /* JADX WARN: Type inference failed for: r13v10, types: [float] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v8 */
    @Override // p000X.InterfaceC55784RpY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC55899Rs1 CgY(byte[] bArr, int i, int i2) throws XmlPullParserException, C51435OtI, NumberFormatException, IOException {
        boolean z;
        long j;
        long j2;
        String strA00;
        float fA03;
        float fA032;
        float fA033;
        float fA0E;
        int i3;
        int i4;
        boolean zEquals;
        String strA002;
        C53572QOq c53572QOq;
        StringBuilder sbA0n;
        String str;
        StringBuilder sbA0k;
        String strA003;
        C53572QOq c53572QOq2;
        float fA01;
        String strA004;
        int iA0E = 0;
        int i5 = 0;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.A00.newPullParser();
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            C52695Prn c52695Prn = new C52695Prn();
            c52695Prn.A02 = -3.4028235E38f;
            c52695Prn.A01 = -3.4028235E38f;
            c52695Prn.A06 = Integer.MIN_VALUE;
            c52695Prn.A05 = Integer.MIN_VALUE;
            c52695Prn.A04 = -3.4028235E38f;
            c52695Prn.A00 = -3.4028235E38f;
            c52695Prn.A07 = Integer.MIN_VALUE;
            c52695Prn.A03 = -3.4028235E38f;
            c52695Prn.A08 = Integer.MIN_VALUE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA0w2.put("", c52695Prn);
            boolean z2 = false;
            C54320R0o c54320R0o = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDequeA11 = AbstractC50863Ofy.A11();
            C52522Pop c52522Pop = A01;
            int iA0E2 = 15;
            int i6 = 0;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                C54064QnW c54064QnW = (C54064QnW) arrayDequeA11.peek();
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
                            int i8 = c52522Pop.A01;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
                            if (attributeValue3 != null) {
                                i8 = Integer.parseInt(attributeValue3);
                            }
                            int i9 = c52522Pop.A02;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
                            if (attributeValue4 != null) {
                                i9 = Integer.parseInt(attributeValue4);
                            }
                            float f = i7 * fA01;
                            c52522Pop = new C52522Pop();
                            c52522Pop.A00 = f;
                            c52522Pop.A01 = i8;
                            c52522Pop.A02 = i9;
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
                                        C53572QOq c53572QOqA03 = A03(new C53572QOq(), xmlPullParserNewPullParser);
                                        if (strA005 != null) {
                                            String strTrim = strA005.trim();
                                            for (String str2 : strTrim.isEmpty() ? new String[0] : AbstractC50863Ofy.A1b(strTrim, "\\s+")) {
                                                c53572QOqA03.A00((C53572QOq) mapA0w.get(str2));
                                            }
                                        }
                                        String str3 = c53572QOqA03.A0H;
                                        if (str3 != null) {
                                            mapA0w.put(str3, c53572QOqA03);
                                        }
                                    } else if (AbstractC53791QbN.A02(ServerW3CShippingAddressConstants.REGION, xmlPullParserNewPullParser)) {
                                        String strA006 = AbstractC53791QbN.A00("id", xmlPullParserNewPullParser);
                                        if (strA006 != null) {
                                            String strA007 = AbstractC53791QbN.A00("origin", xmlPullParserNewPullParser);
                                            if (strA007 == null && (strA003 = AbstractC53791QbN.A00("style", xmlPullParserNewPullParser)) != null && (c53572QOq2 = (C53572QOq) mapA0w.get(strA003)) != null) {
                                                strA007 = c53572QOq2.A0I;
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
                                            if (strA008 == null && ((strA002 = AbstractC53791QbN.A00("style", xmlPullParserNewPullParser)) == null || (c53572QOq = (C53572QOq) mapA0w.get(strA002)) == null || (strA008 = c53572QOq.A0F) == null)) {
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
                                                    C52695Prn c52695Prn2 = new C52695Prn();
                                                    c52695Prn2.A02 = fA03;
                                                    c52695Prn2.A01 = fA032;
                                                    c52695Prn2.A06 = 0;
                                                    c52695Prn2.A05 = i3;
                                                    c52695Prn2.A04 = fA033;
                                                    c52695Prn2.A00 = fA0E;
                                                    c52695Prn2.A07 = 1;
                                                    c52695Prn2.A03 = f2;
                                                    c52695Prn2.A08 = i4;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    mapA0w2.put(strA006, c52695Prn2);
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
                                    C53572QOq c53572QOqA032 = A03(null, xmlPullParserNewPullParser);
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
                                                    jA003 = A00(c52522Pop, attributeValue6);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 100571:
                                                if (attributeName.equals("end")) {
                                                    jA002 = A00(c52522Pop, attributeValue6);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 93616297:
                                                if (attributeName.equals("begin")) {
                                                    jA00 = A00(c52522Pop, attributeValue6);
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
                                                break;
                                        }
                                    }
                                    if (c54064QnW != null) {
                                        long j3 = c54064QnW.A02;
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
                                        C54064QnW c54064QnW2 = new C54064QnW(c54064QnW, c53572QOqA032, xmlPullParserNewPullParser.getName(), null, str5, strSubstring, strArr, jA00, j2);
                                        arrayDequeA11.push(c54064QnW2);
                                        if (c54064QnW != null) {
                                            List listA0t = c54064QnW.A00;
                                            if (listA0t == null) {
                                                listA0t = AnonymousClass001.A0t();
                                                c54064QnW.A00 = listA0t;
                                            }
                                            listA0t.add(c54064QnW2);
                                        }
                                    } else {
                                        if (jA003 != j) {
                                            j2 = jA00 + jA003;
                                        } else if (c54064QnW != null) {
                                            j2 = c54064QnW.A01;
                                            if (j2 == j) {
                                            }
                                        }
                                        C54064QnW c54064QnW22 = new C54064QnW(c54064QnW, c53572QOqA032, xmlPullParserNewPullParser.getName(), null, str5, strSubstring, strArr, jA00, j2);
                                        arrayDequeA11.push(c54064QnW22);
                                        if (c54064QnW != null) {
                                        }
                                    }
                                } catch (C51435OtI e) {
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
                        AbstractC116205dI.A01(c54064QnW);
                        C54064QnW c54064QnW3 = new C54064QnW(null, null, null, xmlPullParserNewPullParser.getText().replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), "", null, null, -9223372036854775807L, -9223372036854775807L);
                        List listA0t2 = c54064QnW.A00;
                        if (listA0t2 == null) {
                            listA0t2 = AnonymousClass001.A0t();
                            c54064QnW.A00 = listA0t2;
                        }
                        listA0t2.add(c54064QnW3);
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                            Object objPeek = arrayDequeA11.peek();
                            AbstractC116205dI.A01(objPeek);
                            C54064QnW c54064QnW4 = (C54064QnW) objPeek;
                            c54320R0o = new C54320R0o();
                            c54320R0o.A00 = c54064QnW4;
                            c54320R0o.A03 = mapA0w2;
                            c54320R0o.A02 = mapA0w3;
                            c54320R0o.A01 = Collections.unmodifiableMap(mapA0w);
                            TreeSet treeSet = new TreeSet();
                            int i11 = 0;
                            C54064QnW.A05(c54064QnW4, treeSet, false);
                            long[] jArr = new long[treeSet.size()];
                            Iterator it = treeSet.iterator();
                            while (it.hasNext()) {
                                jArr[i11] = ECI.A07(it);
                                i11++;
                            }
                            c54320R0o.A04 = jArr;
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
            AbstractC116205dI.A01(c54320R0o);
            return c54320R0o;
        } catch (IOException e2) {
            throw AbstractC50863Ofy.A0h("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException e3) {
            throw AbstractC50863Ofy.A0h("Unable to decode source", e3);
        }
    }
}
