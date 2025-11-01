package p000X;

/* renamed from: X.1lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38751lw {
    public static final C38781lz A00;

    static {
        int i = 0;
        for (EnumC38761lx enumC38761lx : EnumC38761lx.values()) {
            if (enumC38761lx._enabledByDefault) {
                i |= enumC38761lx._mask;
            }
        }
        int i2 = 0;
        for (EnumC38771ly enumC38771ly : EnumC38771ly.values()) {
            if (enumC38771ly._enabledByDefault) {
                i2 |= enumC38771ly._mask;
            }
        }
        A00 = new C38781lz(i, i2);
    }
}
