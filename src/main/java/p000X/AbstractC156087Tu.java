package p000X;

/* renamed from: X.7Tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156087Tu {
    public static String A00(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("access_token")) <= -1) {
            return str;
        }
        int iIndexOf2 = str.indexOf(38, iIndexOf);
        return iIndexOf2 > iIndexOf ? AbstractC10760Rg.A0Z(str.substring(0, iIndexOf), str.substring(iIndexOf2 + 1)) : str.substring(0, iIndexOf);
    }
}
