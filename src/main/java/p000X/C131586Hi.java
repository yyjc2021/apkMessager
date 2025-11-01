package p000X;

/* renamed from: X.6Hi */
/* loaded from: classes4.dex */
public final class C131586Hi {
    public final C273418w A00 = C273518x.A00(16518);

    public static final EnumC77263iL A00(C2M9 c2m9) {
        int iOrdinal = c2m9.ordinal();
        return iOrdinal != 12 ? iOrdinal != 13 ? iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 23 ? EnumC77263iL.A0L : EnumC77263iL.A0E : EnumC77263iL.A0C : EnumC77263iL.A0G : EnumC77263iL.A02 : EnumC77263iL.A03;
    }

    public static final C9ZX A01(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return C9ZX.UNKNOWN;
        }
        if (iIntValue == 1) {
            return C9ZX.CREATE_STICKER_SHEET;
        }
        if (iIntValue == 2) {
            return C9ZX.CUTOUT_SELECTION_SHEET;
        }
        if (iIntValue == 3) {
            return C9ZX.MONTAGE_EDITOR_SHEET;
        }
        if (iIntValue == 4) {
            return C9ZX.NEW_BADGE;
        }
        throw C18N.A16();
    }

    public void A02(C2M9 c2m9, Integer num, Integer num2, Integer num3, String str) {
        EnumC26025CNz enumC26025CNz;
        int i;
        AbstractC93764aE.A0k(1, num, num3, c2m9);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1844));
        if (c62112rgA0A.isSampled()) {
            EnumC77263iL enumC77263iLA00 = A00(c2m9);
            c62112rgA0A.A6X("thread_id", null);
            c62112rgA0A.A7f("creation_session_id", str);
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A5q(num2 != null ? A01(num2) : null, "view_name");
            switch (num.intValue()) {
                case 0:
                    enumC26025CNz = EnumC26025CNz.UNKNOWN;
                    break;
                case 1:
                    enumC26025CNz = EnumC26025CNz.CREATE_STICKER;
                    break;
                case 2:
                    enumC26025CNz = EnumC26025CNz.IMAGE;
                    break;
                case 3:
                    enumC26025CNz = EnumC26025CNz.CANCEL;
                    break;
                case 4:
                    enumC26025CNz = EnumC26025CNz.NEXT;
                    break;
                case 5:
                    enumC26025CNz = EnumC26025CNz.RESELECT;
                    break;
                case 6:
                    enumC26025CNz = EnumC26025CNz.SAVE;
                    break;
                case 7:
                    enumC26025CNz = EnumC26025CNz.SEND;
                    break;
                case 8:
                    enumC26025CNz = EnumC26025CNz.DRAWING;
                    break;
                case 9:
                    enumC26025CNz = EnumC26025CNz.TEXT;
                    break;
                case 10:
                    enumC26025CNz = EnumC26025CNz.STICKER;
                    break;
                case 11:
                    enumC26025CNz = EnumC26025CNz.ORIGINAL_STYLE;
                    break;
                case 12:
                    enumC26025CNz = EnumC26025CNz.FULL_STYLE;
                    break;
                default:
                    enumC26025CNz = EnumC26025CNz.OUTLINE_STYLE;
                    break;
            }
            c62112rgA0A.A5q(enumC26025CNz, "selected_item");
            int iIntValue = num3.intValue();
            if (iIntValue == 0) {
                i = 999;
            } else if (iIntValue == 1) {
                i = 17;
            } else if (iIntValue != 2) {
                i = 19;
                if (iIntValue != 3) {
                    i = 20;
                }
            } else {
                i = 18;
            }
            C62112rg.A07(c62112rgA0A, "major_entry_point", i);
            c62112rgA0A.Beo();
        }
    }

    public void A03(C2M9 c2m9, Integer num, Integer num2, String str) {
        int i;
        int iA04 = AbstractC93754aD.A04(num, num2, 1);
        C24750yX.A0G(c2m9, 3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1845));
        if (c62112rgA0A.isSampled()) {
            EnumC77263iL enumC77263iLA00 = A00(c2m9);
            c62112rgA0A.A6X("thread_id", null);
            c62112rgA0A.A7f("creation_session_id", str);
            AbstractC93734aB.A1K(enumC77263iLA00, c62112rgA0A);
            c62112rgA0A.A5q(A01(num), "view_name");
            int iIntValue = num2.intValue();
            if (iIntValue == 0) {
                i = 999;
            } else if (iIntValue == 1) {
                i = 17;
            } else if (iIntValue != iA04) {
                i = 19;
                if (iIntValue != 3) {
                    i = 20;
                }
            } else {
                i = 18;
            }
            C62112rg.A07(c62112rgA0A, "major_entry_point", i);
            c62112rgA0A.Beo();
        }
    }
}
