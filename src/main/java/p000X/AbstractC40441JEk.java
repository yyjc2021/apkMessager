package p000X;

/* renamed from: X.JEk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40441JEk {
    public static String A00(L02 l02, int[] iArr) {
        String string;
        int i = iArr[3];
        if (i != Integer.MAX_VALUE && (string = l02.getString(i)) != null) {
            int iCharAt = 0;
            try {
                iCharAt = (string.charAt(0) * 31) + string.charAt(string.length() - 1);
                if (iCharAt == 2124) {
                    return "android.widget.Button";
                }
            } catch (Exception unused) {
            }
            if (iCharAt == 2332 || iCharAt == 2341) {
                return "android.widget.ImageView";
            }
            if (iCharAt == 2682) {
                return "android.widget.ToggleButton";
            }
            if (iCharAt == 2686) {
                return "android.widget.TabWidget";
            }
        }
        return null;
    }
}
