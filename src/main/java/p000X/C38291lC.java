package p000X;

/* renamed from: X.1lC */
/* loaded from: classes2.dex */
public final class C38291lC {
    public static final C38301lD A00;
    public static final C38301lD A01;
    public static final C38301lD A02;
    public static final C38301lD A03;

    static {
        C38301lD c38301lD = new C38301lD("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=', 76, true);
        A00 = c38301lD;
        boolean z = c38301lD._writePadding;
        A01 = new C38301lD(c38301lD._paddingReadBehaviour, c38301lD, "MIME-NO-LINEFEEDS", c38301lD._paddingChar, Integer.MAX_VALUE, z);
        A03 = new C38301lD(c38301lD._paddingReadBehaviour, c38301lD, "PEM", '=', 64, true);
        StringBuilder sb = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb.setCharAt(sb.indexOf("+"), '-');
        sb.setCharAt(sb.indexOf("/"), '_');
        A02 = new C38301lD("MODIFIED-FOR-URL", sb.toString(), (char) 0, Integer.MAX_VALUE, false);
    }
}
