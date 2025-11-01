package p000X;

/* renamed from: X.1p8 */
/* loaded from: classes2.dex */
public final class C40151p8 {
    public InterfaceC76553fX A00(EnumC34711eb enumC34711eb) {
        int i;
        C3E2 c3e2 = C3E2.$redex_init_class;
        int iOrdinal = enumC34711eb.ordinal();
        if (iOrdinal == 2) {
            i = 99603;
        } else if (iOrdinal == 3 || iOrdinal == 1) {
            i = 99601;
        } else {
            if (iOrdinal != 4) {
                throw AnonymousClass002.A05(enumC34711eb, "No binding for tab type ", AnonymousClass001.A0k());
            }
            i = 99602;
        }
        return (InterfaceC76553fX) C272118f.A01(i);
    }
}
