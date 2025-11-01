package p000X;

/* renamed from: X.1gZ */
/* loaded from: classes2.dex */
public abstract class AbstractC35771gZ {
    public static final C03L A00 = new C03L("\\d+");

    public static final String A00(String str) {
        if (A00.A08(str)) {
            return AbstractC10760Rg.A0a("{\"u\":", str, '}');
        }
        throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Invalid unitId parameter: ", str));
    }
}
