package p000X;

/* loaded from: classes10.dex */
public final class PKO extends PKR {
    public static final long serialVersionUID = 1;
    public String _basePackageName;
    public String _basePackagePrefix;

    @Override // p000X.PKR
    public AbstractC38111ku A01(C4HE c4he, String str) {
        if (str.startsWith(".")) {
            int length = str.length();
            String str2 = this._basePackageName;
            StringBuilder sbA0l = AnonymousClass001.A0l(length + str2.length());
            if (str2.isEmpty()) {
                str = str.substring(1);
            } else {
                sbA0l.append(str2);
            }
            str = AnonymousClass001.A0e(str, sbA0l);
        }
        return super.A01(c4he, str);
    }
}
