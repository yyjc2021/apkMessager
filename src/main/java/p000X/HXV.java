package p000X;

/* loaded from: classes8.dex */
public abstract class HXV {
    public static final Boolean A00(Object obj) {
        if (obj != null) {
            if (obj instanceof Boolean) {
                return (Boolean) obj;
            }
            if (obj instanceof Number) {
                return Boolean.valueOf(AbstractC93754aD.A1R(AnonymousClass001.A01(obj)));
            }
            AbstractC36971HgL.A02("ParseUtils", "Attempting to extract boolean value from unrecognized value type");
        }
        return null;
    }
}
