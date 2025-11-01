package p000X;

import android.graphics.Path;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.5NC */
/* loaded from: classes4.dex */
public abstract class C5NC {
    public static final C111905Mh A00 = C111905Mh.A00("ty", "d");

    public static C51570Ovc A00(C111875Me c111875Me, C7BF c7bf, int i) throws EOFException {
        float[] fArr;
        int length;
        float[] fArr2;
        int length2;
        R1O r1o = new R1O();
        r1o.A00 = i;
        ArrayList arrayListA00 = AbstractC112035Mu.A00(c111875Me, r1o, c7bf, 1.0f, false);
        for (int i2 = 0; i2 < arrayListA00.size(); i2++) {
            C112065Mx c112065Mx = (C112065Mx) arrayListA00.get(i2);
            C52847PuR c52847PuR = (C52847PuR) c112065Mx.A0E;
            C52847PuR c52847PuR2 = (C52847PuR) c112065Mx.A07;
            if (c52847PuR != null && c52847PuR2 != null && (length = (fArr = c52847PuR.A00).length) != (length2 = (fArr2 = c52847PuR2.A00).length)) {
                int i3 = length + length2;
                float[] fArr3 = new float[i3];
                System.arraycopy(fArr, 0, fArr3, 0, length);
                System.arraycopy(fArr2, 0, fArr3, length, length2);
                Arrays.sort(fArr3);
                float f = Float.NaN;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    float f2 = fArr3[i5];
                    if (f2 != f) {
                        fArr3[i4] = f2;
                        i4++;
                        f = fArr3[i5];
                    }
                }
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i4);
                c112065Mx = new C112065Mx(c52847PuR.A00(fArrCopyOfRange), c52847PuR2.A00(fArrCopyOfRange));
            }
            arrayListA00.set(i2, c112065Mx);
        }
        return new C51570Ovc(arrayListA00);
    }

    public static C112075My A01() {
        return new C112075My(Collections.singletonList(new C112065Mx(100)));
    }

    public static C51571Ovd A02(C111875Me c111875Me, C7BF c7bf) {
        return new C51571Ovd(AbstractC112035Mu.A00(c111875Me, C158427bq.A00, c7bf, AbstractC111935Mk.A00(), true));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1451:0x061c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1456:0x05cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:760:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x0042 A[LOOP:1: B:761:0x003c->B:763:0x0042, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC161927hu A03(C111875Me c111875Me, C7BF c7bf) throws NumberFormatException, EOFException {
        String str;
        int i;
        C158417bp c158417bp;
        c7bf.A0J();
        int iA0C = 2;
        while (true) {
            C5N0 c5n0A01 = null;
            InterfaceC161927hu interfaceC161927huA00 = null;
            String strA0G = null;
            String strA0G2 = null;
            String strA0G3 = null;
            C5N0 c5n0A012 = null;
            Integer num = null;
            String strA0G4 = null;
            C5N0 c5n0A013 = null;
            String strA0G5 = null;
            C5NI c5ni = null;
            String strA0G6 = null;
            if (!c7bf.A0Q()) {
                break;
            }
            int iA0D = c7bf.A0D(A00);
            if (iA0D == 0) {
                String strA0G7 = c7bf.A0G();
                if (strA0G7 != null) {
                    switch (strA0G7.hashCode()) {
                        case 3239:
                            if (strA0G7.equals("el")) {
                                C111905Mh c111905Mh = AbstractC156587Vs.A00;
                                boolean zA1P = AnonymousClass001.A1P(iA0C, 3);
                                InterfaceC164097lZ interfaceC164097lZA01 = null;
                                C51571Ovd c51571OvdA02 = null;
                                boolean zA0R = false;
                                while (c7bf.A0Q()) {
                                    int iA0D2 = c7bf.A0D(AbstractC156587Vs.A00);
                                    if (iA0D2 == 0) {
                                        strA0G = c7bf.A0G();
                                    } else if (iA0D2 == 1) {
                                        interfaceC164097lZA01 = C5N1.A01(c111875Me, c7bf);
                                    } else if (iA0D2 == 2) {
                                        c51571OvdA02 = A02(c111875Me, c7bf);
                                    } else if (iA0D2 == 3) {
                                        zA0R = c7bf.A0R();
                                    } else if (iA0D2 != 4) {
                                        c7bf.A0M();
                                        c7bf.A0N();
                                    } else {
                                        zA1P = AnonymousClass001.A1P(c7bf.A0C(), 3);
                                    }
                                }
                                R1E r1e = new R1E();
                                r1e.A02 = strA0G;
                                r1e.A01 = interfaceC164097lZA01;
                                r1e.A00 = c51571OvdA02;
                                r1e.A04 = zA1P;
                                r1e.A03 = zA0R;
                                c158417bp = r1e;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                    c7bf.A0N();
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3270:
                            if (strA0G7.equals("fl")) {
                                C111905Mh c111905Mh2 = C5NL.A00;
                                C112075My c112075MyA01 = null;
                                C5NN c5nnA00 = null;
                                int iA0C2 = 1;
                                boolean zA0R2 = false;
                                boolean zA0R3 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D3 = c7bf.A0D(C5NL.A00);
                                    if (iA0D3 == 0) {
                                        strA0G2 = c7bf.A0G();
                                    } else if (iA0D3 == 1) {
                                        c5nnA00 = AbstractC112015Ms.A00(c111875Me, c7bf);
                                    } else if (iA0D3 == 2) {
                                        c112075MyA01 = AbstractC112015Ms.A02(c111875Me, c7bf);
                                    } else if (iA0D3 == 3) {
                                        zA0R2 = c7bf.A0R();
                                    } else if (iA0D3 == 4) {
                                        iA0C2 = c7bf.A0C();
                                    } else if (iA0D3 != 5) {
                                        c7bf.A0M();
                                        c7bf.A0N();
                                    } else {
                                        zA0R3 = c7bf.A0R();
                                    }
                                }
                                if (c112075MyA01 == null) {
                                    c112075MyA01 = A01();
                                }
                                Path.FillType fillType = iA0C2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                                C5NO c5no = new C5NO();
                                c5no.A03 = strA0G2;
                                c5no.A04 = zA0R2;
                                c5no.A00 = fillType;
                                c5no.A01 = c5nnA00;
                                c5no.A02 = c112075MyA01;
                                c5no.A05 = zA0R3;
                                c158417bp = c5no;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3295:
                            if (strA0G7.equals("gf")) {
                                C111905Mh c111905Mh3 = C7WS.A00;
                                Path.FillType fillType2 = Path.FillType.WINDING;
                                C112075My c112075MyA012 = null;
                                Integer num2 = null;
                                C51570Ovc c51570OvcA00 = null;
                                C51571Ovd c51571OvdA022 = null;
                                C51571Ovd c51571OvdA023 = null;
                                boolean zA0R4 = false;
                                while (c7bf.A0Q()) {
                                    switch (c7bf.A0D(C7WS.A01)) {
                                        case 0:
                                            strA0G3 = c7bf.A0G();
                                            break;
                                        case 1:
                                            c7bf.A0J();
                                            int iA0C3 = -1;
                                            while (c7bf.A0Q()) {
                                                int iA0D4 = c7bf.A0D(C7WS.A00);
                                                if (iA0D4 == 0) {
                                                    iA0C3 = c7bf.A0C();
                                                } else if (iA0D4 != 1) {
                                                    c7bf.A0M();
                                                    c7bf.A0N();
                                                } else {
                                                    c51570OvcA00 = A00(c111875Me, c7bf, iA0C3);
                                                }
                                            }
                                            c7bf.A0L();
                                            break;
                                        case 2:
                                            c112075MyA012 = AbstractC112015Ms.A02(c111875Me, c7bf);
                                            break;
                                        case 3:
                                            if (c7bf.A0C() != 1) {
                                                num2 = C0RG.A01;
                                                break;
                                            } else {
                                                num2 = C0RG.A00;
                                                break;
                                            }
                                        case 4:
                                            c51571OvdA022 = A02(c111875Me, c7bf);
                                            break;
                                        case 5:
                                            c51571OvdA023 = A02(c111875Me, c7bf);
                                            break;
                                        case 6:
                                            if (c7bf.A0C() != 1) {
                                                fillType2 = Path.FillType.EVEN_ODD;
                                                break;
                                            } else {
                                                fillType2 = Path.FillType.WINDING;
                                                break;
                                            }
                                        case 7:
                                            zA0R4 = c7bf.A0R();
                                            break;
                                        default:
                                            c7bf.A0M();
                                            c7bf.A0N();
                                            break;
                                    }
                                }
                                if (c112075MyA012 == null) {
                                    c112075MyA012 = A01();
                                }
                                R1G r1g = new R1G();
                                r1g.A05 = num2;
                                r1g.A00 = fillType2;
                                r1g.A01 = c51570OvcA00;
                                r1g.A02 = c112075MyA012;
                                r1g.A04 = c51571OvdA022;
                                r1g.A03 = c51571OvdA023;
                                r1g.A06 = strA0G3;
                                r1g.A07 = zA0R4;
                                c158417bp = r1g;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3307:
                            if (strA0G7.equals("gr")) {
                                C111905Mh c111905Mh4 = C5ND.A00;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                String strA0G8 = null;
                                boolean zA0R5 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D5 = c7bf.A0D(C5ND.A00);
                                    if (iA0D5 == 0) {
                                        strA0G8 = c7bf.A0G();
                                    } else if (iA0D5 == 1) {
                                        zA0R5 = c7bf.A0R();
                                    } else if (iA0D5 != 2) {
                                        c7bf.A0N();
                                    } else {
                                        c7bf.A0I();
                                        while (c7bf.A0Q()) {
                                            InterfaceC161927hu interfaceC161927huA03 = A03(c111875Me, c7bf);
                                            if (interfaceC161927huA03 != null) {
                                                arrayListA0t.add(interfaceC161927huA03);
                                            }
                                        }
                                        c7bf.A0K();
                                    }
                                }
                                interfaceC161927huA00 = new C5NK(strA0G8, arrayListA0t, zA0R5);
                            } else {
                                QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            }
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3308:
                            if (strA0G7.equals("gs")) {
                                C111905Mh c111905Mh5 = C7XB.A00;
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                String strA0G9 = null;
                                Integer num3 = null;
                                C51570Ovc c51570OvcA002 = null;
                                C51571Ovd c51571OvdA024 = null;
                                C51571Ovd c51571OvdA025 = null;
                                Integer numA04 = null;
                                Integer numA042 = null;
                                float fA0B = 0.0f;
                                C5N0 c5n0 = null;
                                boolean zA0R6 = false;
                                C112075My c112075MyA013 = null;
                                while (c7bf.A0Q()) {
                                    switch (c7bf.A0D(C7XB.A02)) {
                                        case 0:
                                            strA0G9 = c7bf.A0G();
                                            break;
                                        case 1:
                                            c7bf.A0J();
                                            int iA0C4 = -1;
                                            while (c7bf.A0Q()) {
                                                int iA0D6 = c7bf.A0D(C7XB.A01);
                                                if (iA0D6 == 0) {
                                                    iA0C4 = c7bf.A0C();
                                                } else if (iA0D6 != 1) {
                                                    c7bf.A0M();
                                                    c7bf.A0N();
                                                } else {
                                                    c51570OvcA002 = A00(c111875Me, c7bf, iA0C4);
                                                }
                                            }
                                            c7bf.A0L();
                                            break;
                                        case 2:
                                            c112075MyA013 = AbstractC112015Ms.A02(c111875Me, c7bf);
                                            break;
                                        case 3:
                                            if (c7bf.A0C() != 1) {
                                                num3 = C0RG.A01;
                                                break;
                                            } else {
                                                num3 = C0RG.A00;
                                                break;
                                            }
                                        case 4:
                                            c51571OvdA024 = A02(c111875Me, c7bf);
                                            break;
                                        case 5:
                                            c51571OvdA025 = A02(c111875Me, c7bf);
                                            break;
                                        case 6:
                                            c5n0A012 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                            break;
                                        case 7:
                                            numA04 = A04(c7bf);
                                            break;
                                        case 8:
                                            numA042 = A04(c7bf);
                                            break;
                                        case 9:
                                            fA0B = (float) c7bf.A0B();
                                            break;
                                        case 10:
                                            zA0R6 = c7bf.A0R();
                                            break;
                                        case 11:
                                            c7bf.A0I();
                                            while (c7bf.A0Q()) {
                                                c7bf.A0J();
                                                String strA0G10 = null;
                                                C5N0 c5n0A014 = null;
                                                while (c7bf.A0Q()) {
                                                    int iA0D7 = c7bf.A0D(C7XB.A00);
                                                    if (iA0D7 == 0) {
                                                        strA0G10 = c7bf.A0G();
                                                    } else if (iA0D7 != 1) {
                                                        c7bf.A0M();
                                                        c7bf.A0N();
                                                    } else {
                                                        c5n0A014 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                                    }
                                                }
                                                c7bf.A0L();
                                                if (strA0G10.equals(MDq.__redex_internal_original_name)) {
                                                    c5n0 = c5n0A014;
                                                } else if (strA0G10.equals("d") || strA0G10.equals("g")) {
                                                    arrayListA0t2.add(c5n0A014);
                                                }
                                            }
                                            c7bf.A0K();
                                            if (arrayListA0t2.size() != 1) {
                                                break;
                                            } else {
                                                arrayListA0t2.add(arrayListA0t2.get(0));
                                                break;
                                            }
                                        default:
                                            c7bf.A0M();
                                            c7bf.A0N();
                                            break;
                                    }
                                }
                                if (c112075MyA013 == null) {
                                    c112075MyA013 = A01();
                                }
                                R1J r1j = new R1J();
                                r1j.A0A = strA0G9;
                                r1j.A08 = num3;
                                r1j.A03 = c51570OvcA002;
                                r1j.A04 = c112075MyA013;
                                r1j.A06 = c51571OvdA024;
                                r1j.A05 = c51571OvdA025;
                                r1j.A02 = c5n0A012;
                                r1j.A07 = numA04;
                                r1j.A09 = numA042;
                                r1j.A00 = fA0B;
                                r1j.A0B = arrayListA0t2;
                                r1j.A01 = c5n0;
                                r1j.A0C = zA0R6;
                                c158417bp = r1j;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3488:
                            if (strA0G7.equals("mm")) {
                                C111905Mh c111905Mh6 = AbstractC156607Vu.A00;
                                boolean zA0R7 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D8 = c7bf.A0D(AbstractC156607Vu.A00);
                                    if (iA0D8 == 0) {
                                        c7bf.A0G();
                                    } else if (iA0D8 == 1) {
                                        int iA0C5 = c7bf.A0C();
                                        if (iA0C5 != 1) {
                                            if (iA0C5 == 2) {
                                                num = C0RG.A01;
                                            } else if (iA0C5 == 3) {
                                                num = C0RG.A0C;
                                            } else if (iA0C5 == 4) {
                                                num = C0RG.A0N;
                                            } else if (iA0C5 == 5) {
                                                num = C0RG.A0Y;
                                            }
                                        }
                                        num = C0RG.A00;
                                    } else if (iA0D8 != 2) {
                                        c7bf.A0M();
                                        c7bf.A0N();
                                    } else {
                                        zA0R7 = c7bf.A0R();
                                    }
                                }
                                R1K r1k = new R1K();
                                r1k.A00 = num;
                                r1k.A01 = zA0R7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = r1k;
                                c111875Me.A02("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                            }
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3633:
                            if (strA0G7.equals("rc")) {
                                C111905Mh c111905Mh7 = AbstractC156627Vw.A00;
                                C5N0 c5n0A015 = null;
                                InterfaceC164097lZ interfaceC164097lZA012 = null;
                                C51571Ovd c51571OvdA026 = null;
                                boolean zA0R8 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D9 = c7bf.A0D(AbstractC156627Vw.A00);
                                    if (iA0D9 == 0) {
                                        strA0G4 = c7bf.A0G();
                                    } else if (iA0D9 == 1) {
                                        interfaceC164097lZA012 = C5N1.A01(c111875Me, c7bf);
                                    } else if (iA0D9 == 2) {
                                        c51571OvdA026 = A02(c111875Me, c7bf);
                                    } else if (iA0D9 == 3) {
                                        c5n0A015 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                    } else if (iA0D9 != 4) {
                                        c7bf.A0N();
                                    } else {
                                        zA0R8 = c7bf.A0R();
                                    }
                                }
                                R1L r1l = new R1L();
                                r1l.A03 = strA0G4;
                                r1l.A01 = interfaceC164097lZA012;
                                r1l.A02 = c51571OvdA026;
                                r1l.A00 = c5n0A015;
                                r1l.A04 = zA0R8;
                                c158417bp = r1l;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3634:
                            if (strA0G7.equals("rd")) {
                                C111905Mh c111905Mh8 = AbstractC156647Vy.A00;
                                C158407bo c158407bo = null;
                                boolean zA0R9 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D10 = c7bf.A0D(AbstractC156647Vy.A00);
                                    if (iA0D10 == 0) {
                                        c7bf.A0G();
                                    } else if (iA0D10 == 1) {
                                        c5n0A013 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                    } else if (iA0D10 != 2) {
                                        c7bf.A0N();
                                    } else {
                                        zA0R9 = c7bf.A0R();
                                    }
                                }
                                if (!zA0R9) {
                                    c158407bo = new C158407bo();
                                    c158407bo.A00 = c5n0A013;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                interfaceC161927huA00 = c158407bo;
                            }
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3646:
                            if (strA0G7.equals("rp")) {
                                C111905Mh c111905Mh9 = AbstractC156637Vx.A00;
                                C5N0 c5n0A016 = null;
                                C5N0 c5n0A017 = null;
                                C5N9 c5n9A00 = null;
                                boolean zA0R10 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D11 = c7bf.A0D(AbstractC156637Vx.A00);
                                    if (iA0D11 == 0) {
                                        strA0G5 = c7bf.A0G();
                                    } else if (iA0D11 == 1) {
                                        c5n0A016 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                    } else if (iA0D11 == 2) {
                                        c5n0A017 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                    } else if (iA0D11 == 3) {
                                        c5n9A00 = AbstractC112005Mr.A00(c111875Me, c7bf);
                                    } else if (iA0D11 != 4) {
                                        c7bf.A0N();
                                    } else {
                                        zA0R10 = c7bf.A0R();
                                    }
                                }
                                R1F r1f = new R1F();
                                r1f.A03 = strA0G5;
                                r1f.A00 = c5n0A016;
                                r1f.A01 = c5n0A017;
                                r1f.A02 = c5n9A00;
                                r1f.A04 = zA0R10;
                                c158417bp = r1f;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3669:
                            if (strA0G7.equals("sh")) {
                                C111905Mh c111905Mh10 = C5NE.A00;
                                String strA0G11 = null;
                                int iA0C6 = 0;
                                boolean zA0R11 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D12 = c7bf.A0D(C5NE.A00);
                                    if (iA0D12 == 0) {
                                        strA0G11 = c7bf.A0G();
                                    } else if (iA0D12 == 1) {
                                        iA0C6 = c7bf.A0C();
                                    } else if (iA0D12 == 2) {
                                        c5ni = new C5NI(AbstractC112035Mu.A00(c111875Me, C5NF.A00, c7bf, AbstractC111935Mk.A00(), false));
                                    } else if (iA0D12 != 3) {
                                        c7bf.A0N();
                                    } else {
                                        zA0R11 = c7bf.A0R();
                                    }
                                }
                                C5NJ c5nj = new C5NJ();
                                c5nj.A02 = strA0G11;
                                c5nj.A00 = iA0C6;
                                c5nj.A01 = c5ni;
                                c5nj.A03 = zA0R11;
                                c158417bp = c5nj;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3679:
                            if (strA0G7.equals("sr")) {
                                C111905Mh c111905Mh11 = AbstractC156617Vv.A00;
                                boolean zA1P2 = AnonymousClass001.A1P(iA0C, 3);
                                Integer num4 = null;
                                C5N0 c5n0A018 = null;
                                InterfaceC164097lZ interfaceC164097lZA013 = null;
                                C5N0 c5n0A019 = null;
                                C5N0 c5n0A0110 = null;
                                C5N0 c5n0A0111 = null;
                                C5N0 c5n0A0112 = null;
                                C5N0 c5n0A0113 = null;
                                boolean zA0R12 = false;
                                while (c7bf.A0Q()) {
                                    switch (c7bf.A0D(AbstractC156617Vv.A00)) {
                                        case 0:
                                            strA0G6 = c7bf.A0G();
                                            break;
                                        case 1:
                                            int iA0C7 = c7bf.A0C();
                                            Integer[] numArrA00 = C0RG.A00(2);
                                            int length = numArrA00.length;
                                            while (true) {
                                                if (i >= length) {
                                                    num4 = null;
                                                    break;
                                                } else {
                                                    num4 = numArrA00[i];
                                                    i = (1 - num4.intValue() != 0 ? 1 : 2) != iA0C7 ? i + 1 : 0;
                                                }
                                            }
                                            break;
                                        case 2:
                                            c5n0A018 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                            break;
                                        case 3:
                                            interfaceC164097lZA013 = C5N1.A01(c111875Me, c7bf);
                                            break;
                                        case 4:
                                            c5n0A019 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                            break;
                                        case 5:
                                            c5n0A0111 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                            break;
                                        case 6:
                                            c5n0A0113 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                            break;
                                        case 7:
                                            c5n0A0110 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                            break;
                                        case 8:
                                            c5n0A0112 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                            break;
                                        case 9:
                                            zA0R12 = c7bf.A0R();
                                            break;
                                        case 10:
                                            zA1P2 = AnonymousClass001.A1P(c7bf.A0C(), 3);
                                            break;
                                        default:
                                            c7bf.A0M();
                                            c7bf.A0N();
                                            break;
                                    }
                                }
                                R1I r1i = new R1I();
                                r1i.A08 = strA0G6;
                                r1i.A07 = num4;
                                r1i.A04 = c5n0A018;
                                r1i.A06 = interfaceC164097lZA013;
                                r1i.A05 = c5n0A019;
                                r1i.A00 = c5n0A0110;
                                r1i.A02 = c5n0A0111;
                                r1i.A01 = c5n0A0112;
                                r1i.A03 = c5n0A0113;
                                r1i.A09 = zA0R12;
                                r1i.A0A = zA1P2;
                                c158417bp = r1i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3681:
                            if (strA0G7.equals("st")) {
                                C111905Mh c111905Mh12 = C7WT.A00;
                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                String strA0G12 = null;
                                C5N0 c5n02 = null;
                                C5NN c5nnA002 = null;
                                C5N0 c5n0A0114 = null;
                                C112075My c112075MyA014 = null;
                                float fA0B2 = 0.0f;
                                boolean zA0R13 = false;
                                Integer numA043 = null;
                                Integer numA044 = null;
                                while (c7bf.A0Q()) {
                                    switch (c7bf.A0D(C7WT.A01)) {
                                        case 0:
                                            strA0G12 = c7bf.A0G();
                                            break;
                                        case 1:
                                            c5nnA002 = AbstractC112015Ms.A00(c111875Me, c7bf);
                                            break;
                                        case 2:
                                            c5n0A0114 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                            break;
                                        case 3:
                                            c112075MyA014 = AbstractC112015Ms.A02(c111875Me, c7bf);
                                            break;
                                        case 4:
                                            numA043 = A04(c7bf);
                                            break;
                                        case 5:
                                            numA044 = A04(c7bf);
                                            break;
                                        case 6:
                                            fA0B2 = (float) c7bf.A0B();
                                            break;
                                        case 7:
                                            zA0R13 = c7bf.A0R();
                                            break;
                                        case 8:
                                            c7bf.A0I();
                                            while (c7bf.A0Q()) {
                                                c7bf.A0J();
                                                String strA0G13 = null;
                                                C5N0 c5n0A0115 = null;
                                                while (c7bf.A0Q()) {
                                                    int iA0D13 = c7bf.A0D(C7WT.A00);
                                                    if (iA0D13 == 0) {
                                                        strA0G13 = c7bf.A0G();
                                                    } else if (iA0D13 != 1) {
                                                        c7bf.A0M();
                                                        c7bf.A0N();
                                                    } else {
                                                        c5n0A0115 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                                    }
                                                }
                                                c7bf.A0L();
                                                switch (strA0G13.hashCode()) {
                                                    case 100:
                                                        str = "d";
                                                        if (!strA0G13.equals(str)) {
                                                            arrayListA0t3.add(c5n0A0115);
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 103:
                                                        str = "g";
                                                        if (!strA0G13.equals(str)) {
                                                        }
                                                        break;
                                                    case 111:
                                                        if (!strA0G13.equals(MDq.__redex_internal_original_name)) {
                                                            break;
                                                        } else {
                                                            c5n02 = c5n0A0115;
                                                            break;
                                                        }
                                                }
                                            }
                                            c7bf.A0K();
                                            if (arrayListA0t3.size() != 1) {
                                                break;
                                            } else {
                                                arrayListA0t3.add(arrayListA0t3.get(0));
                                                break;
                                            }
                                        default:
                                            c7bf.A0N();
                                            break;
                                    }
                                }
                                if (c112075MyA014 == null) {
                                    c112075MyA014 = A01();
                                }
                                if (numA043 == null) {
                                    numA043 = C0RG.A00;
                                }
                                if (numA044 == null) {
                                    numA044 = C0RG.A00;
                                }
                                R1H r1h = new R1H();
                                r1h.A07 = strA0G12;
                                r1h.A02 = c5n02;
                                r1h.A08 = arrayListA0t3;
                                r1h.A01 = c5nnA002;
                                r1h.A04 = c112075MyA014;
                                r1h.A03 = c5n0A0114;
                                r1h.A05 = numA043;
                                r1h.A06 = numA044;
                                r1h.A00 = fA0B2;
                                r1h.A09 = zA0R13;
                                c158417bp = r1h;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3705:
                            if (strA0G7.equals("tm")) {
                                C111905Mh c111905Mh13 = AbstractC156657Vz.A00;
                                Integer num5 = null;
                                C5N0 c5n0A0116 = null;
                                C5N0 c5n0A0117 = null;
                                boolean zA0R14 = false;
                                while (c7bf.A0Q()) {
                                    int iA0D14 = c7bf.A0D(AbstractC156657Vz.A00);
                                    if (iA0D14 == 0) {
                                        c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                    } else if (iA0D14 == 1) {
                                        c5n0A0116 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                    } else if (iA0D14 == 2) {
                                        c5n0A0117 = AbstractC112015Ms.A01(c111875Me, c7bf, false);
                                    } else if (iA0D14 == 3) {
                                        c7bf.A0G();
                                    } else if (iA0D14 == 4) {
                                        int iA0C8 = c7bf.A0C();
                                        if (iA0C8 == 1) {
                                            num5 = C0RG.A00;
                                        } else {
                                            if (iA0C8 != 2) {
                                                throw AbstractC10760Rg.A03("Unknown trim path type ", iA0C8);
                                            }
                                            num5 = C0RG.A01;
                                        }
                                    } else if (iA0D14 != 5) {
                                        c7bf.A0N();
                                    } else {
                                        zA0R14 = c7bf.A0R();
                                    }
                                }
                                C158417bp c158417bp2 = new C158417bp();
                                c158417bp2.A03 = num5;
                                c158417bp2.A02 = c5n0A01;
                                c158417bp2.A00 = c5n0A0116;
                                c158417bp2.A01 = c5n0A0117;
                                c158417bp2.A04 = zA0R14;
                                c158417bp = c158417bp2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC161927huA00 = c158417bp;
                                while (c7bf.A0Q()) {
                                }
                                c7bf.A0L();
                                return interfaceC161927huA00;
                            }
                            QSc.A00(AbstractC10760Rg.A0Z("Unknown shape type ", strA0G7));
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                        case 3710:
                            if (strA0G7.equals("tr")) {
                                interfaceC161927huA00 = AbstractC112005Mr.A00(c111875Me, c7bf);
                            }
                            while (c7bf.A0Q()) {
                            }
                            c7bf.A0L();
                            return interfaceC161927huA00;
                    }
                }
            } else if (iA0D != 1) {
                c7bf.A0M();
                c7bf.A0N();
            } else {
                iA0C = c7bf.A0C();
            }
        }
        return null;
    }

    public static Integer A04(C7BF c7bf) {
        return C0RG.A00(3)[c7bf.A0C() - 1];
    }
}
