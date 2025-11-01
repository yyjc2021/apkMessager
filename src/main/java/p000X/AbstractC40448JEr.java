package p000X;

/* renamed from: X.JEr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40448JEr {
    public static C28u A00(String str) {
        char cCharAt;
        try {
            cCharAt = str.charAt(str.length() - 1);
        } catch (Exception unused) {
        }
        if (cCharAt == 'd') {
            return C28u.FLEX_END;
        }
        if (cCharAt == 'e') {
            return C28u.BASELINE;
        }
        if (cCharAt == 'h') {
            return C28u.STRETCH;
        }
        if (cCharAt == 'r') {
            return C28u.CENTER;
        }
        if (cCharAt == 't') {
            return C28u.FLEX_START;
        }
        return C28u.AUTO;
    }
}
