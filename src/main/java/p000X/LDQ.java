package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LDQ {
    public final InterfaceC44543KyP A00;

    public LDQ(InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = interfaceC44543KyP;
    }

    @NeverInline
    public static InterfaceC44543KyP A00(C44871L9k c44871L9k, int i) {
        InterfaceC44543KyP interfaceC44543KyP = ((LDQ) c44871L9k.A02(i)).A00;
        C24750yX.A0C(interfaceC44543KyP);
        return interfaceC44543KyP;
    }

    @NeverInline
    public static InterfaceC44543KyP A01(Object obj) {
        if (obj == null) {
            return null;
        }
        return ((LDQ) obj).A00;
    }
}
