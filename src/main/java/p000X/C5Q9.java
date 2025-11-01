package p000X;

/* renamed from: X.5Q9, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Q9 {
    public static final String A00(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        StringBuilder sbA0o = null;
        boolean zIsHighSurrogate = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            boolean zIsLowSurrogate = Character.isLowSurrogate(cCharAt);
            if (zIsHighSurrogate) {
                if (!zIsLowSurrogate) {
                    if (sbA0o == null) {
                        sbA0o = AnonymousClass001.A0o(str);
                    }
                    sbA0o.setCharAt(i - 1, '\ufffd');
                }
            } else if (zIsLowSurrogate) {
                if (sbA0o == null) {
                    sbA0o = AnonymousClass001.A0o(str);
                }
                sbA0o.setCharAt(i, '\ufffd');
            }
            zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
        }
        if (!zIsHighSurrogate) {
            if (sbA0o != null) {
            }
        }
        if (sbA0o == null) {
            sbA0o = AnonymousClass001.A0o(str);
        }
        sbA0o.setCharAt(length - 1, '\ufffd');
        String string = sbA0o.toString();
        return string != null ? string : str;
    }
}
