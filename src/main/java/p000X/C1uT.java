package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.1uT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1uT implements C0LZ, C0LO {
    public static final C1uT A00 = new C1uT();

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, this);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
    }

    @Override // p000X.C0LZ
    public C0LO getKey() {
        return this;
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
