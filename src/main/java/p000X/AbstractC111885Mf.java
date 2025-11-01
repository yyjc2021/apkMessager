package p000X;

import android.graphics.Rect;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Mf */
/* loaded from: classes4.dex */
public abstract class AbstractC111885Mf {
    public static final C111905Mh A03 = C111905Mh.A01("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static C111905Mh A00 = C111905Mh.A01("id", "layers", "w", "h", MDo.__redex_internal_original_name, "u");
    public static final C111905Mh A02 = C111905Mh.A01("list");
    public static final C111905Mh A01 = C111905Mh.A01("cm", "tm", "dr");

    public static C111875Me A00(C7BF c7bf) throws NumberFormatException, C155077Mc, EOFException {
        float fA00 = AbstractC111935Mk.A00();
        AnonymousClass033 anonymousClass033 = new AnonymousClass033();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C0AF c0af = new C0AF();
        C111875Me c111875Me = new C111875Me();
        c7bf.A0J();
        int iA0C = 0;
        float fA0B = 0.0f;
        float fA0B2 = 0.0f;
        float fA0B3 = 0.0f;
        int iA0C2 = 0;
        while (c7bf.A0Q()) {
            switch (c7bf.A0D(A03)) {
                case 0:
                    iA0C = c7bf.A0C();
                    continue;
                case 1:
                    iA0C2 = c7bf.A0C();
                    continue;
                case 2:
                    fA0B = (float) c7bf.A0B();
                    continue;
                case 3:
                    fA0B2 = ((float) c7bf.A0B()) - 0.01f;
                    continue;
                case 4:
                    fA0B3 = (float) c7bf.A0B();
                    continue;
                case 5:
                    String[] strArrSplit = c7bf.A0G().split("\\.");
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    int i3 = Integer.parseInt(strArrSplit[2]);
                    if (i >= 4) {
                        if (i > 4) {
                            continue;
                        } else if (i2 < 4 || (i2 <= 4 && i3 < 0)) {
                        }
                    }
                    c111875Me.A02("Lottie only supports bodymovin >= 4.4.0");
                    break;
                case 6:
                    c7bf.A0I();
                    int i4 = 0;
                    while (c7bf.A0Q()) {
                        C5NA c5naA01 = AbstractC111995Mq.A01(c111875Me, c7bf);
                        if (c5naA01.A0H == C0RG.A0C) {
                            i4++;
                        }
                        arrayList.add(c5naA01);
                        anonymousClass033.A0D(c5naA01.A07, c5naA01);
                        if (i4 > 4) {
                            QSc.A00(AbstractC10760Rg.A0i("You have ", " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.", i4));
                        }
                    }
                    break;
                case 7:
                    c7bf.A0I();
                    while (c7bf.A0Q()) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        AnonymousClass033 anonymousClass0332 = new AnonymousClass033();
                        c7bf.A0J();
                        String strA0G = null;
                        String strA0G2 = null;
                        String strA0G3 = null;
                        int iA0C3 = 0;
                        int iA0C4 = 0;
                        while (c7bf.A0Q()) {
                            int iA0D = c7bf.A0D(A00);
                            if (iA0D == 0) {
                                strA0G = c7bf.A0G();
                            } else if (iA0D == 1) {
                                c7bf.A0I();
                                while (c7bf.A0Q()) {
                                    C5NA c5naA012 = AbstractC111995Mq.A01(c111875Me, c7bf);
                                    anonymousClass0332.A0D(c5naA012.A07, c5naA012);
                                    arrayListA0t.add(c5naA012);
                                }
                                c7bf.A0K();
                            } else if (iA0D == 2) {
                                iA0C3 = c7bf.A0C();
                            } else if (iA0D == 3) {
                                iA0C4 = c7bf.A0C();
                            } else if (iA0D == 4) {
                                strA0G2 = c7bf.A0G();
                            } else if (iA0D != 5) {
                                c7bf.A0M();
                                c7bf.A0N();
                            } else {
                                strA0G3 = c7bf.A0G();
                            }
                        }
                        c7bf.A0L();
                        if (strA0G2 != null) {
                            C7Z2 c7z2 = new C7Z2(iA0C3, strA0G, iA0C4, strA0G2, strA0G3);
                            map2.put(c7z2.A05, c7z2);
                        } else {
                            map.put(strA0G, arrayListA0t);
                        }
                    }
                    break;
                case 8:
                    A02(c7bf, map3);
                    continue;
                case 9:
                    A01(c0af, c111875Me, c7bf);
                    continue;
                case 10:
                    c7bf.A0I();
                    while (c7bf.A0Q()) {
                        c7bf.A0J();
                        float fA0B4 = 0.0f;
                        String strA0G4 = null;
                        while (c7bf.A0Q()) {
                            int iA0D2 = c7bf.A0D(A01);
                            if (iA0D2 == 0) {
                                strA0G4 = c7bf.A0G();
                            } else if (iA0D2 == 1) {
                                fA0B4 = (float) c7bf.A0B();
                            } else if (iA0D2 != 2) {
                                c7bf.A0M();
                                c7bf.A0N();
                            } else {
                                c7bf.A0B();
                            }
                        }
                        c7bf.A0L();
                        arrayList2.add(new C157047Xt(strA0G4, fA0B4));
                    }
                    break;
                default:
                    c7bf.A0M();
                    c7bf.A0N();
                    continue;
            }
            c7bf.A0K();
        }
        Rect rect = new Rect(0, 0, (int) (iA0C * fA00), (int) (iA0C2 * fA00));
        float fA002 = AbstractC111935Mk.A00();
        c111875Me.A05 = rect;
        c111875Me.A03 = fA0B;
        c111875Me.A00 = fA0B2;
        c111875Me.A01 = fA0B3;
        c111875Me.A08 = arrayList;
        c111875Me.A06 = anonymousClass033;
        c111875Me.A0C = map;
        c111875Me.A0B = map2;
        c111875Me.A02 = fA002;
        c111875Me.A07 = c0af;
        c111875Me.A0A = map3;
        c111875Me.A09 = arrayList2;
        return c111875Me;
    }

