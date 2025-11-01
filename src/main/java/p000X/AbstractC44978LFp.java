package p000X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* renamed from: X.LFp */
/* loaded from: classes9.dex */
public abstract class AbstractC44978LFp {
    public static final int A00(HTZ htz, int i) {
        String str;
        StringBuilder sbA0k;
        String string = htz.getString(i);
        float fA02 = 4.0f;
        if (string != null) {
            try {
                fA02 = AbstractC22737Aql.A02(string);
            } catch (C39712Ith unused) {
                if (i == 35) {
                    str = "bottom";
                } else if (i == 36) {
                    str = "left";
                } else if (i == 38) {
                    str = "right";
                } else {
                    if (i != 40) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Invalid BottomSheetMargin prop constant: ");
                        sbA0k.append(i);
                        AbstractC36971HgL.A02("BloksCdsOpenScreenConfig", sbA0k.toString());
                        return 0;
                    }
                    str = "top";
                }
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Invalid format for bottom-sheet-margin prop ");
                sbA0k.append(str);
                sbA0k.append(" : ");
                sbA0k.append(string);
                AbstractC36971HgL.A02("BloksCdsOpenScreenConfig", sbA0k.toString());
                return 0;
            }
        }
        return (int) fA02;
    }

    @NeverInline
    public static final ColorData A01(HTZ htz) {
        if (htz == null) {
            return null;
        }
        return new ColorData(AbstractC22737Aql.A08(htz.A0G(), 16777215), AbstractC22737Aql.A08(htz.A0E(), 16777215));
    }

    public static final ColorData A02(HTZ htz) {
        if (htz == null) {
            return null;
        }
        return new ColorData(AbstractC22737Aql.A08(htz.A0G(), -1728053248), AbstractC22737Aql.A08(htz.A0E(), -1728053248));
    }

    public static final LG4 A03() {
        EnumC44982LFw enumC44982LFw = LG4.A0c;
        C24750yX.A0G(enumC44982LFw, 1);
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LFq lFq = LG4.A0b;
        MJA mja = LG4.A0Y;
        MJ6 mj6 = LG4.A0a;
        LEA lea = LG4.A0Z;
        C24750yX.A0G(lea, 1);
        if (HY6.A00.DE9()) {
            lea = LEA.A04;
        }
        return new LG4(null, null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, mja, null, lea, mj6, lFq, enumC44982LFw, null, enumC39955Ixc, null, null, null, null, null, 16542, false, false, false, false, false, false, false, false, false, false, false, false, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LG4 A04(C36624HaZ c36624HaZ, HTZ htz) {
        Integer num;
        Integer num2;
        Integer num3;
        if (htz != null) {
            int i = htz.A05;
            if (i == 14059) {
                boolean z = htz.getBoolean(36, false);
                String strA11 = AbstractC22357AkI.A11(htz, "FULL_SHEET", 40);
                try {
                    if (strA11.equals("FULL_SHEET")) {
                        num2 = C0RG.A00;
                    } else {
                        if (!strA11.equals("HALF_SHEET")) {
                            throw AnonymousClass001.A0L(strA11);
                        }
                        num2 = C0RG.A01;
                    }
                } catch (IllegalArgumentException e) {
                    AbstractC36971HgL.A03(LG4.A0d, e);
                    num2 = C0RG.A00;
                }
                String strA112 = AbstractC22357AkI.A11(htz, "NEVER_ANIMATED", 46);
                try {
                    if (strA112.equals("ALWAYS_ANIMATED")) {
                        num3 = C0RG.A00;
                    } else if (strA112.equals("DISABLED")) {
                        num3 = C0RG.A01;
                    } else if (strA112.equals("NEVER_ANIMATED")) {
                        num3 = C0RG.A0C;
                    } else {
                        if (!strA112.equals("ONLY_ANIMATED_WHILE_LOADING")) {
                            throw AnonymousClass001.A0L(strA112);
                        }
                        num3 = C0RG.A0N;
                    }
                } catch (IllegalArgumentException e2) {
                    AbstractC36971HgL.A03(LG4.A0d, e2);
                    num3 = C0RG.A0C;
                }
                InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(42);
                LFq lFq = z ? LFq.A04 : LFq.A05;
                EnumC44982LFw enumC44982LFw = num2 == C0RG.A00 ? EnumC44982LFw.A08 : EnumC44982LFw.A09;
                int iIntValue = num3.intValue();
                MJA mja = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 3 ? MJA.A07 : MJA.A05 : MJA.A06 : MJA.A03;
                CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = new CdsOpenScreenCallerDismissCallback(new C49949O5k(c36624HaZ, interfaceC44543KyPAnO));
                EnumC44982LFw enumC44982LFw2 = LG4.A0c;
                EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                MJ6 mj6 = MJ6.A03;
                LEA lea = LEA.A03;
                if (HY6.A00.DE9()) {
                    lea = LEA.A04;
                }
                return new LG4(null, EnumC36980HgU.A02, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, mja, null, lea, mj6, lFq, enumC44982LFw, cdsOpenScreenCallerDismissCallback, enumC39955Ixc, null, null, null, null, null, 16542, false, false, false, false, false, false, false, A05(enumC44982LFw, false), false, false, false, false, false);
            }
            if (i == 16085) {
                String strA113 = AbstractC22357AkI.A11(htz, "auto", 36);
                EnumEntries enumEntries = LFq.A01;
                LFq lFqA00 = AbstractC44979LFr.A00(strA113);
                String strA114 = AbstractC22357AkI.A11(htz, "full_sheet", 38);
                EnumEntries enumEntries2 = EnumC44982LFw.A01;
                EnumC44982LFw enumC44982LFwA00 = AbstractC44983LFx.A00(strA114);
                String strA115 = AbstractC22357AkI.A11(htz, "static", 35);
                EnumEntries enumEntries3 = MJA.A01;
                MJA mjaA00 = AbstractC47442MiC.A00(strA115);
                String strA116 = AbstractC22357AkI.A11(htz, "auto", 43);
                EnumEntries enumEntries4 = MJ6.A01;
                MJ6 mj6A00 = AbstractC47444MiE.A00(strA116);
                ColorData colorDataA02 = A02(htz.B0l(55));
                EnumC36980HgU enumC36980HgUA00 = AbstractC36981HgV.A00(AbstractC22357AkI.A11(htz, "default", 45));
                EnumC36980HgU enumC36980HgUA002 = AbstractC36981HgV.A00(AbstractC22357AkI.A11(htz, "default", 61));
                ColorData colorDataA01 = A01(htz.B0l(57));
                HTZ htzB0l = htz.B0l(58);
                CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = htzB0l == null ? null : new CdsOpenScreenConfig$BottomSheetMargins(A00(htzB0l, 36), A00(htzB0l, 40), A00(htzB0l, 38), A00(htzB0l, 35));
                InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(40);
                boolean z2 = htz.getBoolean(48, false);
                boolean z3 = htz.getBoolean(65, false);
                boolean z4 = htz.getBoolean(67, false);
                CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback2 = new CdsOpenScreenCallerDismissCallback(new C49949O5k(c36624HaZ, interfaceC44543KyPAnO2));
                EnumC44982LFw enumC44982LFw3 = LG4.A0c;
                EnumC39955Ixc enumC39955Ixc2 = EnumC39955Ixc.A02;
                LEA lea2 = LEA.A03;
                if ((cdsOpenScreenConfig$BottomSheetMargins == null || (cdsOpenScreenConfig$BottomSheetMargins.A01 == 0 && cdsOpenScreenConfig$BottomSheetMargins.A03 == 0 && cdsOpenScreenConfig$BottomSheetMargins.A02 == 0 && cdsOpenScreenConfig$BottomSheetMargins.A00 == 0)) && HY6.A00.DE9()) {
                    lea2 = LEA.A04;
                }
                return new LG4(enumC36980HgUA00, enumC36980HgUA002, colorDataA02, colorDataA01, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, mjaA00, cdsOpenScreenConfig$BottomSheetMargins, lea2, mj6A00, lFqA00, enumC44982LFwA00, cdsOpenScreenCallerDismissCallback2, enumC39955Ixc2, null, null, null, null, null, 16542, z2, z3, false, false, false, false, false, A05(enumC44982LFwA00, false), false, false, false, z4, false);
            }
            if (i == 16542) {
                String string = htz.getString(35);
                String str = string != null ? string : "full_sheet";
                EnumEntries enumEntries5 = EnumC44982LFw.A01;
                EnumC44982LFw enumC44982LFwA002 = AbstractC44983LFx.A00(str);
                String string2 = htz.getString(38);
                String str2 = string2 != null ? string2 : "auto";
                EnumEntries enumEntries6 = LFq.A01;
                LFq lFqA002 = AbstractC44979LFr.A00(str2);
                String string3 = htz.getString(40);
                String str3 = string3 != null ? string3 : "adjust_pan";
                int iHashCode = str3.hashCode();
                int i2 = 32;
                if (iHashCode != -1009740956) {
                    if (iHashCode == -205076707 && str3.equals("adjust_nothing")) {
                        i2 = 48;
                    }
                } else if (str3.equals("adjust_resize")) {
                    i2 = 16;
                }
                String string4 = htz.getString(41);
                EnumC36980HgU enumC36980HgUA003 = AbstractC36981HgV.A00(string4 != null ? string4 : "default");
                ColorData colorDataA022 = A02(htz.B0l(52));
                ColorData colorDataA012 = A01(htz.B0l(54));
                boolean z5 = htz.getBoolean(61, false);
                String string5 = htz.getString(62);
                if (string5 != null) {
                    switch (string5.hashCode()) {
                        case -1023567918:
                            if (!string5.equals("animate_resize")) {
                                num = null;
                                break;
                            } else {
                                num = C0RG.A00;
                                break;
                            }
                        case 3387192:
                            if (string5.equals("none")) {
                                num = C0RG.A0N;
                                break;
                            }
                            break;
                        case 1140656386:
                            if (string5.equals("immediate_resize")) {
                                num = C0RG.A01;
                                break;
                            }
                            break;
                        case 1976678381:
                            if (string5.equals("adjust_pan")) {
                                num = C0RG.A0C;
                                break;
                            }
                            break;
                    }
                }
                boolean z6 = htz.getBoolean(63, false);
                boolean z7 = htz.getBoolean(67, false);
                boolean z8 = htz.getBoolean(65, false);
                InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(68);
                L9C l9c = interfaceC44543KyPAnO3 != null ? new L9C(interfaceC44543KyPAnO3, 7) : null;
                EnumC39955Ixc enumC39955Ixc3 = EnumC39955Ixc.A02;
                MJA mja2 = MJA.A07;
                MJ6 mj62 = MJ6.A03;
                EnumC44982LFw enumC44982LFw4 = LG4.A0c;
                LEA lea3 = LEA.A03;
                if (HY6.A00.DE9()) {
                    lea3 = LEA.A04;
                }
                return new LG4(enumC36980HgUA003, EnumC36980HgU.A02, colorDataA022, colorDataA012, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, mja2, null, lea3, mj62, lFqA002, enumC44982LFwA002, null, enumC39955Ixc3, null, Integer.valueOf(i2), num, null, l9c, 16542, false, false, false, false, false, z5, false, A05(enumC44982LFwA002, z6), false, z7, z8, false, false);
            }
            String str4 = LG4.A0d;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error matching OpenCDSSCreenConfig from options styleId: ");
            AbstractC36971HgL.A02(str4, AnonymousClass001.A0b(htz.B0l(132), sbA0k));
        }
        return A03();
    }

    public static final boolean A05(EnumC44982LFw enumC44982LFw, boolean z) {
        return z || !(!HY6.A00.DE9() || enumC44982LFw.fullScreenStyle || enumC44982LFw == EnumC44982LFw.A08);
    }
}
