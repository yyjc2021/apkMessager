package p000X;

/* renamed from: X.3Er */
/* loaded from: classes2.dex */
public abstract class AbstractC69183Er {
    public static final String A00(InterfaceC09350Kg interfaceC09350Kg) {
        Object c0ak;
        if (interfaceC09350Kg instanceof C42731uC) {
            return interfaceC09350Kg.toString();
        }
        try {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(interfaceC09350Kg);
            sbA0k.append('@');
            c0ak = AnonymousClass001.A0e(Integer.toHexString(System.identityHashCode(interfaceC09350Kg)), sbA0k);
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        if (C0AW.A00(c0ak) != null) {
            c0ak = AbstractC10760Rg.A0b(AnonymousClass001.A0Y(interfaceC09350Kg), Integer.toHexString(System.identityHashCode(interfaceC09350Kg)), '@');
        }
        return (String) c0ak;
    }
}
