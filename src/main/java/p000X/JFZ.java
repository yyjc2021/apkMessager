package p000X;

/* loaded from: classes8.dex */
public abstract class JFZ {
    public static final EnumC39804IvB A00(String str) {
        if (str == null) {
            return null;
        }
        for (EnumC39804IvB enumC39804IvB : EnumC39804IvB.A00) {
            if (str.equalsIgnoreCase(enumC39804IvB.toString())) {
                return enumC39804IvB;
            }
        }
        return null;
    }
}
