package p000X;

import android.graphics.Color;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.SearchView;
import java.io.EOFException;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC111995Mq {
    public static final C111905Mh A01 = C111905Mh.A01(SearchView.IME_OPTION_NO_MICROPHONE, "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm");
    public static final C111905Mh A02 = C111905Mh.A00("d", "a");
    public static final C111905Mh A00 = C111905Mh.A00("ty", SearchView.IME_OPTION_NO_MICROPHONE);

    public static C7Qx A00(C111875Me c111875Me, C7BF c7bf) throws EOFException {
        c7bf.A0J();
        Integer num = null;
        C5NI c5ni = null;
        C112075My c112075MyA02 = null;
        boolean zA0R = false;
        while (c7bf.A0Q()) {
            String strA0F = c7bf.A0F();
            switch (strA0F.hashCode()) {
                case 111:
                    if (!strA0F.equals(MDq.__redex_internal_original_name)) {
                        c7bf.A0N();
                        break;
                    } else {
                        c112075MyA02 = AbstractC112015Ms.A02(c111875Me, c7bf);
                        break;
                    }
                case 3588:
                    if (!strA0F.equals("pt")) {
                        c7bf.A0N();
                        break;
                    } else {
                        c5ni = new C5NI(AbstractC112035Mu.A00(c111875Me, C5NF.A00, c7bf, AbstractC111935Mk.A00(), false));
                        break;
                    }
                case 104433:
                    if (!strA0F.equals("inv")) {
                        c7bf.A0N();
                        break;
                    } else {
                        zA0R = c7bf.A0R();
                        break;
                    }
                case 3357091:
                    if (!strA0F.equals("mode")) {
                        c7bf.A0N();
                        break;
                    } else {
                        String strA0G = c7bf.A0G();
                        switch (strA0G.hashCode()) {
                            case 97:
                                if (!strA0G.equals("a")) {
                                    QSc.A00(AbstractC10760Rg.A0k("Unknown mask mode ", strA0F, ". Defaulting to Add."));
                                    num = C0RG.A00;
                                    break;
                                } else {
                                    num = C0RG.A00;
                                    break;
                                }
                            case 105:
                                if (!strA0G.equals("i")) {
                                    QSc.A00(AbstractC10760Rg.A0k("Unknown mask mode ", strA0F, ". Defaulting to Add."));
                                    num = C0RG.A00;
                                    break;
                                } else {
                                    c111875Me.A02("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    num = C0RG.A0C;
                                    break;
                                }
                            case 110:
                                if (!strA0G.equals("n")) {
                                    QSc.A00(AbstractC10760Rg.A0k("Unknown mask mode ", strA0F, ". Defaulting to Add."));
                                    num = C0RG.A00;
                                    break;
                                } else {
                                    num = C0RG.A0N;
                                    break;
                                }
                            case 115:
                                if (!strA0G.equals(MDp.__redex_internal_original_name)) {
                                    QSc.A00(AbstractC10760Rg.A0k("Unknown mask mode ", strA0F, ". Defaulting to Add."));
                                    num = C0RG.A00;
                                    break;
                                } else {
                                    num = C0RG.A01;
                                    break;
                                }
                            default:
                                QSc.A00(AbstractC10760Rg.A0k("Unknown mask mode ", strA0F, ". Defaulting to Add."));
                                num = C0RG.A00;
                                break;
                        }
                    }
                default:
                    c7bf.A0N();
                    break;
            }
        }
        c7bf.A0L();
        C7Qx c7Qx = new C7Qx();
        c7Qx.A02 = num;
        c7Qx.A01 = c5ni;
        c7Qx.A00 = c112075MyA02;
        c7Qx.A03 = zA0R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7Qx;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static C5NA A01(C111875Me c111875Me, C7BF c7bf) {
        StringBuilder sbA0k;
        String str;
        Integer num = C0RG.A00;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c7bf.A0J();
        String strA0G = "UNSET";
        C5N9 c5n9 = null;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Integer num2 = num;
        Integer num3 = num;
        Integer num4 = null;
        String strA0G2 = null;
        C51572Ove c51572Ove = null;
        C52582Ppp c52582PppA00 = null;
        C5N0 c5n0A01 = null;
        C52361Plz c52361PlzA00 = null;
        QJw qJw = null;
        long jA0C = 0;
        long jA0C2 = -1;
        boolean z = false;
        float fA0B = 0.0f;
        int iA0C = 0;
        int iA0C2 = 0;
        int color = 0;
        float fA0B2 = 1.0f;
        float fA0B3 = 0.0f;
        float fA0B4 = 0.0f;
        float fA0B5 = 0.0f;
        boolean zA0R = false;
        float fA0B6 = 0.0f;
        String strA0G3 = null;
        while (c7bf.A0Q()) {
            switch (c7bf.A0D(A01)) {
                case 0:
                    strA0G = c7bf.A0G();
                    break;
                case 1:
                    jA0C = c7bf.A0C();
                    break;
                case 2:
                    strA0G2 = c7bf.A0G();
                    break;
                case 3:
                    int iA0C3 = c7bf.A0C();
                    num4 = C0RG.A0u;
                    if (iA0C3 >= 6) {
                        break;
                    } else {
                        num4 = C0RG.A00(7)[iA0C3];
                        break;
                    }
                case 4:
                    jA0C2 = c7bf.A0C();
                    break;
                case 5:
                    iA0C = (int) (c7bf.A0C() * AbstractC111935Mk.A00());
                    break;
                case 6:
                    iA0C2 = (int) (c7bf.A0C() * AbstractC111935Mk.A00());
                    break;
                case 7:
                    color = Color.parseColor(c7bf.A0G());
                    break;
                case 8:
                    c5n9 = AbstractC112005Mr.A00(c111875Me, c7bf);
                    break;
                case 9:
                    int iA0C4 = c7bf.A0C();
                    if (iA0C4 >= C0RG.A00(6).length) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Unsupported matte type: ");
                        sbA0k.append(iA0C4);
                        c111875Me.A02(sbA0k.toString());
                        break;
                    } else {
                        num2 = C0RG.A00(6)[iA0C4];
                        int iIntValue = num2.intValue();
                        if (iIntValue != 3) {
                            str = iIntValue == 4 ? "Unsupported matte type: Luma Inverted" : "Unsupported matte type: Luma";
                            c111875Me.A04++;
                            break;
                        }
                        c111875Me.A02(str);
                        c111875Me.A04++;
                    }
                case 10:
                    c7bf.A0I();
                    while (c7bf.A0Q()) {
                        arrayList.add(A00(c111875Me, c7bf));
                    }
                    c111875Me.A04 += arrayList.size();
                    c7bf.A0K();
                    break;
                case 11:
                    c7bf.A0I();
                    while (c7bf.A0Q()) {
                        InterfaceC161927hu interfaceC161927huA03 = C5NC.A03(c111875Me, c7bf);
                        if (interfaceC161927huA03 != null) {
                            arrayList2.add(interfaceC161927huA03);
                        }
                    }
                    c7bf.A0K();
                    break;
                case 12:
                    c7bf.A0J();
                    while (c7bf.A0Q()) {
                        int iA0D = c7bf.A0D(A02);
                        if (iA0D == 0) {
                            c51572Ove = new C51572Ove(AbstractC112035Mu.A00(c111875Me, R1P.A00, c7bf, AbstractC111935Mk.A00(), false));
                        } else if (iA0D != 1) {
                            c7bf.A0M();
                            c7bf.A0N();
                        } else {
                            c7bf.A0I();
                            if (c7bf.A0Q()) {
                                c52582PppA00 = QV2.A00(c111875Me, c7bf);
                            }
                            while (c7bf.A0Q()) {
                                c7bf.A0N();
                            }
                            c7bf.A0K();
                        }
                    }
                    c7bf.A0L();
                    break;
                case 13:
                    c7bf.A0I();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (c7bf.A0Q()) {
                        c7bf.A0J();
                        while (c7bf.A0Q()) {
                            int iA0D2 = c7bf.A0D(A00);
                            if (iA0D2 == 0) {
                                int iA0C5 = c7bf.A0C();
                                if (iA0C5 == 29) {
                                    c52361PlzA00 = QV3.A00(c111875Me, c7bf);
                                } else if (iA0C5 == 25) {
                                    C111905Mh c111905Mh = C7WQ.A00;
                                    C5NN c5nnA00 = null;
                                    C5N0 c5n0A012 = null;
                                    C5N0 c5n0A013 = null;
                                    C5N0 c5n0A014 = null;
                                    C5N0 c5n0A015 = null;
                                    while (c7bf.A0Q()) {
                                        if (c7bf.A0D(C7WQ.A00) != 0) {
                                            c7bf.A0M();
                                            c7bf.A0N();
                                        } else {
                                            c7bf.A0I();
                                            while (c7bf.A0Q()) {
                                                c7bf.A0J();
                                                String strA0G4 = "";
                                                while (c7bf.A0Q()) {
                                                    int iA0D3 = c7bf.A0D(C7WQ.A01);
                                                    if (iA0D3 != 0) {
                                                        if (iA0D3 == 1) {
                                                            switch (strA0G4.hashCode()) {
                                                                case 353103893:
                                                                    if (!strA0G4.equals("Distance")) {
                                                                        break;
                                                                    } else {
                                                                        c5n0A013 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                                                        break;
                                                                    }
                                                                case 397447147:
                                                                    if (!strA0G4.equals("Opacity")) {
                                                                        break;
                                                                    } else {
                                                                        c5n0A014 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                                                        break;
                                                                    }
                                                                case 1041377119:
                                                                    if (!strA0G4.equals("Direction")) {
                                                                        break;
                                                                    } else {
                                                                        c5n0A012 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                                                        break;
                                                                    }
                                                                case 1379387491:
                                                                    if (!strA0G4.equals("Shadow Color")) {
                                                                        break;
                                                                    } else {
                                                                        c5nnA00 = AbstractC112015Ms.A00(c111875Me, c7bf);
                                                                        break;
                                                                    }
                                                                case 1383710113:
                                                                    if (!strA0G4.equals("Softness")) {
                                                                        break;
                                                                    } else {
                                                                        c5n0A015 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                                                        break;
                                                                    }
                                                            }
                                                        } else {
                                                            c7bf.A0M();
                                                        }
                                                        c7bf.A0N();
                                                    } else {
                                                        strA0G4 = c7bf.A0G();
                                                    }
                                                }
                                                c7bf.A0L();
                                            }
                                            c7bf.A0K();
                                        }
                                    }
                                    qJw = (c5nnA00 == null || c5n0A014 == null || c5n0A012 == null || c5n0A013 == null || c5n0A015 == null) ? null : new QJw(c5nnA00, c5n0A014, c5n0A012, c5n0A013, c5n0A015);
                                }
                            } else if (iA0D2 != 1) {
                                c7bf.A0M();
                                c7bf.A0N();
                            } else {
                                arrayListA0t.add(c7bf.A0G());
                            }
                        }
                        c7bf.A0L();
                    }
                    c7bf.A0K();
                    sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ");
                    sbA0k.append(arrayListA0t);
                    c111875Me.A02(sbA0k.toString());
                    break;
                case 14:
                    fA0B2 = (float) c7bf.A0B();
                    break;
                case 15:
                    fA0B3 = (float) c7bf.A0B();
                    break;
                case 16:
                    fA0B4 = (float) (c7bf.A0B() * AbstractC111935Mk.A00());
                    break;
                case 17:
                    fA0B5 = (float) (c7bf.A0B() * AbstractC111935Mk.A00());
                    break;
                case 18:
                    fA0B = (float) c7bf.A0B();
                    break;
                case 19:
                    fA0B6 = (float) c7bf.A0B();
                    break;
                case 20:
                    c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                    break;
                case 21:
                    strA0G3 = c7bf.A0G();
                    break;
                case 22:
                    zA0R = c7bf.A0R();
                    break;
                case 23:
                    z = false;
                    if (c7bf.A0C() != 1) {
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 24:
                    int iA0C6 = c7bf.A0C();
                    if (iA0C6 < C0RG.A00(18).length) {
                        num3 = C0RG.A00(18)[iA0C6];
                        break;
                    } else {
                        c111875Me.A02(AbstractC10760Rg.A0V("Unsupported Blend Mode: ", iA0C6));
                        num3 = num;
                        break;
                    }
                default:
                    c7bf.A0M();
                    c7bf.A0N();
                    break;
            }
        }
        c7bf.A0L();
        ArrayList arrayList3 = new ArrayList();
        if (fA0B > 0.0f) {
            arrayList3.add(new C112065Mx((Interpolator) null, c111875Me, Float.valueOf(fA0B), fValueOf, fValueOf, 0.0f));
        }
        if (fA0B6 <= 0.0f) {
            fA0B6 = c111875Me.A00;
        }
        arrayList3.add(new C112065Mx((Interpolator) null, c111875Me, Float.valueOf(fA0B6), fValueOf2, fValueOf2, fA0B));
        arrayList3.add(new C112065Mx((Interpolator) null, c111875Me, Float.valueOf(Float.MAX_VALUE), fValueOf, fValueOf, fA0B6));
        if (strA0G.endsWith(".ai") || "ai".equals(strA0G3)) {
            c111875Me.A02("Convert your Illustrator layers to shape layers.");
        }
        if (z) {
            if (c5n9 == null) {
                c5n9 = new C5N9();
            }
            c5n9.A00 = true;
        }
        return new C5NA(c111875Me, c5n0A01, c51572Ove, c52582PppA00, c5n9, c52361PlzA00, qJw, num4, num2, num3, strA0G, strA0G2, arrayList2, arrayList, arrayList3, fA0B2, fA0B3, fA0B4, fA0B5, iA0C, iA0C2, color, jA0C, jA0C2, zA0R);
    }
}
