package p000X;

/* renamed from: X.0jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC17240jy {
    public static final boolean A00;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    static {
        boolean z;
        String property = System.getProperty("java.vm.version");
        if (!property.startsWith("1.")) {
            z = property.startsWith("0.") ? false : true;
        }
        A00 = z;
    }
}
