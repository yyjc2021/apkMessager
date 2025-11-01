package p000X;

/* loaded from: classes11.dex */
public abstract class T97 {
    public static final String A00;
    public static final String A01;

    static {
        String strReplaceAll = String.valueOf(12451).replaceAll("(\\d+)(\\d)(\\d\\d)", "$1.$2.$3");
        A00 = strReplaceAll;
        String strValueOf = String.valueOf(strReplaceAll);
        A01 = AbstractC44812L6r.A10(strValueOf.length(), "ma", strValueOf);
    }
}