    public static void A01(C0AF c0af, C111875Me c111875Me, C7BF c7bf) throws NumberFormatException, C155077Mc, EOFException {
        c7bf.A0I();
        while (c7bf.A0Q()) {
            C111905Mh c111905Mh = C7WR.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c7bf.A0J();
            String strA0G = null;
            double dA0B = 0.0d;
            String strA0G2 = null;
            char cCharAt = 0;
            while (c7bf.A0Q()) {
                int iA0D = c7bf.A0D(C7WR.A01);
                if (iA0D == 0) {
                    cCharAt = c7bf.A0G().charAt(0);
                } else if (iA0D == 1) {
                    c7bf.A0B();
                } else if (iA0D == 2) {
                    dA0B = c7bf.A0B();
                } else if (iA0D == 3) {
                    strA0G = c7bf.A0G();
                } else if (iA0D == 4) {
                    strA0G2 = c7bf.A0G();
                } else if (iA0D != 5) {
                    c7bf.A0M();
                    c7bf.A0N();
                } else {
                    c7bf.A0J();
                    while (c7bf.A0Q()) {
                        if (c7bf.A0D(C7WR.A00) != 0) {
                            c7bf.A0M();
                            c7bf.A0N();
                        } else {
                            c7bf.A0I();
                            while (c7bf.A0Q()) {
                                arrayListA0t.add(C5NC.A03(c111875Me, c7bf));
                            }
                            c7bf.A0K();
                        }
                    }
                    c7bf.A0L();
                }
            }
            c7bf.A0L();
            C7T6 c7t6 = new C7T6();
            c7t6.A04 = arrayListA0t;
            c7t6.A00 = cCharAt;
            c7t6.A01 = dA0B;
            c7t6.A03 = strA0G;
            c7t6.A02 = strA0G2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0af.A08(c7t6.hashCode(), c7t6);
        }
        c7bf.A0K();
    }

    public static void A02(C7BF c7bf, Map map) throws NumberFormatException, C155077Mc, EOFException {
        c7bf.A0J();
        while (c7bf.A0Q()) {
            if (c7bf.A0D(A02) != 0) {
                c7bf.A0M();
                c7bf.A0N();
            } else {
                c7bf.A0I();
                while (c7bf.A0Q()) {
                    C111905Mh c111905Mh = AbstractC156597Vt.A00;
                    c7bf.A0J();
                    String strA0G = null;
                    String strA0G2 = null;
                    String strA0G3 = null;
                    while (c7bf.A0Q()) {
                        int iA0D = c7bf.A0D(AbstractC156597Vt.A00);
                        if (iA0D == 0) {
                            strA0G = c7bf.A0G();
                        } else if (iA0D == 1) {
                            strA0G2 = c7bf.A0G();
                        } else if (iA0D == 2) {
                            strA0G3 = c7bf.A0G();
                        } else if (iA0D != 3) {
                            c7bf.A0M();
                            c7bf.A0N();
                        } else {
                            c7bf.A0B();
                        }
                    }
                    c7bf.A0L();
                    C52525Pos c52525Pos = new C52525Pos();
                    c52525Pos.A01 = strA0G;
                    c52525Pos.A02 = strA0G3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    map.put(strA0G2, c52525Pos);
                }
                c7bf.A0K();
            }
        }
        c7bf.A0L();
    }
}
