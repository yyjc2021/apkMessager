package p000X;

/* renamed from: X.GFc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34258GFc {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(int i) {
        C2B8 c2b8;
        if (i == 1) {
            c2b8 = C2B8.A0S;
        } else if (i == 11) {
            c2b8 = C2B8.A0O;
        } else if (i == 34) {
            c2b8 = C2B8.A0c;
        } else if (i != 5) {
            if (i == 6) {
                c2b8 = C2B8.A03;
            } else if (i == 38) {
                c2b8 = C2B8.A0f;
            } else if (i != 39) {
                switch (i) {
                    case 29:
                        c2b8 = C2B8.A0e;
                        break;
                    case 30:
                        c2b8 = C2B8.A0d;
                        break;
                    case 31:
                        c2b8 = C2B8.A0b;
                        break;
                    case 32:
                        c2b8 = C2B8.A0Y;
                        break;
                    default:
                        return "";
                }
            } else {
                c2b8 = C2B8.A0a;
            }
        }
        return c2b8._loggingName;
    }

    public static final boolean A01(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 9 || i == 10 || i == 18 || i == 38 || i == 39) {
            return true;
        }
        switch (i) {
        }
        return true;
    }
}
