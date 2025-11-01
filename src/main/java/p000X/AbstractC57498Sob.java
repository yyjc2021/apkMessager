package p000X;

/* renamed from: X.Sob, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57498Sob {
    public static final Integer A00(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equalsIgnoreCase("DDMM")) {
            return C0RG.A00;
        }
        if (str.equalsIgnoreCase("MMDD")) {
            return C0RG.A01;
        }
        if (str.equalsIgnoreCase("DDMMYYYY")) {
            return C0RG.A0C;
        }
        if (str.equalsIgnoreCase("MMYYYY")) {
            return C0RG.A0N;
        }
        if (str.equalsIgnoreCase("MMDDYYYY")) {
            return C0RG.A0Y;
        }
        if (str.equalsIgnoreCase("MMYY")) {
            return C0RG.A0j;
        }
        return null;
    }
}
