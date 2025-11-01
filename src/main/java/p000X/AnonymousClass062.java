package p000X;

import java.nio.charset.Charset;

/* renamed from: X.062, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass062 {
    public static final Charset A00;
    public static final Charset A01;
    public static final Charset A02;
    public static final Charset A03;
    public static final Charset A04;
    public static final Charset A05;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        A05 = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        C24750yX.A0C(charsetForName2);
        A02 = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        C24750yX.A0C(charsetForName3);
        A03 = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        C24750yX.A0C(charsetForName4);
        A04 = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        C24750yX.A0C(charsetForName5);
        A01 = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        C24750yX.A0C(charsetForName6);
        A00 = charsetForName6;
    }
}
