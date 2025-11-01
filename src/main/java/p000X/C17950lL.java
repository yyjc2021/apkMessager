package p000X;

/* renamed from: X.0lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17950lL {
    public static InterfaceC22430tL A00;

    public static void A00(InterfaceC22430tL interfaceC22430tL) {
        synchronized (C17950lL.class) {
            if (A00 != null) {
                throw AnonymousClass001.A0P("Cannot re-initialize NativeLoader.");
            }
            A00 = interfaceC22430tL;
        }
    }

    public static boolean A01() {
        boolean zA1S;
        synchronized (C17950lL.class) {
            zA1S = AnonymousClass001.A1S(A00);
        }
        return zA1S;
    }

    public static boolean loadLibrary(String str, int i) {
        InterfaceC22430tL interfaceC22430tL;
        synchronized (C17950lL.class) {
            interfaceC22430tL = A00;
            if (interfaceC22430tL == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return interfaceC22430tL.Be8(str, i);
    }

    public static boolean loadLibrary(String str) {
        return loadLibrary(str, 0);
    }
}
