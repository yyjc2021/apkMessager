package p000X;

import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QRe */
/* loaded from: classes10.dex */
public final class C53604QRe {
    public String A01;
    public String A04;
    public String A05;
    public List A06;
    public final List A07;
    public String A03 = "";
    public String A02 = "";
    public int A00 = -1;

    public C53604QRe() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A07 = arrayListA0t;
        arrayListA0t.add("");
    }

    public C54056QnG A00() {
        String str = this.A05;
        if (str == null) {
            throw AnonymousClass001.A0P("scheme == null");
        }
        if (this.A04 == null) {
            throw AnonymousClass001.A0P("host == null");
        }
        C54056QnG c54056QnG = new C54056QnG();
        c54056QnG.A04 = str;
        String str2 = this.A03;
        c54056QnG.A06 = C54056QnG.A01(str2, 0, str2.length(), false);
        String str3 = this.A02;
        c54056QnG.A03 = C54056QnG.A01(str3, 0, str3.length(), false);
        c54056QnG.A02 = this.A04;
        int iA00 = this.A00;
        if (iA00 == -1) {
            iA00 = C54056QnG.A00(this.A05);
        }
        c54056QnG.A00 = iA00;
        c54056QnG.A07 = C54056QnG.A04(this.A07, false);
        List list = this.A06;
        c54056QnG.A08 = list != null ? C54056QnG.A04(list, true) : null;
        String str4 = this.A01;
        c54056QnG.A01 = str4 != null ? C54056QnG.A01(str4, 0, str4.length(), false) : null;
        c54056QnG.A05 = toString();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54056QnG;
    }

    public void A01(String str) {
        this.A06 = str != null ? C54056QnG.A03(C54056QnG.A02(str, " \"'<>#", 0, str.length(), true, false, true, true)) : null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:485:0x00a6, code lost:
    
        if (r9 <= 'z') goto L522;
     */
    /* JADX WARN: Removed duplicated region for block: B:507:0x005a A[EDGE_INSN: B:507:0x005a->B:315:0x005a BREAK  A[LOOP:2: B:335:0x00a6->B:516:0x00a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:339:0x00b0 -> B:314:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(String str, C54056QnG c54056QnG) {
        int i;
        int i2;
        char cCharAt;
        List list;
        int length = str.length();
        int iA01 = 0;
        byte[] bArr = AbstractC54088QoN.A07;
        while (true) {
            if (iA01 >= length) {
                iA01 = length;
                break;
            }
            char cCharAt2 = str.charAt(iA01);
            if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\f' && cCharAt2 != '\r' && cCharAt2 != ' ') {
                break;
            } else {
                iA01++;
            }
        }
        int i3 = iA01;
        while (true) {
            length--;
            if (length < iA01) {
                i = iA01;
                break;
            }
            char cCharAt3 = str.charAt(length);
            if (cCharAt3 != '\t' && cCharAt3 != '\n' && cCharAt3 != '\f' && cCharAt3 != '\r' && cCharAt3 != ' ') {
                i = length + 1;
                break;
            }
        }
        if (i - iA01 < 2) {
            i3 = -1;
        } else {
            char cCharAt4 = str.charAt(iA01);
            if (cCharAt4 < 'a') {
                if (cCharAt4 >= 'A') {
                    if (cCharAt4 <= 'Z') {
                        while (true) {
                            i3++;
                            if (i3 >= i) {
                                break;
                            }
                            cCharAt4 = str.charAt(i3);
                            if (cCharAt4 >= 'a') {
                                if (cCharAt4 <= 'z') {
                                    break;
                                }
                            } else {
                                if (cCharAt4 >= 'A') {
                                    break;
                                }
                                if (cCharAt4 < '0') {
                                    if (cCharAt4 != '+' && cCharAt4 != '-' && cCharAt4 != '.') {
                                        break;
                                    }
                                } else if (cCharAt4 > '9') {
                                    if (cCharAt4 != ':') {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (cCharAt4 <= 'z') {
            }
            i3 = -1;
        }
        if (i3 != -1) {
            int i4 = iA01;
            if (str.regionMatches(true, i4, "https:", 0, 6)) {
                this.A05 = "https";
                iA01 += 6;
            } else {
                if (!str.regionMatches(true, i4, "http:", 0, 5)) {
                    throw C18O.A0S("Expected URL scheme 'http' or 'https' but was '", str.substring(0, i3), "'");
                }
                this.A05 = "http";
                iA01 += 5;
            }
        } else {
            if (c54056QnG == null) {
                throw AnonymousClass001.A0L("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            this.A05 = c54056QnG.A04;
        }
        int i5 = 0;
        for (int i6 = iA01; i6 < i; i6++) {
            char cCharAt5 = str.charAt(i6);
            if (cCharAt5 != '\\' && cCharAt5 != '/') {
                break;
            }
            i5++;
        }
        if (i5 >= 2 || c54056QnG == null || !c54056QnG.A04.equals(this.A05)) {
            int i7 = iA01 + i5;
            boolean z = false;
            boolean z2 = false;
            while (true) {
                iA01 = AbstractC54088QoN.A01(str, "@/\\?#", i7, i);
                if (iA01 == i || (cCharAt = str.charAt(iA01)) == '\uffff' || cCharAt == '#' || cCharAt == '/' || cCharAt == '\\' || cCharAt == '?') {
                    break;
                }
                if (cCharAt == '@') {
                    if (z) {
                        this.A02 = AbstractC10760Rg.A0k(this.A02, "%40", C54056QnG.A02(str, " \"':;<=>@[]^`{}|/\\?#", i7, iA01, true, false, false, true));
                    } else {
                        int i8 = i7;
                        while (true) {
                            if (i8 >= iA01) {
                                i8 = iA01;
                                break;
                            } else if (str.charAt(i8) == ':') {
                                break;
                            } else {
                                i8++;
                            }
                        }
                        String strA02 = C54056QnG.A02(str, " \"':;<=>@[]^`{}|/\\?#", i7, i8, true, false, false, true);
                        if (z2) {
                            strA02 = AbstractC10760Rg.A0k(this.A03, "%40", strA02);
                        }
                        this.A03 = strA02;
                        if (i8 != iA01) {
                            this.A02 = C54056QnG.A02(str, " \"':;<=>@[]^`{}|/\\?#", i8 + 1, iA01, true, false, false, true);
                            z = true;
                        }
                        z2 = true;
                    }
                    i7 = iA01 + 1;
                }
            }
            int i9 = i7;
            while (true) {
                if (i9 >= iA01) {
                    i9 = iA01;
                    break;
                }
                char cCharAt6 = str.charAt(i9);
                if (cCharAt6 == ':') {
                    break;
                }
                if (cCharAt6 == '[') {
                    do {
                        i9++;
                        if (i9 < iA01) {
                        }
                    } while (str.charAt(i9) != ']');
                }
                i9++;
            }
            int i10 = i9 + 1;
            this.A04 = AbstractC54088QoN.A03(C54056QnG.A01(str, i7, i9, false));
            if (i10 < iA01) {
                try {
                    i2 = Integer.parseInt(C54056QnG.A02(str, "", i10, iA01, false, false, false, true));
                } catch (NumberFormatException unused) {
                }
                if (i2 <= 0 || i2 > 65535) {
                    i2 = -1;
                }
                this.A00 = i2;
                if (i2 == -1) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Invalid URL port: \"", str.substring(i10, iA01), '\"'));
                }
            } else {
                this.A00 = C54056QnG.A00(this.A05);
            }
            if (this.A04 == null) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Invalid URL host: \"", str.substring(i7, i9), '\"'));
            }
        } else {
            this.A03 = c54056QnG.A09();
            this.A02 = c54056QnG.A06();
            this.A04 = c54056QnG.A02;
            this.A00 = c54056QnG.A00;
            List list2 = this.A07;
            list2.clear();
            list2.addAll(c54056QnG.A0C());
            if (iA01 == i || str.charAt(iA01) == '#') {
                A01(c54056QnG.A08());
            }
        }
        int iA012 = AbstractC54088QoN.A01(str, "?#", iA01, i);
        if (iA01 != iA012) {
            char cCharAt7 = str.charAt(iA01);
            if (cCharAt7 == '/' || cCharAt7 == '\\') {
                list = this.A07;
                list.clear();
                list.add("");
                iA01++;
            } else {
                list = this.A07;
                list.set(AbstractC22353AkE.A05(list, 1), "");
            }
            while (true) {
                int i11 = iA01;
                if (iA01 >= iA012) {
                    break;
                }
                iA01 = AbstractC54088QoN.A01(str, "/\\", iA01, iA012);
                boolean zA1W = AbstractC22357AkI.A1W(iA01, iA012);
                String strA022 = C54056QnG.A02(str, " \"<>^`{}|/\\?#", i11, iA01, true, false, false, true);
                if (!strA022.equals(".") && !strA022.equalsIgnoreCase("%2e")) {
                    if (!strA022.equals("..") && !strA022.equalsIgnoreCase("%2e.") && !strA022.equalsIgnoreCase(".%2e") && !strA022.equalsIgnoreCase("%2e%2e")) {
                        if (((String) AbstractC50864Ofz.A0y(list)).isEmpty()) {
                            list.set(AnonymousClass001.A05(list), strA022);
                        } else {
                            list.add(strA022);
                        }
                        if (zA1W) {
                            list.add("");
                        }
                    } else if (!((String) list.remove(AnonymousClass001.A05(list))).isEmpty() || list.isEmpty()) {
                        list.add("");
                    } else {
                        list.set(AnonymousClass001.A05(list), "");
                    }
                }
                if (zA1W) {
                    iA01++;
                }
            }
        }
        if (iA012 < i && str.charAt(iA012) == '?') {
            int i12 = iA012;
            while (true) {
                if (i12 >= i) {
                    i12 = i;
                    break;
                } else if (str.charAt(i12) == '#') {
                    break;
                } else {
                    i12++;
                }
            }
            this.A06 = C54056QnG.A03(C54056QnG.A02(str, " \"'<>#", iA012 + 1, i12, true, false, true, true));
            iA012 = i12;
        }
        if (iA012 >= i || str.charAt(iA012) != '#') {
            return;
        }
        this.A01 = C54056QnG.A02(str, "", iA012 + 1, i, true, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0060 A[PHI: r1
      0x0060: PHI (r1v9 int) = (r1v3 int), (r1v10 int) binds: [B:80:0x007e, B:75:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x006f A[LOOP:0: B:78:0x006d->B:79:0x006f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        int size;
        int i;
        List list;
        String str2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str3 = this.A05;
        if (str3 != null) {
            sbA0k.append(str3);
            str = "://";
        } else {
            str = "//";
        }
        sbA0k.append(str);
        String str4 = this.A03;
        if (!str4.isEmpty() || !this.A02.isEmpty()) {
            sbA0k.append(str4);
            String str5 = this.A02;
            if (!str5.isEmpty()) {
                sbA0k.append(':');
                sbA0k.append(str5);
            }
            sbA0k.append('@');
        }
        String str6 = this.A04;
        if (str6 != null) {
            if (str6.indexOf(58) != -1) {
                sbA0k.append('[');
                sbA0k.append(str6);
                sbA0k.append(']');
            } else {
                sbA0k.append(str6);
            }
        }
        int iA00 = this.A00;
        if (iA00 != -1) {
            if (str3 == null) {
                sbA0k.append(':');
                sbA0k.append(iA00);
            }
            List list2 = this.A07;
            size = list2.size();
            while (i < size) {
            }
            list = this.A06;
            if (list != null) {
            }
            str2 = this.A01;
            if (str2 != null) {
            }
            return sbA0k.toString();
        }
        if (str3 != null) {
            iA00 = C54056QnG.A00(str3);
        }
        List list22 = this.A07;
        size = list22.size();
        for (i = 0; i < size; i++) {
            sbA0k.append('/');
            sbA0k.append(C18N.A0w(list22, i));
        }
        list = this.A06;
        if (list != null) {
            sbA0k.append('?');
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2 += 2) {
                String strA0w = C18N.A0w(list, i2);
                String strA0w2 = C18N.A0w(list, i2 + 1);
                if (i2 > 0) {
                    sbA0k.append('&');
                }
                sbA0k.append(strA0w);
                if (strA0w2 != null) {
                    sbA0k.append('=');
                    sbA0k.append(strA0w2);
                }
            }
        }
        str2 = this.A01;
        if (str2 != null) {
            sbA0k.append('#');
            sbA0k.append(str2);
        }
        return sbA0k.toString();
        if (iA00 != C54056QnG.A00(str3)) {
        }
        List list222 = this.A07;
        size = list222.size();
        while (i < size) {
        }
        list = this.A06;
        if (list != null) {
        }
        str2 = this.A01;
        if (str2 != null) {
        }
        return sbA0k.toString();
    }
}
