package p000X;

/* renamed from: X.0lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18040lW {
    public static final Enum A00(Class cls, String str) {
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            return null;
        }
        C09U c09u = new C09U(enumConstants);
        while (c09u.hasNext()) {
            Enum r2 = (Enum) c09u.next();
            C24750yX.A0F(r2);
            if (AbstractC18140lj.A0c(r2.name(), str, true)) {
                return r2;
            }
        }
        return null;
    }
}
