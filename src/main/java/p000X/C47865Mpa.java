package p000X;

/* renamed from: X.Mpa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47865Mpa {
    public final String A00;

    public C47865Mpa(String str, String str2) {
        int length = str.length();
        Object[] objArrA1a = AnonymousClass001.A1a(str, 23);
        if (!(length <= 23)) {
            throw C18O.A0T("tag \"%s\" is longer than the %d character maximum", objArrA1a);
        }
        this.A00 = (str2 == null || str2.length() <= 0) ? null : str2;
    }
}
