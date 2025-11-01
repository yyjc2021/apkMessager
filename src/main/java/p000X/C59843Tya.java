package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Tya, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59843Tya implements C0LZ {
    public static final C59845Tyc A00 = new C59845Tyc();

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return AbstractC56225RyY.A0u(obj, this, function2);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public C0LO getKey() {
        return A00;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C0AQ.A01(this, c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }
}
