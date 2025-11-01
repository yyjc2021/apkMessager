package p000X;

/* loaded from: classes8.dex */
public abstract class JBN {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    public static String A00(HTZ htz) {
        int string = 35;
        try {
            string = htz.getString(35);
            String str = string != 0 ? string : null;
            if (str == null) {
                throw AnonymousClass001.A0T("Popup does not have an anchor view id");
            }
            return str;
        } catch (ClassCastException unused) {
            long j = htz.getLong(string, 0L);
            if (j != 0) {
                return Long.toString(j);
            }
            throw AnonymousClass001.A0T("Popup does not have an anchor view id");
        }
    }
}
