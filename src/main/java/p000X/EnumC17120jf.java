package p000X;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: X.0jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC17120jf {
    public static final EnumC17120jf A00;
    public static final EnumC17120jf A01 = new EnumC17120jf("Unknown", 0, true, true);
    public static final EnumC17120jf A02;
    public final boolean maybeHidden;
    public final boolean maybeNotHidden;

    static {
        new EnumC17120jf("CertainlyNotHidden", 1, true, false);
        A02 = new EnumC17120jf("UnlikelyHidden", 2, true, true);
        A00 = new EnumC17120jf("LikelyHidden", 3, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC17120jf(String str, int i, boolean z, boolean z2) {
        boolean z3;
        if (!z) {
            z3 = z2;
        }
        AnonymousClass066.A04(z3);
        this.maybeNotHidden = z;
        this.maybeHidden = z2;
    }
}
