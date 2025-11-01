package p000X;

/* loaded from: classes8.dex */
public abstract class JCS {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e3  */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.2GO, X.4Cm] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(AbstractC37931I1b abstractC37931I1b, L02 l02) {
        String str;
        ?? r2;
        String str2;
        int[] iArrA01 = AbstractC41992JtN.A01(l02.BGX());
        if (iArrA01 != null) {
            String string = l02.getString(iArrA01[16]);
            if (string != null) {
                abstractC37931I1b.A0n(string);
            }
            L02 l02B0l = l02.B0l(-1);
            if (l02B0l == null) {
                int[] iArrA012 = AbstractC41992JtN.A01(l02.BGX());
                if (iArrA012 == null) {
                    abstractC37931I1b.A0k(null);
                    return;
                }
                String string2 = l02.getString(iArrA012[2]);
                str = string2 != null ? string2 : null;
                String strA00 = AbstractC40441JEk.A00(l02, iArrA012);
                boolean z = l02.getBoolean(iArrA012[4], false);
                if (z) {
                    abstractC37931I1b.A0p(true);
                }
                if (strA00 != null) {
                    abstractC37931I1b.A0m(strA00);
                }
                if (str != null) {
                    abstractC37931I1b.A0k(str);
                }
                String string3 = l02.getString(iArrA012[3]);
                if (string3 != null) {
                    boolean z2 = string3.equals("HEADER");
                    abstractC37931I1b.A0o(z2);
                    r2 = z;
                }
            } else {
                boolean z3 = l02B0l.getBoolean(45, false);
                String string4 = l02B0l.getString(44);
                String str3 = null;
                if (string4 != null) {
                    switch (string4.hashCode()) {
                        case -914144643:
                            if (string4.equals("TOGGLE_BUTTON")) {
                                str3 = "android.widget.ToggleButton";
                                break;
                            }
                            break;
                        case -834359255:
                            if (string4.equals("TAB_BAR")) {
                                str3 = "android.widget.TabWidget";
                                break;
                            }
                            break;
                        case 69775675:
                            str2 = "IMAGE";
                            if (string4.equals(str2)) {
                                str3 = "android.widget.ImageView";
                                break;
                            }
                            break;
                        case 917020342:
                            str2 = "IMAGE_BUTTON";
                            if (string4.equals(str2)) {
                            }
                            break;
                        case 1970608946:
                            if (string4.equals("BUTTON")) {
                                str3 = "android.widget.Button";
                                break;
                            }
                            break;
                    }
                }
                String strBGC = l02B0l.BGC(43, null);
                str = strBGC != null ? strBGC : null;
                if (z3) {
                    abstractC37931I1b.A0p(true);
                }
                if (str3 != null) {
                    abstractC37931I1b.A0m(str3);
                }
                if (str != null) {
                    abstractC37931I1b.A0k(str);
                }
                String string5 = l02B0l.getString(44);
                if (string5 != null) {
                    boolean z4 = string5.equals("HEADER");
                    abstractC37931I1b.A0o(z4);
                    r2 = 0;
                    if (l02B0l.getBoolean(45, false)) {
                        r2 = 1;
                    }
                }
            }
            AbstractC37931I1b.A02(abstractC37931I1b).A1B(r2);
        }
    }
}
