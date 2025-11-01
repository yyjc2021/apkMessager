package p000X;

import androidx.media3.common.util.Util;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.6OH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OH implements InterfaceC164687mb, InterfaceC164077lX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A05;
    public int A06;
    public int A07;
    public long A09;
    public C6OJ A0A;
    public boolean A0D;
    public long[][] A0F;
    public long A0G;
    public boolean A0H;
    public final InterfaceC56081RvW A0N = InterfaceC56081RvW.A00;
    public ImmutableList A0C = ImmutableList.m410of();
    public int A04 = 0;
    public final C6OI A0M = new Object() { // from class: X.6OI
        public final List A00 = new ArrayList();
        public static final Splitter A02 = Splitter.m408on(':');
        public static final Splitter A01 = Splitter.m408on('*');
    };
    public final List A0P = new ArrayList();
    public final C6OJ A0I = new C6OJ(16);
    public final ArrayDeque A0O = new ArrayDeque();
    public final C6OJ A0K = new C6OJ(C6OK.A02);
    public final C6OJ A0J = new C6OJ(6);
    public final C6OJ A0L = new C6OJ();
    public int A08 = -1;
    public C7B7 A0B = C7B7.A00;
    public C6OM[] A0E = new C6OM[0];

    /* JADX WARN: Type inference failed for: r0v2, types: [X.6OI] */
    @Deprecated
    public C6OH() {
    }

    public static int A00(C6OJ c6oj) {
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385) {
            c6oj.A0Y(8);
            int i = iA06 - 16;
            if (i == 1) {
                return c6oj.A0B();
            }
            if (i == 2) {
                return c6oj.A0G();
            }
            if (i == 3) {
                return c6oj.A0D();
            }
            if (i == 4 && (c6oj.A02[c6oj.A01] & 255 & 128) == 0) {
                return c6oj.A0E();
            }
        }
        AbstractC116545dq.A04("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static C51480Ou1 A01(C6OJ c6oj) {
        String strA0V;
        String str;
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385) {
            int iA062 = c6oj.A06();
            byte[] bArr = Ok1.A00;
            int i = iA062 & 16777215;
            if (i == 13) {
                str = "image/jpeg";
            } else if (i == 14) {
                str = "image/png";
            } else {
                strA0V = AbstractC10760Rg.A0V("Unrecognized cover art flags: ", i);
            }
            c6oj.A0Y(4);
            int i2 = iA06 - 16;
            byte[] bArr2 = new byte[i2];
            c6oj.A0a(bArr2, 0, i2);
            C51480Ou1 c51480Ou1 = new C51480Ou1("APIC");
            c51480Ou1.A02 = str;
            c51480Ou1.A01 = null;
            c51480Ou1.A00 = 3;
            c51480Ou1.A03 = bArr2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c51480Ou1;
        }
        strA0V = "Failed to parse cover art attribute";
        AbstractC116545dq.A04("MetadataUtil", strA0V);
        return null;
    }

    public static AbstractC51147Okx A02(C6OJ c6oj, String str, int i, boolean z, boolean z2) {
        int iA00 = A00(c6oj);
        if (z2) {
            iA00 = Math.min(1, iA00);
        }
        if (iA00 >= 0) {
            return z ? new C51148Oky(str, null, ImmutableList.m411of((Object) Integer.toString(iA00))) : new C51482Ou3("und", str, Integer.toString(iA00));
        }
        AbstractC116545dq.A04("MetadataUtil", AbstractC10760Rg.A0Z(AbstractC50862Ofx.A00(161), QMJ.A00(i)));
        return null;
    }

    public static C51148Oky A03(C6OJ c6oj, String str, int i) {
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385 && iA06 >= 22) {
            c6oj.A0Y(10);
            int iA0G = c6oj.A0G();
            if (iA0G > 0) {
                String strA0V = AbstractC10760Rg.A0V("", iA0G);
                int iA0G2 = c6oj.A0G();
                if (iA0G2 > 0) {
                    strA0V = AbstractC10760Rg.A0h(strA0V, "/", iA0G2);
                }
                return new C51148Oky(str, null, ImmutableList.m411of((Object) strA0V));
            }
        }
        AbstractC116545dq.A04("MetadataUtil", AbstractC10760Rg.A0Z("Failed to parse index/count attribute: ", QMJ.A00(i)));
        return null;
    }

    public static C51148Oky A04(C6OJ c6oj, String str, int i) {
        int iA06 = c6oj.A06();
        if (c6oj.A06() == 1684108385) {
            c6oj.A0Y(8);
            return new C51148Oky(str, null, ImmutableList.m411of((Object) c6oj.A0O(iA06 - 16)));
        }
        AbstractC116545dq.A04("MetadataUtil", AbstractC10760Rg.A0Z("Failed to parse text attribute: ", QMJ.A00(i)));
        return null;
    }

    private void A05(long j) throws NumberFormatException {
        while (true) {
            ArrayDeque arrayDeque = this.A0O;
            if (arrayDeque.isEmpty() || ((C51421Ot3) arrayDeque.peek()).A00 != j) {
                break;
            }
            C51421Ot3 c51421Ot3 = (C51421Ot3) arrayDeque.pop();
            if (((QMJ) c51421Ot3).A00 == 1836019574) {
                A06(c51421Ot3);
                arrayDeque.clear();
                this.A04 = 2;
            } else if (!arrayDeque.isEmpty()) {
                ((C51421Ot3) arrayDeque.peek()).A01.add(c51421Ot3);
            }
        }
        if (this.A04 != 2) {
            this.A04 = 0;
            this.A00 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:399:0x0473, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0548 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0582 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f0  */
    /* JADX WARN: Type inference failed for: r5v10, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v11, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v12, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v13, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v14, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v20, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v21, types: [X.Okx] */
    /* JADX WARN: Type inference failed for: r5v22, types: [X.Okx] */
    /* JADX WARN: Type inference failed for: r5v23, types: [X.Ou1] */
    /* JADX WARN: Type inference failed for: r5v24, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v25, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v26, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v27, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v28, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v29, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v30, types: [X.Okx] */
    /* JADX WARN: Type inference failed for: r5v31, types: [X.Okx] */
    /* JADX WARN: Type inference failed for: r5v32, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v33, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35, types: [X.Okx, X.Ou0] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.Ou3] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.Oky] */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.Oky] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A06(C51421Ot3 c51421Ot3) throws NumberFormatException {
        C6OY c6oy;
        C6OY c6oy2;
        int i;
        int i2;
        String str;
        Matcher matcher;
        boolean z;
        C6OY c6oy3;
        int iA0C;
        ?? c51482Ou3;
        int i3;
        byte b;
        C51421Ot3 c51421Ot3A00 = c51421Ot3.A00(1835365473);
        if (c51421Ot3A00 != null) {
            byte[] bArr = Ok1.A00;
            C51420Ot2 c51420Ot2A01 = c51421Ot3A00.A01(1751411826);
            C51420Ot2 c51420Ot2A012 = c51421Ot3A00.A01(1801812339);
            C51420Ot2 c51420Ot2A013 = c51421Ot3A00.A01(1768715124);
            c6oy = null;
            if (c51420Ot2A01 != null && c51420Ot2A012 != null && c51420Ot2A013 != null) {
                C6OJ c6oj = c51420Ot2A01.A00;
                c6oj.A0X(16);
                if (c6oj.A06() == 1835299937) {
                    C6OJ c6oj2 = c51420Ot2A012.A00;
                    c6oj2.A0X(12);
                    int iA06 = c6oj2.A06();
                    String[] strArr = new String[iA06];
                    for (int i4 = 0; i4 < iA06; i4++) {
                        int iA062 = c6oj2.A06();
                        c6oj2.A0Y(4);
                        strArr[i4] = c6oj2.A0Q(StandardCharsets.UTF_8, iA062 - 8);
                    }
                    C6OJ c6oj3 = c51420Ot2A013.A00;
                    c6oj3.A0X(8);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (c6oj3.A05() > 8) {
                        int i5 = c6oj3.A01;
                        int iA063 = c6oj3.A06();
                        int iA064 = c6oj3.A06() - 1;
                        if (iA064 < 0 || iA064 >= iA06) {
                            AbstractC116545dq.A04("BoxParsers", AbstractC10760Rg.A0V("Skipped metadata with unknown key index: ", iA064));
                        } else {
                            String str2 = strArr[iA064];
                            int i6 = i5 + iA063;
                            while (true) {
                                int i7 = c6oj3.A01;
                                if (i7 < i6) {
                                    int iA065 = c6oj3.A06();
                                    if (c6oj3.A06() == 1684108385) {
                                        int iA066 = c6oj3.A06();
                                        int iA067 = c6oj3.A06();
                                        int i8 = iA065 - 16;
                                        byte[] bArr2 = new byte[i8];
                                        c6oj3.A0a(bArr2, 0, i8);
                                        C158267bY c158267bY = new C158267bY();
                                        int i9 = 4;
                                        boolean z2 = false;
                                        switch (str2.hashCode()) {
                                            case -1949883051:
                                                if (str2.equals("com.android.capture.fps")) {
                                                    if (iA066 == 23) {
                                                        if (i8 == i9) {
                                                            z2 = true;
                                                        }
                                                    }
                                                    AbstractC116205dI.A05(z2);
                                                    break;
                                                }
                                                break;
                                            case -269399509:
                                                if (str2.equals(AbstractC50862Ofx.A00(197))) {
                                                    if (iA066 == 75 && i8 == 1 && ((b = bArr2[0]) == 0 || b == 1)) {
                                                    }
                                                    AbstractC116205dI.A05(z2);
                                                    break;
                                                }
                                                break;
                                            case 1011693540:
                                                i3 = 198;
                                                if (str2.equals(AbstractC50862Ofx.A00(i3))) {
                                                    if (iA066 == 78) {
                                                        i9 = 8;
                                                        if (i8 == i9) {
                                                        }
                                                    }
                                                    AbstractC116205dI.A05(z2);
                                                    break;
                                                }
                                                break;
                                            case 1098277265:
                                                i3 = 199;
                                                if (str2.equals(AbstractC50862Ofx.A00(i3))) {
                                                }
                                                break;
                                            case 2002123038:
                                                if (str2.equals(AbstractC50862Ofx.A00(70))) {
                                                    if (iA066 == 0) {
                                                    }
                                                    AbstractC116205dI.A05(z2);
                                                    break;
                                                }
                                                break;
                                        }
                                        c158267bY.A02 = str2;
                                        c158267bY.A03 = bArr2;
                                        c158267bY.A00 = iA067;
                                        c158267bY.A01 = iA066;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0t.add(c158267bY);
                                    } else {
                                        c6oj3.A0X(i7 + iA065);
                                    }
                                }
                            }
                        }
                        c6oj3.A0X(i5 + iA063);
                    }
                    if (!arrayListA0t.isEmpty()) {
                        c6oy = new C6OY(arrayListA0t);
                    }
                }
            }
        } else {
            c6oy = null;
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i10 = 0;
        boolean zA1P = AnonymousClass001.A1P(this.A02, 1);
        C6OX c6ox = new C6OX();
        C51420Ot2 c51420Ot2A014 = c51421Ot3.A01(1969517665);
        if (c51420Ot2A014 != null) {
            byte[] bArr3 = Ok1.A00;
            C6OJ c6oj4 = c51420Ot2A014.A00;
            c6oj4.A0X(8);
            c6oy2 = new C6OY(new InterfaceC164057lV[0]);
            while (c6oj4.A05() >= 8) {
                int i11 = c6oj4.A01;
                int iA068 = c6oj4.A06();
                int iA069 = c6oj4.A06();
                if (iA069 == 1835365473) {
                    c6oj4.A0X(i11);
                    int i12 = i11 + iA068;
                    c6oj4.A0Y(8);
                    int i13 = c6oj4.A01;
                    c6oj4.A0Y(4);
                    if (c6oj4.A06() != 1751411826) {
                        i13 += 4;
                    }
                    while (true) {
                        c6oj4.A0X(i13);
                        int i14 = c6oj4.A01;
                        if (i14 < i12) {
                            int iA0610 = c6oj4.A06();
                            if (c6oj4.A06() == 1768715124) {
                                c6oj4.A0X(i14);
                                int i15 = i14 + iA0610;
                                c6oj4.A0Y(8);
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                while (true) {
                                    int i16 = c6oj4.A01;
                                    if (i16 < i15) {
                                        int iA0611 = i16 + c6oj4.A06();
                                        int iA0612 = c6oj4.A06();
                                        int i17 = (iA0612 >> 24) & 255;
                                        if (i17 == 169 || i17 == 253) {
                                            int i18 = 16777215 & iA0612;
                                            if (i18 == 6516084) {
                                                int iA0613 = c6oj4.A06();
                                                if (c6oj4.A06() == 1684108385) {
                                                    c6oj4.A0Y(8);
                                                    String strA0O = c6oj4.A0O(iA0613 - 16);
                                                    c51482Ou3 = new C51482Ou3("und", strA0O, strA0O);
                                                } else {
                                                    AbstractC116545dq.A04("MetadataUtil", AbstractC10760Rg.A0Z("Failed to parse comment attribute: ", QMJ.A00(iA0612)));
                                                    c51482Ou3 = 0;
                                                }
                                            } else if (i18 == 7233901 || i18 == 7631467) {
                                                c51482Ou3 = A04(c6oj4, "TIT2", iA0612);
                                            } else if (i18 == 6516589 || i18 == 7828084) {
                                                c51482Ou3 = A04(c6oj4, "TCOM", iA0612);
                                            } else if (i18 == 6578553) {
                                                c51482Ou3 = A04(c6oj4, "TDRC", iA0612);
                                            } else if (i18 == 4280916) {
                                                c51482Ou3 = A04(c6oj4, "TPE1", iA0612);
                                            } else if (i18 == 7630703) {
                                                c51482Ou3 = A04(c6oj4, "TSSE", iA0612);
                                            } else if (i18 == 6384738) {
                                                c51482Ou3 = A04(c6oj4, "TALB", iA0612);
                                            } else if (i18 == 7108978) {
                                                c51482Ou3 = A04(c6oj4, "USLT", iA0612);
                                            } else if (i18 == 6776174) {
                                                c51482Ou3 = A04(c6oj4, "TCON", iA0612);
                                            } else if (i18 == 6779504) {
                                                c51482Ou3 = A04(c6oj4, "TIT1", iA0612);
                                            } else {
                                                AbstractC116545dq.A01(AbstractC10760Rg.A0Z("Skipped unknown metadata entry: ", QMJ.A00(iA0612)));
                                                c6oj4.A0X(iA0611);
                                            }
                                            c6oj4.A0X(iA0611);
                                            if (c51482Ou3 == 0) {
                                                arrayListA0t3.add(c51482Ou3);
                                            }
                                        } else {
                                            if (iA0612 == 1735291493) {
                                                try {
                                                    int iA00 = A00(c6oj4) - 1;
                                                    ImmutableList immutableList = AbstractC57779Sv1.A00;
                                                    if (iA00 >= 0) {
                                                        String str3 = iA00 < immutableList.size() ? (String) AbstractC57779Sv1.A00.get(iA00) : null;
                                                        c51482Ou3 = 0;
                                                        if (str3 != null) {
                                                            c51482Ou3 = new C51148Oky("TCON", null, ImmutableList.m411of((Object) str3));
                                                        } else {
                                                            AbstractC116545dq.A04("MetadataUtil", "Failed to parse standard genre code");
                                                        }
                                                    }
                                                } finally {
                                                    c6oj4.A0X(iA0611);
                                                }
                                            } else if (iA0612 == 1684632427) {
                                                c51482Ou3 = A03(c6oj4, "TPOS", iA0612);
                                            } else if (iA0612 == 1953655662) {
                                                c51482Ou3 = A03(c6oj4, "TRCK", iA0612);
                                            } else if (iA0612 == 1953329263) {
                                                c51482Ou3 = A02(c6oj4, "TBPM", iA0612, true, false);
                                            } else if (iA0612 == 1668311404) {
                                                c51482Ou3 = A02(c6oj4, "TCMP", iA0612, true, true);
                                            } else if (iA0612 == 1668249202) {
                                                c51482Ou3 = A01(c6oj4);
                                            } else if (iA0612 == 1631670868) {
                                                c51482Ou3 = A04(c6oj4, "TPE2", iA0612);
                                            } else if (iA0612 == 1936682605) {
                                                c51482Ou3 = A04(c6oj4, "TSOT", iA0612);
                                            } else if (iA0612 == 1936679276) {
                                                c51482Ou3 = A04(c6oj4, "TSOA", iA0612);
                                            } else if (iA0612 == 1936679282) {
                                                c51482Ou3 = A04(c6oj4, "TSOP", iA0612);
                                            } else if (iA0612 == 1936679265) {
                                                c51482Ou3 = A04(c6oj4, "TSO2", iA0612);
                                            } else if (iA0612 == 1936679791) {
                                                c51482Ou3 = A04(c6oj4, "TSOC", iA0612);
                                            } else if (iA0612 == 1920233063) {
                                                c51482Ou3 = A02(c6oj4, "ITUNESADVISORY", iA0612, false, false);
                                            } else if (iA0612 == 1885823344) {
                                                c51482Ou3 = A02(c6oj4, "ITUNESGAPLESS", iA0612, false, true);
                                            } else if (iA0612 == 1936683886) {
                                                c51482Ou3 = A04(c6oj4, "TVSHOWSORT", iA0612);
                                            } else if (iA0612 == 1953919848) {
                                                c51482Ou3 = A04(c6oj4, "TVSHOW", iA0612);
                                            } else if (iA0612 == 757935405) {
                                                c51482Ou3 = 0;
                                                c51482Ou3 = 0;
                                                c51482Ou3 = 0;
                                                String strA0O2 = null;
                                                String strA0O3 = null;
                                                int i19 = -1;
                                                int i20 = -1;
                                                while (true) {
                                                    int i21 = c6oj4.A01;
                                                    if (i21 < iA0611) {
                                                        int iA0614 = c6oj4.A06();
                                                        int iA0615 = c6oj4.A06();
                                                        c6oj4.A0Y(4);
                                                        if (iA0615 == 1835360622) {
                                                            strA0O2 = c6oj4.A0O(iA0614 - 12);
                                                        } else if (iA0615 == 1851878757) {
                                                            strA0O3 = c6oj4.A0O(iA0614 - 12);
                                                        } else {
                                                            if (iA0615 == 1684108385) {
                                                                i19 = i21;
                                                                i20 = iA0614;
                                                            }
                                                            c6oj4.A0Y(iA0614 - 12);
                                                        }
                                                    } else if (strA0O2 != null && strA0O3 != null && i19 != -1) {
                                                        c6oj4.A0X(i19);
                                                        c6oj4.A0Y(16);
                                                        String strA0O4 = c6oj4.A0O(i20 - 16);
                                                        c51482Ou3 = new C51479Ou0("----");
                                                        c51482Ou3.A01 = strA0O2;
                                                        c51482Ou3.A00 = strA0O3;
                                                        c51482Ou3.A02 = strA0O4;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    }
                                                }
                                            } else {
                                                AbstractC116545dq.A01(AbstractC10760Rg.A0Z("Skipped unknown metadata entry: ", QMJ.A00(iA0612)));
                                                c6oj4.A0X(iA0611);
                                            }
                                            c6oj4.A0X(iA0611);
                                            if (c51482Ou3 == 0) {
                                            }
                                        }
                                    } else if (!arrayListA0t3.isEmpty()) {
                                        c6oy3 = new C6OY(arrayListA0t3);
                                    }
                                }
                            } else {
                                i13 = i14 + iA0610;
                            }
                        }
                    }
                } else if (iA069 == 1936553057) {
                    c6oj4.A0X(i11);
                    int i22 = i11 + iA068;
                    c6oj4.A0Y(12);
                    while (true) {
                        int i23 = c6oj4.A01;
                        if (i23 < i22) {
                            int iA0616 = c6oj4.A06();
                            if (c6oj4.A06() != 1935766900) {
                                c6oj4.A0X(i23 + iA0616);
                            } else if (iA0616 >= 16) {
                                c6oj4.A0Y(4);
                                int i24 = -1;
                                int i25 = 0;
                                int i26 = 0;
                                do {
                                    int iA0B = c6oj4.A0B();
                                    int iA0B2 = c6oj4.A0B();
                                    if (iA0B == 0) {
                                        i24 = iA0B2;
                                    } else if (iA0B == 1) {
                                        i26 = iA0B2;
                                    }
                                    i25++;
                                } while (i25 < 2);
                                if (i24 == 12) {
                                    iA0C = 240;
                                } else if (i24 == 13) {
                                    iA0C = HucClient.BODY_UPLOAD_TIMEOUT_SECONDS;
                                } else if (i24 == 21 && c6oj4.A05() >= 8 && c6oj4.A01 + 8 <= i22) {
                                    int iA0617 = c6oj4.A06();
                                    int iA0618 = c6oj4.A06();
                                    if (iA0617 >= 12 && iA0618 == 1936877170) {
                                        iA0C = c6oj4.A0C();
                                    }
                                }
                                C158257bX c158257bX = new C158257bX();
                                c158257bX.A00 = iA0C;
                                c158257bX.A01 = i26;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c6oy3 = new C6OY(c158257bX);
                            }
                        }
                    }
                } else if (iA069 == -1451722374) {
                    short sA0T = c6oj4.A0T();
                    c6oj4.A0Y(2);
                    String strA0Q = c6oj4.A0Q(StandardCharsets.UTF_8, sA0T);
                    int iMax = Math.max(strA0Q.lastIndexOf(43), strA0Q.lastIndexOf(45));
                    try {
                        float f = Float.parseFloat(strA0Q.substring(0, iMax));
                        float f2 = Float.parseFloat(strA0Q.substring(iMax, strA0Q.length() - 1));
                        C158247bW c158247bW = new C158247bW();
                        if (f < -90.0f || f > 90.0f || f2 < -180.0f) {
                            z = false;
                            AbstractC116205dI.A07(z, "Invalid latitude or longitude");
                            c158247bW.A00 = f;
                            c158247bW.A01 = f2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c6oy3 = new C6OY(c158247bW);
                            c6oy2 = c6oy2.A00(c6oy3.A01);
                        } else {
                            z = true;
                            if (f2 > 180.0f) {
                            }
                            AbstractC116205dI.A07(z, "Invalid latitude or longitude");
                            c158247bW.A00 = f;
                            c158247bW.A01 = f2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c6oy3 = new C6OY(c158247bW);
                            c6oy2 = c6oy2.A00(c6oy3.A01);
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                    }
                }
                int i27 = i11 + iA068;
            }
            int i28 = 0;
            while (true) {
                InterfaceC164057lV[] interfaceC164057lVArr = c6oy2.A01;
                if (i28 < interfaceC164057lVArr.length) {
                    InterfaceC164057lV interfaceC164057lV = interfaceC164057lVArr[i28];
                    if (interfaceC164057lV instanceof C51482Ou3) {
                        C51482Ou3 c51482Ou32 = (C51482Ou3) interfaceC164057lV;
                        if ("iTunSMPB".equals(c51482Ou32.A00)) {
                            str = c51482Ou32.A02;
                            matcher = C6OX.A02.matcher(str);
                            if (matcher.find()) {
                                continue;
                            } else {
                                try {
                                    int i29 = Integer.parseInt(matcher.group(1), 16);
                                    int i30 = Integer.parseInt(matcher.group(2), 16);
                                    if (i29 > 0 || i30 > 0) {
                                        c6ox.A00 = i29;
                                        c6ox.A01 = i30;
                                    }
                                } catch (NumberFormatException unused2) {
                                    continue;
                                }
                            }
                            i28++;
                        } else {
                            continue;
                            i28++;
                        }
                    } else {
                        if (interfaceC164057lV instanceof C51479Ou0) {
                            C51479Ou0 c51479Ou0 = (C51479Ou0) interfaceC164057lV;
                            if ("com.apple.iTunes".equals(c51479Ou0.A01) && "iTunSMPB".equals(c51479Ou0.A00)) {
                                str = c51479Ou0.A02;
                                matcher = C6OX.A02.matcher(str);
                                if (matcher.find()) {
                                }
                            }
                        } else {
                            continue;
                        }
                        i28++;
                    }
                }
            }
        } else {
            c6oy2 = null;
        }
        C51420Ot2 c51420Ot2A015 = c51421Ot3.A01(1836476516);
        AbstractC116205dI.A01(c51420Ot2A015);
        C6OY c6oy4 = new C6OY(Ok1.A01(c51420Ot2A015.A00));
        ArrayList arrayListA03 = Ok1.A03(null, c51421Ot3, c6ox, new C187488rs(0), -9223372036854775807L, zA1P);
        Iterator it = arrayListA03.iterator();
        boolean z3 = false;
        String strA00 = null;
        while (true) {
            if (it.hasNext()) {
                String str4 = ((C133316Oh) it.next()).A03.A08.A0b;
                if (AbstractC116985ea.A09(str4)) {
                    strA00 = "video/mp4";
                } else if (AbstractC116985ea.A05(str4)) {
                    z3 = true;
                } else if (AbstractC116985ea.A06(str4)) {
                    if (AbstractC57752iI.A00(str4, "image/heic")) {
                        strA00 = "image/heif";
                    } else if (AbstractC57752iI.A00(str4, "image/avif")) {
                        strA00 = "image/avif";
                    }
                }
            } else if (z3) {
                strA00 = "audio/mp4";
            } else if (strA00 == null) {
                strA00 = AbstractC50862Ofx.A00(189);
            }
        }
        int size = -1;
        int i31 = 0;
        long jMax = -9223372036854775807L;
        for (int i32 = 0; i32 < arrayListA03.size(); i32++) {
            C133316Oh c133316Oh = (C133316Oh) arrayListA03.get(i32);
            if (c133316Oh.A01 != 0) {
                C133296Of c133296Of = c133316Oh.A03;
                int i33 = i31 + 1;
                C6OM c6om = new C6OM(this.A0B.DFP(i31, c133296Of.A03), c133296Of, c133316Oh);
                long j = c133296Of.A04 != -9223372036854775807L ? c133296Of.A04 : c133316Oh.A02;
                InterfaceC55965RtN interfaceC55965RtN = c6om.A01;
                interfaceC55965RtN.AQB(j);
                jMax = Math.max(jMax, j);
                boolean zEquals = "audio/true-hd".equals(c133296Of.A08.A0b);
                int i34 = c133316Oh.A00;
                int i35 = i34 + 30;
                if (zEquals) {
                    i35 = i34 * 16;
                }
                C133136No c133136No = new C133136No(c133296Of.A08);
                c133136No.A0C = i35;
                if (c133296Of.A03 == 2) {
                    c133136No.A0H = c133296Of.A08.A0J;
                }
                int i36 = c133296Of.A03;
                if (i36 == 1 && (i = c6ox.A00) != -1 && (i2 = c6ox.A01) != -1) {
                    c133136No.A09 = i;
                    c133136No.A0A = i2;
                }
                C6OY c6oyA00 = c133296Of.A08.A0U;
                List list = this.A0P;
                C6OY[] c6oyArr = {list.isEmpty() ? null : new C6OY(list), c6oy2, c6oy4};
                int i37 = 0;
                if (c6oyA00 == null) {
                    c6oyA00 = new C6OY(new InterfaceC164057lV[0]);
                }
                if (c6oy != null) {
                    int i38 = 0;
                    while (true) {
                        InterfaceC164057lV[] interfaceC164057lVArr2 = c6oy.A01;
                        if (i38 < interfaceC164057lVArr2.length) {
                            InterfaceC164057lV interfaceC164057lV2 = interfaceC164057lVArr2[i38];
                            if (interfaceC164057lV2 instanceof C158267bY) {
                                C158267bY c158267bY2 = (C158267bY) interfaceC164057lV2;
                                if (!c158267bY2.A02.equals("com.android.capture.fps") || i36 == 2) {
                                    c6oyA00 = c6oyA00.A00(c158267bY2);
                                }
                            }
                            i38++;
                        }
                    }
                }
                do {
                    C6OY c6oy5 = c6oyArr[i37];
                    if (c6oy5 != null) {
                        c6oyA00 = c6oyA00.A00(c6oy5.A01);
                    }
                    i37++;
                } while (i37 < 3);
                if (c6oyA00.A01.length > 0) {
                    c133136No.A0S = c6oyA00;
                }
                c133136No.A01(strA00);
                interfaceC55965RtN.AVT(new C132756Mc(c133136No));
                if (c133296Of.A03 == 2 && size == -1) {
                    size = arrayListA0t2.size();
                }
                arrayListA0t2.add(c6om);
                i31 = i33;
            }
        }
        this.A03 = size;
        this.A0G = jMax;
        C6OM[] c6omArr = (C6OM[]) arrayListA0t2.toArray(new C6OM[0]);
        this.A0E = c6omArr;
        int length = c6omArr.length;
        long[][] jArr = new long[length][];
        int[] iArr = new int[length];
        long[] jArr2 = new long[length];
        boolean[] zArr = new boolean[length];
        for (int i39 = 0; i39 < length; i39++) {
            jArr[i39] = new long[c6omArr[i39].A04.A01];
            jArr2[i39] = c6omArr[i39].A04.A07[0];
        }
        long j2 = 0;
        while (i10 < length) {
            long j3 = Long.MAX_VALUE;
            int i40 = -1;
            for (int i41 = 0; i41 < length; i41++) {
                if (!zArr[i41]) {
                    long j4 = jArr2[i41];
                    if (j4 <= j3) {
                        i40 = i41;
                        j3 = j4;
                    }
                }
            }
            int i42 = iArr[i40];
            long[] jArr3 = jArr[i40];
            jArr3[i42] = j2;
            C133316Oh c133316Oh2 = c6omArr[i40].A04;
            j2 += c133316Oh2.A05[i42];
            int i43 = i42 + 1;
            iArr[i40] = i43;
            if (i43 < jArr3.length) {
                jArr2[i40] = c133316Oh2.A07[i43];
            } else {
                zArr[i40] = true;
                i10++;
            }
        }
        this.A0F = jArr;
        this.A0B.ARX();
        this.A0B.CuU(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) throws NumberFormatException, EOFException, InterruptedIOException {
        boolean z;
        int i;
        long j = this.A09;
        int i2 = this.A00;
        long j2 = j - i2;
        C6OG c6og = (C6OG) interfaceC56107Rw7;
        long j3 = c6og.A02 + j2;
        C6OJ c6oj = this.A0A;
        if (c6oj != null) {
            interfaceC56107Rw7.readFully(c6oj.A02, i2, (int) j2);
            if (this.A01 == 1718909296) {
                this.A0H = true;
                c6oj.A0X(8);
                int iA06 = c6oj.A06();
                if (iA06 == 1751476579) {
                    i = 2;
                    this.A02 = i;
                } else if (iA06 != 1903435808) {
                    c6oj.A0Y(4);
                    while (c6oj.A05() > 0) {
                        int iA062 = c6oj.A06();
                        if (iA062 == 1751476579) {
                            i = 2;
                            break;
                        }
                        if (iA062 == 1903435808) {
                            i = 1;
                            break;
                        }
                    }
                    i = 0;
                    this.A02 = i;
                } else {
                    i = 1;
                    this.A02 = i;
                }
                A05(j3);
                return (z || this.A04 == 2) ? false : true;
            }
            ArrayDeque arrayDeque = this.A0O;
            if (!arrayDeque.isEmpty()) {
                C51421Ot3 c51421Ot3 = (C51421Ot3) arrayDeque.peek();
                int i3 = this.A01;
                C51420Ot2 c51420Ot2 = new C51420Ot2();
                ((QMJ) c51420Ot2).A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51420Ot2.A00 = c6oj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51421Ot3.A02.add(c51420Ot2);
            }
        } else {
            if (!this.A0H && this.A01 == 1835295092) {
                this.A02 = 1;
            }
            if (j2 >= 262144) {
                c6o0.A00 = j3;
                z = true;
                A05(j3);
                if (z) {
                }
            }
            c6og.DB6((int) j2, false);
        }
        z = false;
        A05(j3);
        if (z) {
        }
    }

    @Override // p000X.InterfaceC164077lX
    public long Aks() {
        return this.A0G;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (r5 == (-1)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        r7 = java.lang.Math.min(r14.A06[r3], r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf A[EDGE_INSN: B:56:0x00bf->B:50:0x00bf BREAK  A[LOOP:1: B:25:0x0058->B:46:0x00a5], SYNTHETIC] */
    @Override // p000X.InterfaceC164077lX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C157267Zd BCZ(long j) {
        C53741Qa7 c53741Qa7;
        long jMin;
        long j2;
        long jMin2;
        long j3;
        int i;
        C6OM[] c6omArr;
        int iA00;
        C6OM[] c6omArr2 = this.A0E;
        if (c6omArr2.length == 0) {
            c53741Qa7 = C53741Qa7.A02;
        } else {
            int i2 = this.A03;
            if (i2 != -1) {
                C133316Oh c133316Oh = c6omArr2[i2].A04;
                int iA07 = Util.A07(c133316Oh.A07, j, false);
                while (true) {
                    if (iA07 >= 0) {
                        if ((c133316Oh.A04[iA07] & 1) != 0) {
                            break;
                        }
                        iA07--;
                    } else {
                        iA07 = c133316Oh.A00(j);
                    }
                }
                long[] jArr = c133316Oh.A07;
                j2 = jArr[iA07];
                long[] jArr2 = c133316Oh.A06;
                jMin = jArr2[iA07];
                if (j2 < j && iA07 < c133316Oh.A01 - 1 && (iA00 = c133316Oh.A00(j)) != -1 && iA00 != iA07) {
                    j3 = jArr[iA00];
                    jMin2 = jArr2[iA00];
                }
                i = 0;
                while (true) {
                    c6omArr = this.A0E;
                    if (i < c6omArr.length) {
                        break;
                    }
                    if (i != this.A03) {
                        C133316Oh c133316Oh2 = c6omArr[i].A04;
                        int iA072 = Util.A07(c133316Oh2.A07, j2, false);
                        while (true) {
                            if (iA072 >= 0) {
                                if ((c133316Oh2.A04[iA072] & 1) != 0) {
                                    break;
                                }
                                iA072--;
                            } else {
                                iA072 = c133316Oh2.A00(j2);
                                if (iA072 != -1) {
                                    break;
                                }
                            }
                        }
                        if (j3 != -9223372036854775807L) {
                            int iA073 = Util.A07(c133316Oh2.A07, j3, false);
                            while (true) {
                                if (iA073 >= 0) {
                                    if ((c133316Oh2.A04[iA073] & 1) != 0) {
                                        break;
                                    }
                                    iA073--;
                                } else {
                                    iA073 = c133316Oh2.A00(j3);
                                    if (iA073 == -1) {
                                    }
                                }
                            }
                            jMin2 = Math.min(c133316Oh2.A06[iA073], jMin2);
                        }
                    }
                    i++;
                }
                c53741Qa7 = new C53741Qa7(j2, jMin);
                if (j3 != -9223372036854775807L) {
                    return new C157267Zd(c53741Qa7, new C53741Qa7(j3, jMin2));
                }
            } else {
                jMin = Long.MAX_VALUE;
                j2 = j;
            }
            jMin2 = -1;
            j3 = -9223372036854775807L;
            i = 0;
            while (true) {
                c6omArr = this.A0E;
                if (i < c6omArr.length) {
                }
                i++;
            }
            c53741Qa7 = new C53741Qa7(j2, jMin);
            if (j3 != -9223372036854775807L) {
            }
        }
        return new C157267Zd(c53741Qa7, c53741Qa7);
    }

    @Override // p000X.InterfaceC164687mb
    public /* synthetic */ InterfaceC164687mb BLo() {
        return this;
    }

    @Override // p000X.InterfaceC164687mb
    public void BTG(C7B7 c7b7) {
        this.A0B = c7b7;
    }

    @Override // p000X.InterfaceC164077lX
    public boolean Bb5() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[PHI: r3
      0x0062: PHI (r3v7 boolean) = (r3v9 boolean), (r3v10 boolean) binds: [B:20:0x0060, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0400 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    @Override // p000X.InterfaceC164687mb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckf(InterfaceC56107Rw7 interfaceC56107Rw7, C6O0 c6o0) throws C152217Ae, NumberFormatException, EOFException, InterruptedIOException {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        long jA0M;
        C51421Ot3 c51421Ot3;
        long j;
        long j2;
        C6OJ c6oj;
        while (true) {
            int i5 = this.A04;
            if (i5 == 0) {
                if (this.A00 == 0) {
                    C6OJ c6oj2 = this.A0I;
                    if (!interfaceC56107Rw7.Ckv(c6oj2.A02, 0, 8, true)) {
                        return -1;
                    }
                    this.A00 = 8;
                    c6oj2.A0X(0);
                    this.A09 = c6oj2.A0L();
                    this.A01 = c6oj2.A06();
                }
                long j3 = this.A09;
                if (j3 == 1) {
                    C6OJ c6oj3 = this.A0I;
                    interfaceC56107Rw7.readFully(c6oj3.A02, 8, 8);
                    this.A00 += 8;
                    jA0M = c6oj3.A0M();
                } else {
                    if (j3 == 0) {
                        C6OG c6og = (C6OG) interfaceC56107Rw7;
                        long j4 = c6og.A04;
                        if (j4 == -1 && (c51421Ot3 = (C51421Ot3) this.A0O.peek()) != null) {
                            j4 = c51421Ot3.A00;
                        }
                        if (j4 != -1) {
                            jA0M = (j4 - c6og.A02) + this.A00;
                        }
                    }
                    j = this.A09;
                    int i6 = this.A00;
                    j2 = i6;
                    if (j >= j2) {
                        throw C152217Ae.A01(AbstractC50862Ofx.A00(140));
                    }
                    int i7 = this.A01;
                    if (i7 == 1836019574 || i7 == 1953653099 || i7 == 1835297121 || i7 == 1835626086 || i7 == 1937007212 || i7 == 1701082227 || i7 == 1835365473 || i7 == 1635284069) {
                        C6OG c6og2 = (C6OG) interfaceC56107Rw7;
                        long j5 = (c6og2.A02 + j) - j2;
                        if (j != j2 && i7 == 1835365473) {
                            C6OJ c6oj4 = this.A0L;
                            c6oj4.A0V(8);
                            interfaceC56107Rw7.Cgq(c6oj4.A02, 0, 8);
                            byte[] bArr = Ok1.A00;
                            int i8 = c6oj4.A01;
                            c6oj4.A0Y(4);
                            if (c6oj4.A06() != 1751411826) {
                                i8 += 4;
                            }
                            c6oj4.A0X(i8);
                            c6og2.DB6(c6oj4.A01, false);
                            c6og2.A01 = 0;
                        }
                        this.A0O.push(new C51421Ot3(this.A01, j5));
                        if (this.A09 == this.A00) {
                            A05(j5);
                        } else {
                            this.A04 = 0;
                            this.A00 = 0;
                        }
                    } else {
                        if (i7 == 1835296868 || i7 == 1836476516 || i7 == 1751411826 || i7 == 1937011556 || i7 == 1937011827 || i7 == 1937011571 || i7 == 1668576371 || i7 == 1701606260 || i7 == 1937011555 || i7 == 1937011578 || i7 == 1937013298 || i7 == 1937007471 || i7 == 1668232756 || i7 == 1953196132 || i7 == 1718909296 || i7 == 1969517665 || i7 == 1801812339 || i7 == 1768715124) {
                            AbstractC116205dI.A06(i6 == 8);
                            AbstractC116205dI.A06(j <= 2147483647L);
                            c6oj = new C6OJ((int) j);
                            System.arraycopy(this.A0I.A02, 0, c6oj.A02, 0, 8);
                        } else {
                            c6oj = null;
                        }
                        this.A0A = c6oj;
                        this.A04 = 1;
                    }
                }
                this.A09 = jA0M;
                j = this.A09;
                int i62 = this.A00;
                j2 = i62;
                if (j >= j2) {
                }
            } else {
                if (i5 != 1) {
                    C6OG c6og3 = (C6OG) interfaceC56107Rw7;
                    long j6 = c6og3.A02;
                    int i9 = this.A08;
                    if (i9 == -1) {
                        i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        long j7 = Long.MAX_VALUE;
                        boolean z2 = true;
                        long j8 = Long.MAX_VALUE;
                        boolean z3 = true;
                        long j9 = Long.MAX_VALUE;
                        while (true) {
                            C6OM[] c6omArr = this.A0E;
                            if (i11 >= c6omArr.length) {
                                break;
                            }
                            C6OM c6om = c6omArr[i11];
                            int i12 = c6om.A00;
                            if (i12 != c6om.A04.A01) {
                                long j10 = c6om.A04.A06[i12];
                                long j11 = this.A0F[i11][i12];
                                long j12 = j10 - j6;
                                if (j12 < 0 || j12 >= 262144) {
                                    z = true;
                                    if (true == z3) {
                                    }
                                    if (j11 < j7) {
                                        z2 = z;
                                        i9 = i11;
                                        j7 = j11;
                                    }
                                } else {
                                    z = false;
                                    if (z3) {
                                        z3 = z;
                                        j9 = j12;
                                        i10 = i11;
                                        j8 = j11;
                                        if (j11 < j7) {
                                        }
                                    }
                                }
                                if (j12 < j9) {
                                }
                                if (j11 < j7) {
                                }
                            }
                            i11++;
                        }
                        if (j7 == Long.MAX_VALUE || !z2 || j8 < j7 + 10485760) {
                            i9 = i10;
                        }
                        this.A08 = i9;
                        if (i9 == -1) {
                            return -1;
                        }
                    }
                    C6OM c6om2 = this.A0E[i9];
                    InterfaceC55965RtN interfaceC55965RtN = c6om2.A01;
                    int i13 = c6om2.A00;
                    C133316Oh c133316Oh = c6om2.A04;
                    long j13 = c133316Oh.A06[i13];
                    int i14 = c133316Oh.A05[i13];
                    QR7 qr7 = c6om2.A02;
                    long j14 = (j13 - j6) + this.A05;
                    if (j14 < 0 || j14 >= 262144) {
                        c6o0.A00 = j13;
                        return 1;
                    }
                    if (c6om2.A03.A02 == 1) {
                        j14 += 8;
                        i14 -= 8;
                    }
                    c6og3.DB6((int) j14, false);
                    C133296Of c133296Of = c6om2.A03;
                    C132756Mc c132756Mc = c133296Of.A08;
                    String str = c132756Mc.A0b;
                    if (!AbstractC57752iI.A00(str, "video/avc")) {
                        AbstractC57752iI.A00(str, "video/hevc");
                    }
                    this.A0D = true;
                    int i15 = c133296Of.A01;
                    if (i15 == 0) {
                        if ("audio/ac4".equals(c132756Mc.A0b)) {
                            if (this.A06 == 0) {
                                C6OJ c6oj5 = this.A0L;
                                AbstractC54025QmU.A04(c6oj5, i14);
                                interfaceC55965RtN.CtJ(c6oj5, 7);
                                this.A06 += 7;
                            }
                            i14 += 7;
                        } else if (qr7 != null) {
                            qr7.A00(interfaceC56107Rw7);
                        }
                        while (true) {
                            int i16 = this.A06;
                            if (i16 >= i14) {
                                break;
                            }
                            int iCtI = interfaceC55965RtN.CtI(interfaceC56107Rw7, i14 - i16, false);
                            this.A05 += iCtI;
                            this.A06 += iCtI;
                            this.A07 -= iCtI;
                        }
                    } else {
                        C6OJ c6oj6 = this.A0J;
                        byte[] bArr2 = c6oj6.A02;
                        bArr2[0] = 0;
                        bArr2[1] = 0;
                        bArr2[2] = 0;
                        int i17 = 4 - i15;
                        i14 += i17;
                        while (this.A06 < i14) {
                            int i18 = this.A07;
                            if (i18 == 0) {
                                int i19 = i15;
                                if (!this.A0D) {
                                    String str2 = c132756Mc.A0b;
                                    if (AbstractC57752iI.A00(str2, "video/avc")) {
                                        i4 = 1;
                                    } else if (!AbstractC57752iI.A00(str2, "video/hevc")) {
                                        i4 = 0;
                                        if (AbstractC116985ea.A0B(c132756Mc.A0W, "video/hevc")) {
                                            i4 = 2;
                                        }
                                    }
                                    if (i4 + i15 <= c6om2.A04.A05[i13] - this.A05) {
                                        if (AbstractC57752iI.A00(str2, "video/avc")) {
                                            i = 1;
                                        } else if (!AbstractC57752iI.A00(str2, "video/hevc")) {
                                            i = 0;
                                            if (AbstractC116985ea.A0B(c132756Mc.A0W, "video/hevc")) {
                                                i = 2;
                                            }
                                        }
                                        i19 = i15 + i;
                                    } else {
                                        i = 0;
                                    }
                                    interfaceC56107Rw7.readFully(bArr2, i17, i19);
                                    this.A05 += i19;
                                    c6oj6.A0X(0);
                                    int iA06 = c6oj6.A06();
                                    if (iA06 < 0) {
                                        throw new C152217Ae(AbstractC50862Ofx.A00(164), null, 1, true);
                                    }
                                    this.A07 = iA06 - i;
                                    C6OJ c6oj7 = this.A0K;
                                    c6oj7.A0X(0);
                                    interfaceC55965RtN.CtJ(c6oj7, 4);
                                    this.A06 += 4;
                                    if (i > 0) {
                                        interfaceC55965RtN.CtJ(c6oj6, i);
                                        this.A06 += i;
                                        String str3 = c132756Mc.A0b;
                                        if (AbstractC57752iI.A00(str3, "video/avc")) {
                                            byte b = bArr2[4];
                                            if (((b & 96) >> 5) != 0) {
                                                this.A0D = true;
                                            } else {
                                                i2 = b & 31;
                                                if (i2 != 1 && i2 != 9) {
                                                    i3 = 14;
                                                    if (i2 == i3) {
                                                        this.A0D = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (AbstractC57752iI.A00(str3, "video/hevc")) {
                                                C7QR c7qrA00 = C6OK.A00(new C133276Od(bArr2, 4, i + 4));
                                                int i20 = c7qrA00.A01;
                                                if (i20 != 35) {
                                                    if (i20 <= 14 && i20 % 2 == 0) {
                                                        i2 = c7qrA00.A02;
                                                        i3 = c132756Mc.A0G - 1;
                                                        if (i2 == i3) {
                                                        }
                                                    }
                                                }
                                            }
                                            this.A0D = true;
                                        }
                                    }
                                }
                            } else {
                                int iCtI2 = interfaceC55965RtN.CtI(interfaceC56107Rw7, i18, false);
                                this.A05 += iCtI2;
                                this.A06 += iCtI2;
                                this.A07 -= iCtI2;
                            }
                        }
                    }
                    C133316Oh c133316Oh2 = c6om2.A04;
                    long j15 = c133316Oh2.A07[i13];
                    int i21 = c133316Oh2.A04[i13];
                    if (!this.A0D) {
                        i21 |= 67108864;
                    }
                    if (qr7 != null) {
                        qr7.A02(null, interfaceC55965RtN, i21, i14, 0, j15);
                        if (i13 + 1 == c133316Oh2.A01) {
                            qr7.A01(null, interfaceC55965RtN);
                        }
                    } else {
                        interfaceC55965RtN.CtS(null, i21, i14, 0, j15);
                    }
                    c6om2.A00++;
                    this.A08 = -1;
                    this.A05 = 0;
                    this.A06 = 0;
                    this.A07 = 0;
                    this.A0D = false;
                    return 0;
                }
                if (A07(interfaceC56107Rw7, c6o0)) {
                    return 1;
                }
            }
        }
    }

    @Override // p000X.InterfaceC164687mb
    public void CuT(long j, long j2) {
        this.A0O.clear();
        this.A00 = 0;
        this.A08 = -1;
        this.A05 = 0;
        this.A06 = 0;
        this.A07 = 0;
        this.A0D = false;
        if (j == 0) {
            this.A04 = 0;
            this.A00 = 0;
            return;
        }
        for (C6OM c6om : this.A0E) {
            C133316Oh c133316Oh = c6om.A04;
            int iA07 = Util.A07(c133316Oh.A07, j2, false);
            while (true) {
                if (iA07 < 0) {
                    iA07 = c133316Oh.A00(j2);
                    break;
                } else if ((c133316Oh.A04[iA07] & 1) != 0) {
                    break;
                } else {
                    iA07--;
                }
            }
            c6om.A00 = iA07;
            QR7 qr7 = c6om.A02;
            if (qr7 != null) {
                qr7.A01 = false;
                qr7.A00 = 0;
            }
        }
    }

    @Override // p000X.InterfaceC164687mb
    public boolean DBE(InterfaceC56107Rw7 interfaceC56107Rw7) throws EOFException, InterruptedIOException {
        InterfaceC161267gq interfaceC161267gqA00 = C6OU.A00(interfaceC56107Rw7, false);
        this.A0C = interfaceC161267gqA00 != null ? ImmutableList.m411of((Object) interfaceC161267gqA00) : ImmutableList.m410of();
        return interfaceC161267gqA00 == null;
    }

    @Override // p000X.InterfaceC164687mb
    public void release() {
    }
}
