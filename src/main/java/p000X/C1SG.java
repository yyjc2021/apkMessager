package p000X;

/* renamed from: X.1SG, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1SG {
    public static final String[] A01 = new String[0];
    public static final String A00 = System.getProperty("scenario", null);

    public static String[] A00(String str) {
        return (str == null || str.isEmpty()) ? A01 : str.split(",,,");
    }
}
