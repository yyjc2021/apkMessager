package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.RaS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55111RaS implements InterfaceC55776RpC {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    @Override // p000X.InterfaceC55776RpC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RJO BUO(C52797PtX c52797PtX) throws NumberFormatException {
        QZ0 qz0;
        int i;
        int i2;
        String strTrim;
        System.currentTimeMillis();
        QON qon = c52797PtX.A06;
        C52417Pmy c52417Pmy = new C52417Pmy();
        c52417Pmy.A00 = qon;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (qon != null) {
            C53567QOj c53567QOj = qon.A05;
            if (c53567QOj == null) {
                Qm5 qm5 = qon.A02;
                int length = qm5.A00.length / 2;
                boolean z = true;
                String str = null;
                boolean z2 = false;
                boolean z3 = false;
                int iA00 = -1;
                int iA002 = -1;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                int iA003 = -1;
                int iA004 = -1;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                while (i < length) {
                    String[] strArr = qm5.A00;
                    int i3 = i * 2;
                    String str2 = strArr[i3];
                    String str3 = strArr[i3 + 1];
                    if (str2.equalsIgnoreCase(C18M.A00(130))) {
                        if (str == null) {
                            str = str3;
                        }
                        i2 = 0;
                        while (i2 < str3.length()) {
                            int i4 = i2;
                            C111865Md c111865Md = AbstractC53965Qk1.A00;
                            while (i4 < str3.length() && "=,;".indexOf(str3.charAt(i4)) == -1) {
                                i4++;
                            }
                            String strTrim2 = str3.substring(i2, i4).trim();
                            int length2 = str3.length();
                            if (i4 == length2 || str3.charAt(i4) == ',' || str3.charAt(i4) == ';') {
                                i2 = i4 + 1;
                                strTrim = null;
                            } else {
                                i2 = i4 + 1;
                                while (i2 < length2) {
                                    char cCharAt = str3.charAt(i2);
                                    if (cCharAt != ' ' && cCharAt != '\t') {
                                        break;
                                    }
                                    i2++;
                                }
                                int i5 = i2;
                                if (i2 >= length2 || str3.charAt(i2) != '\"') {
                                    while (i2 < length2 && ",;".indexOf(str3.charAt(i2)) == -1) {
                                        i2++;
                                    }
                                    strTrim = str3.substring(i5, i2).trim();
                                } else {
                                    int i6 = i2 + 1;
                                    int i7 = i6;
                                    while (i7 < length2 && "\"".indexOf(str3.charAt(i7)) == -1) {
                                        i7++;
                                    }
                                    strTrim = str3.substring(i6, i7);
                                    i2 = i7 + 1;
                                }
                            }
                            if ("no-cache".equalsIgnoreCase(strTrim2)) {
                                z2 = true;
                            } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                                z3 = true;
                            } else if ("max-age".equalsIgnoreCase(strTrim2)) {
                                iA00 = AbstractC53965Qk1.A00(strTrim, -1);
                            } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                                iA002 = AbstractC53965Qk1.A00(strTrim, -1);
                            } else if ("private".equalsIgnoreCase(strTrim2)) {
                                z4 = true;
                            } else if ("public".equalsIgnoreCase(strTrim2)) {
                                z5 = true;
                            } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                                z6 = true;
                            } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                                iA003 = AbstractC53965Qk1.A00(strTrim, Integer.MAX_VALUE);
                            } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                                iA004 = AbstractC53965Qk1.A00(strTrim, -1);
                            } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                                z7 = true;
                            } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                                z8 = true;
                            } else if ("immutable".equalsIgnoreCase(strTrim2)) {
                                z9 = true;
                            }
                        }
                    } else {
                        i = str2.equalsIgnoreCase("Pragma") ? 0 : i + 1;
                    }
                    z = false;
                    i2 = 0;
                    while (i2 < str3.length()) {
                    }
                }
                if (!z) {
                    str = null;
                }
                c53567QOj = new C53567QOj();
                c53567QOj.A09 = z2;
                c53567QOj.A0A = z3;
                c53567QOj.A00 = iA00;
                c53567QOj.A03 = iA002;
                c53567QOj.A06 = z4;
                c53567QOj.A07 = z5;
                c53567QOj.A08 = z6;
                c53567QOj.A01 = iA003;
                c53567QOj.A02 = iA004;
                c53567QOj.A0C = z7;
                c53567QOj.A0B = z8;
                c53567QOj.A05 = z9;
                c53567QOj.A04 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                qon.A05 = c53567QOj;
            }
            if (c53567QOj.A0C) {
                c52417Pmy = new C52417Pmy();
                c52417Pmy.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        QON qon2 = c52417Pmy.A00;
        if (qon2 == null) {
            qz0 = new QZ0();
            qz0.A07 = qon;
            qz0.A06 = PhG.HTTP_1_1;
            qz0.A00 = 504;
            qz0.A03 = "Unsatisfiable Request (only-if-cached)";
            qz0.A0B = AbstractC54088QoN.A06;
            qz0.A02 = -1L;
            qz0.A01 = System.currentTimeMillis();
        } else {
            RJO rjoA00 = c52797PtX.A00(qon2, c52797PtX.A07, c52797PtX.A08);
            qz0 = new QZ0(rjoA00);
            qz0.A08 = null;
            if (rjoA00.A0B != null) {
                QZ0 qz02 = new QZ0(rjoA00);
                qz02.A0B = null;
                rjoA00 = qz02.A00();
            }
            if (rjoA00.A0B != null) {
                throw AbstractC10760Rg.A04("networkResponse", ".body != null");
            }
            if (rjoA00.A09 != null) {
                throw AbstractC10760Rg.A04("networkResponse", ".networkResponse != null");
            }
            if (rjoA00.A08 != null) {
                throw AbstractC10760Rg.A04("networkResponse", ".cacheResponse != null");
            }
            if (rjoA00.A0A != null) {
                throw AbstractC10760Rg.A04("networkResponse", ".priorResponse != null");
            }
            qz0.A09 = rjoA00;
        }
        return qz0.A00();
    }
}
