package p000X;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.mapbox.mapboxsdk.C0424R;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.R0v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54326R0v implements InterfaceC55784RpY {
    public final C6OJ A00 = AbstractC50863Ofy.A0Q();
    public final C54012Qln A01 = new C54012Qln();

    /* JADX WARN: Code restructure failed: missing block: B:273:0x010e, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // p000X.InterfaceC55784RpY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CgT(InterfaceC56100Rvq interfaceC56100Rvq, C53427QGw c53427QGw, byte[] bArr, int i, int i2) throws C152217Ae {
        char c;
        int i3;
        C52523Poq c52523PoqA01;
        C6OJ c6oj = this.A00;
        AbstractC50866Og1.A1E(c6oj, bArr, i2, i);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            int i4 = c6oj.A01;
            Charset charset = StandardCharsets.UTF_8;
            String strA0P = c6oj.A0P(charset);
            if (strA0P == null || !strA0P.startsWith("WEBVTT")) {
                c6oj.A0X(i4);
                throw C152217Ae.A00(AbstractC10760Rg.A0Z("Expected WEBVTT. Got ", c6oj.A0P(charset)));
            }
            while (!TextUtils.isEmpty(c6oj.A0P(charset))) {
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            while (true) {
                int i5 = c6oj.A01;
                String strA0P2 = c6oj.A0P(charset);
                if (strA0P2 == null) {
                    c = 0;
                } else if ("STYLE".equals(strA0P2)) {
                    c = 2;
                } else {
                    boolean zStartsWith = strA0P2.startsWith("NOTE");
                    c = 3;
                    if (zStartsWith) {
                        c = 1;
                    }
                }
                c6oj.A0X(i5);
                if (c == 0) {
                    C54319R0n c54319R0n = new C54319R0n();
                    c54319R0n.A00 = AbstractC50864Ofz.A1G(arrayListA0t2);
                    c54319R0n.A01 = new long[arrayListA0t2.size() * 2];
                    for (int i6 = 0; i6 < arrayListA0t2.size(); i6++) {
                        C52523Poq c52523Poq = (C52523Poq) arrayListA0t2.get(i6);
                        int i7 = i6 * 2;
                        long[] jArr = c54319R0n.A01;
                        jArr[i7] = c52523Poq.A01;
                        jArr[i7 + 1] = c52523Poq.A00;
                    }
                    long[] jArr2 = c54319R0n.A01;
                    long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
                    c54319R0n.A02 = jArrCopyOf;
                    Arrays.sort(jArrCopyOf);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC52903PvR.A00(interfaceC56100Rvq, c54319R0n, c53427QGw);
                    return;
                }
                if (c == 1) {
                    while (!TextUtils.isEmpty(c6oj.A0P(charset))) {
                    }
                } else if (c != 2) {
                    String strA0P3 = c6oj.A0P(charset);
                    if (strA0P3 != null) {
                        Pattern pattern = AbstractC54029QmZ.A02;
                        Matcher matcher = pattern.matcher(strA0P3);
                        if (matcher.matches()) {
                            c52523PoqA01 = AbstractC54029QmZ.A01(c6oj, null, arrayListA0t, matcher);
                        } else {
                            String strA0P4 = c6oj.A0P(charset);
                            if (strA0P4 != null) {
                                Matcher matcher2 = pattern.matcher(strA0P4);
                                if (matcher2.matches()) {
                                    c52523PoqA01 = AbstractC54029QmZ.A01(c6oj, strA0P3.trim(), arrayListA0t, matcher2);
                                }
                            }
                        }
                        if (c52523PoqA01 != null) {
                            arrayListA0t2.add(c52523PoqA01);
                        }
                    }
                } else {
                    if (!arrayListA0t2.isEmpty()) {
                        throw AnonymousClass001.A0L("A style block was found after the first cue.");
                    }
                    c6oj.A0P(charset);
                    C54012Qln c54012Qln = this.A01;
                    StringBuilder sb = c54012Qln.A01;
                    sb.setLength(0);
                    int i8 = c6oj.A01;
                    while (!TextUtils.isEmpty(c6oj.A0P(charset))) {
                    }
                    C6OJ c6oj2 = c54012Qln.A00;
                    c6oj2.A0Z(c6oj.A02, c6oj.A01);
                    c6oj2.A0X(i8);
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    while (true) {
                        C54012Qln.A02(c6oj2);
                        String strTrim = null;
                        if (c6oj2.A05() >= 5 && "::cue".equals(c6oj2.A0Q(charset, 5))) {
                            int i9 = c6oj2.A01;
                            String strA01 = C54012Qln.A01(c6oj2, sb);
                            if (strA01 != null) {
                                if ("{".equals(strA01)) {
                                    c6oj2.A0X(i9);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strA01)) {
                                        int i10 = c6oj2.A01;
                                        int i11 = c6oj2.A00;
                                        boolean zA1P = false;
                                        while (i10 < i11 && !zA1P) {
                                            zA1P = AnonymousClass001.A1P((char) c6oj2.A02[i10], 41);
                                            i10++;
                                        }
                                        strTrim = c6oj2.A0Q(charset, (i10 - 1) - i10).trim();
                                    }
                                    if (!")".equals(C54012Qln.A01(c6oj2, sb)) || strTrim == null) {
                                    }
                                }
                                if ("{".equals(C54012Qln.A01(c6oj2, sb))) {
                                    QL3 ql3 = new QL3();
                                    if (!strTrim.isEmpty()) {
                                        int iIndexOf = strTrim.indexOf(91);
                                        if (iIndexOf != -1) {
                                            Matcher matcher3 = C54012Qln.A03.matcher(strTrim.substring(iIndexOf));
                                            if (matcher3.matches()) {
                                                ql3.A0B = AbstractC50863Ofy.A0w(matcher3, 1);
                                            }
                                            strTrim = strTrim.substring(0, iIndexOf);
                                        }
                                        String[] strArrSplit = strTrim.split("\\.", -1);
                                        String str = strArrSplit[0];
                                        int iIndexOf2 = str.indexOf(35);
                                        if (iIndexOf2 != -1) {
                                            ql3.A0A = str.substring(0, iIndexOf2);
                                            ql3.A09 = AnonymousClass001.A0W(iIndexOf2, str);
                                        } else {
                                            ql3.A0A = str;
                                        }
                                        int length = strArrSplit.length;
                                        if (length > 1) {
                                            AbstractC116205dI.A05(length <= length);
                                            ql3.A0C = AnonymousClass001.A0y(Arrays.copyOfRange(strArrSplit, 1, length));
                                        }
                                    }
                                    String strA012 = null;
                                    boolean z = false;
                                    while (!z) {
                                        int i12 = c6oj2.A01;
                                        strA012 = C54012Qln.A01(c6oj2, sb);
                                        if (strA012 == null || "}".equals(strA012)) {
                                            z = true;
                                        } else {
                                            z = false;
                                            c6oj2.A0X(i12);
                                            C54012Qln.A02(c6oj2);
                                            String strA00 = C54012Qln.A00(c6oj2, sb);
                                            if (!strA00.isEmpty() && ":".equals(C54012Qln.A01(c6oj2, sb))) {
                                                C54012Qln.A02(c6oj2);
                                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                                while (true) {
                                                    i3 = c6oj2.A01;
                                                    String strA013 = C54012Qln.A01(c6oj2, sb);
                                                    if (strA013 == null) {
                                                        break;
                                                    } else if (!"}".equals(strA013) && !";".equals(strA013)) {
                                                        sbA0k.append(strA013);
                                                    }
                                                }
                                                c6oj2.A0X(i3);
                                                String string = sbA0k.toString();
                                                if (string != null && !string.isEmpty()) {
                                                    int i13 = c6oj2.A01;
                                                    String strA014 = C54012Qln.A01(c6oj2, sb);
                                                    if (!";".equals(strA014)) {
                                                        if ("}".equals(strA014)) {
                                                            c6oj2.A0X(i13);
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                    if ("color".equals(strA00)) {
                                                        ql3.A03 = QVP.A00(string, true);
                                                        ql3.A0F = true;
                                                    } else if ("background-color".equals(strA00)) {
                                                        ql3.A01 = QVP.A00(string, true);
                                                        ql3.A0E = true;
                                                    } else {
                                                        boolean z2 = true;
                                                        if ("ruby-position".equals(strA00)) {
                                                            if ("over".equals(string)) {
                                                                ql3.A06 = 1;
                                                            } else if ("under".equals(string)) {
                                                                ql3.A06 = 2;
                                                            }
                                                        } else if ("text-combine-upright".equals(strA00)) {
                                                            if (!"all".equals(string) && !string.startsWith("digits")) {
                                                                z2 = false;
                                                            }
                                                            ql3.A0D = z2;
                                                        } else if ("text-decoration".equals(strA00)) {
                                                            if ("underline".equals(string)) {
                                                                ql3.A07 = 1;
                                                            }
                                                        } else if ("font-family".equals(strA00)) {
                                                            ql3.A08 = Ascii.toLowerCase(string);
                                                        } else if ("font-weight".equals(strA00)) {
                                                            if ("bold".equals(string)) {
                                                                ql3.A02 = 1;
                                                            }
                                                        } else if ("font-style".equals(strA00)) {
                                                            if ("italic".equals(string)) {
                                                                ql3.A05 = 1;
                                                            }
                                                        } else if ("font-size".equals(strA00)) {
                                                            Matcher matcher4 = C54012Qln.A02.matcher(Ascii.toLowerCase(string));
                                                            if (matcher4.matches()) {
                                                                int i14 = 2;
                                                                String strA0w = AbstractC50863Ofy.A0w(matcher4, 2);
                                                                switch (strA0w.hashCode()) {
                                                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                                                        if (strA0w.equals("%")) {
                                                                            i14 = 3;
                                                                            ql3.A04 = i14;
                                                                            ql3.A00 = AbstractC50866Og1.A03(matcher4, 1);
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case 3240:
                                                                        if (!strA0w.equals("em")) {
                                                                            break;
                                                                        }
                                                                        ql3.A04 = i14;
                                                                        ql3.A00 = AbstractC50866Og1.A03(matcher4, 1);
                                                                        break;
                                                                    case 3592:
                                                                        if (strA0w.equals("px")) {
                                                                            ql3.A04 = 1;
                                                                            ql3.A00 = AbstractC50866Og1.A03(matcher4, 1);
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                }
                                                            } else {
                                                                AbstractC116545dq.A04("WebvttCssParser", AbstractC10760Rg.A0k("Invalid font-size: '", string, "'."));
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if ("}".equals(strA012)) {
                                        arrayListA0t3.add(ql3);
                                    }
                                }
                            }
                        }
                    }
                    arrayListA0t.addAll(arrayListA0t3);
                }
            }
            throw AbstractC50863Ofy.A0g();
        } catch (C152217Ae e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // p000X.InterfaceC55784RpY
    public /* synthetic */ InterfaceC55899Rs1 CgY(byte[] bArr, int i, int i2) {
        throw C0RU.createAndThrow();
    }
}
