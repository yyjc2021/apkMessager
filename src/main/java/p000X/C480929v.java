package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Paint;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.29v */
/* loaded from: classes2.dex */
public final class C480929v {
    public Paint A00;
    public TriState A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;

    public C480929v(int i) {
    }

    public static String A00(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 12) {
            return null;
        }
        int i = (int) (Resources.getSystem().getDisplayMetrics().density * 100.0f);
        int i2 = i / 100;
        int i3 = (i / 10) % 10;
        int i4 = i % 10;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        if (i3 > 0) {
            sb.append('.');
            sb.append(i3);
            if (i4 > 0) {
                sb.append(i4);
            }
        }
        return StringFormatUtil.formatStrLocaleSafe("https://lookaside.facebook.com/ras/v2/?id=%s&cfg=d$%sx", str, sb.toString());
    }

    private String A01() {
        FbUserSession fbUserSessionA05 = C1BN.A05(this.A02);
        C0M4 c0m4 = this.A03;
        c0m4.get();
        String strA0v = C18N.A0v(C1CO.A0A(fbUserSessionA05), 36876700872868622L);
        c0m4.get();
        if (strA0v == null || strA0v.length() == 0) {
            return null;
        }
        return strA0v;
    }

    public String A02(Resources resources, int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        String strA03 = A03(resources, i);
        if (strA03 != null) {
            return strA03;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Unable to parse Redrawable: (id: 0x", Integer.toHexString(i), ")"));
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0138 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:141:0x00ce, B:143:0x00d9, B:145:0x00e3, B:152:0x0111, B:155:0x0121, B:156:0x012d, B:157:0x012e, B:159:0x0138, B:160:0x013d, B:146:0x00e8, B:148:0x00ee, B:150:0x010c), top: B:192:0x00ce, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A03(Resources resources, int i) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        C70433Ky c70433Ky;
        String resourceName;
        int next;
        String string;
        String strLocaleSafe;
        String string2 = resources.getString(i);
        if (string2.startsWith("R|")) {
            String[] strArrSplit = string2.split("\\|");
            if (strArrSplit.length != 6) {
                throw AbstractC10760Rg.A06("Unexpected inline redrawable format: ", string2);
            }
            String strA00 = A00(strArrSplit[2]);
            if (strA00 != null) {
                String strA01 = A01();
                if (!TextUtils.isEmpty(strA01)) {
                    strA00 = AbstractC10760Rg.A0Z(strA00, strA01);
                }
                strLocaleSafe = null;
            } else {
                String str = strArrSplit[1];
                strLocaleSafe = TextUtils.isEmpty(str) ? null : StringFormatUtil.formatStrLocaleSafe("https://lookaside.facebook.com/redrawable/%s/", str);
                if (strLocaleSafe != null) {
                    FbUserSession fbUserSessionA04 = C1BN.A04(this.A02);
                    this.A03.get();
                    String strA0v = C18N.A0v(C1CO.A0A(fbUserSessionA04), 36876700872934159L);
                    if (!TextUtils.isEmpty(strA0v)) {
                        strLocaleSafe = AbstractC10760Rg.A0Z(strLocaleSafe, strA0v);
                    }
                }
            }
            Integer.parseInt(strArrSplit[3]);
            Integer.parseInt(strArrSplit[4]);
            Integer.parseInt(strArrSplit[5]);
            if (strLocaleSafe == null && strA00 == null) {
                throw C18O.A0S("Tried to parse ReDrawable but couldn't find a valid URL! (id: 0x", Integer.toHexString(i), ")");
            }
            c70433Ky = (C70433Ky) C70433Ky.A02.A3k();
            if (c70433Ky == null) {
                c70433Ky = new C70433Ky();
            }
            c70433Ky.A00 = strLocaleSafe;
            c70433Ky.A01 = strA00;
        } else {
            int length = string2.length();
            if (length < 4 || !".xml".equalsIgnoreCase(string2.substring(length - 4))) {
                c70433Ky = null;
            } else {
                try {
                    try {
                        XmlResourceParser xml = resources.getXml(i);
                        do {
                            try {
                                next = xml.next();
                                if (next == 2) {
                                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(xml, AbstractC43441vY.A1m);
                                    try {
                                        String strA002 = A00(typedArrayObtainAttributes.getString(2));
                                        String strA0Z = null;
                                        if (strA002 != null) {
                                            String strA012 = A01();
                                            if (!TextUtils.isEmpty(strA012)) {
                                                strA002 = AbstractC10760Rg.A0Z(strA002, strA012);
                                            }
                                        } else {
                                            string = typedArrayObtainAttributes.getString(4);
                                            if (string != null) {
                                                FbUserSession fbUserSessionA042 = C1BN.A04(this.A02);
                                                this.A03.get();
                                                String strA0v2 = C18N.A0v(C1CO.A0A(fbUserSessionA042), 36876700872934159L);
                                                if (!TextUtils.isEmpty(strA0v2)) {
                                                    strA0Z = AbstractC10760Rg.A0Z(string, strA0v2);
                                                }
                                                typedArrayObtainAttributes.getDimensionPixelSize(1, 0);
                                                typedArrayObtainAttributes.getDimensionPixelSize(0, 0);
                                                typedArrayObtainAttributes.getInteger(3, 0);
                                                if (string != null && strA002 == null) {
                                                    throw C18O.A0S("Tried to parse ReDrawable but couldn't find a valid URL! (id: 0x", Integer.toHexString(i), ")");
                                                }
                                                c70433Ky = (C70433Ky) C70433Ky.A02.A3k();
                                                if (c70433Ky == null) {
                                                    c70433Ky = new C70433Ky();
                                                }
                                                c70433Ky.A00 = string;
                                                c70433Ky.A01 = strA002;
                                                typedArrayObtainAttributes.recycle();
                                                xml.close();
                                            }
                                        }
                                        string = strA0Z;
                                        typedArrayObtainAttributes.getDimensionPixelSize(1, 0);
                                        typedArrayObtainAttributes.getDimensionPixelSize(0, 0);
                                        typedArrayObtainAttributes.getInteger(3, 0);
                                        if (string != null) {
                                        }
                                        c70433Ky = (C70433Ky) C70433Ky.A02.A3k();
                                        if (c70433Ky == null) {
                                        }
                                        c70433Ky.A00 = string;
                                        c70433Ky.A01 = strA002;
                                        typedArrayObtainAttributes.recycle();
                                        xml.close();
                                    } catch (Throwable th) {
                                        typedArrayObtainAttributes.recycle();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                if (xml != null) {
                                    try {
                                        xml.close();
                                    } catch (Throwable th3) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    }
                                }
                                throw th2;
                            }
                        } while (next != 1);
                        throw new XmlPullParserException(AnonymousClass000.A00(52));
                    } catch (Resources.NotFoundException unused) {
                    }
                } catch (IOException | XmlPullParserException e) {
                    try {
                        resourceName = resources.getResourceName(i);
                    } catch (Resources.NotFoundException unused2) {
                        resourceName = "not-found";
                    }
                    C18960nH.A0J("DrawableParserBase", String.format(Locale.US, "Could not parse ReDrawable (id=%x, name=%s)", Integer.valueOf(i), resourceName), e);
                }
            }
        }
        if (c70433Ky == null) {
            return null;
        }
        String str2 = c70433Ky.A01;
        if (str2 == null) {
            str2 = c70433Ky.A00;
        }
        C70433Ky.A02.Cmm(c70433Ky);
        return str2;
    }

    public C480929v() {
        Context contextA00;
        this.A01 = TriState.UNSET;
        if (FbInjector.A02 == null) {
            contextA00 = FbInjector.A00();
        } else {
            contextA00 = FbInjector.A02;
        }
        this.A02 = contextA00;
        this.A04 = new C271818c(65663);
        this.A03 = new C271818c(147600);
    }
}
