package p000X;

/* loaded from: classes9.dex */
public abstract class MaD {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(String str) {
        switch (str.hashCode()) {
            case -1009740956:
                if (str.equals("adjust_resize")) {
                    return 16;
                }
                AbstractC36971HgL.A02("WindowSoftInputUtils", AbstractC10760Rg.A0k("Unexpected soft input mode ", str, "; using default instead"));
                return 32;
            case -205076707:
                if (str.equals("adjust_nothing")) {
                    return 48;
                }
                AbstractC36971HgL.A02("WindowSoftInputUtils", AbstractC10760Rg.A0k("Unexpected soft input mode ", str, "; using default instead"));
                return 32;
            case 1976678381:
                if (!str.equals("adjust_pan")) {
                    AbstractC36971HgL.A02("WindowSoftInputUtils", AbstractC10760Rg.A0k("Unexpected soft input mode ", str, "; using default instead"));
                }
                return 32;
        }
    }
}
