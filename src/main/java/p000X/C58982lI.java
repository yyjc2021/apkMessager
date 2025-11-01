package p000X;

import java.lang.reflect.Method;

/* renamed from: X.2lI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58982lI {
    public static Method A02;
    public final InterfaceC75433d2 A00;
    public final InterfaceC75433d2 A01;

    static {
        try {
            A02 = Class.forName("org.slf4j.LoggerFactory").getDeclaredMethod("getLogger", String.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public C58982lI(InterfaceC75433d2 interfaceC75433d2, InterfaceC75433d2 interfaceC75433d22) {
        this.A00 = interfaceC75433d2;
        this.A01 = interfaceC75433d22;
    }
}
