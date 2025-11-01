package p000X;

/* renamed from: X.JUv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40843JUv {
    public final int A00(String str) {
        if (str == null) {
            return 3;
        }
        String strA04 = C24750yX.A04(str);
        switch (strA04.hashCode()) {
            case -1953166733:
                return strA04.equals("src_out") ? 7 : 3;
            case -1338968417:
                return strA04.equals("darken") ? 16 : 3;
            case -1322296865:
                return strA04.equals("dst_in") ? 6 : 3;
            case -1091287984:
                return strA04.equals("overlay") ? 15 : 3;
            case -907689876:
                return strA04.equals("screen") ? 14 : 3;
            case -894289568:
                return strA04.equals("src_in") ? 5 : 3;
            case -419044657:
                return strA04.equals("src_atop") ? 9 : 3;
            case 114148:
                return strA04.equals("src") ? 1 : 3;
            case 118875:
                return strA04.equals("xor") ? 11 : 3;
            case 94746189:
                return strA04.equals("clear") ? 0 : 3;
            case 170546239:
                return strA04.equals("lighten") ? 17 : 3;
            case 582803342:
                return strA04.equals("dst_atop") ? 10 : 3;
            case 583222030:
                return strA04.equals("dst_over") ? 4 : 3;
            case 653829668:
                return strA04.equals("multiply") ? 13 : 3;
            case 1958476244:
                return strA04.equals("dst_out") ? 8 : 3;
            default:
                return 3;
        }
    }
}
