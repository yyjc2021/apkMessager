package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.0xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC24390xg implements C0LZ {
    public final C0LO key;

    public AbstractC24390xg(C0LO c0lo) {
        C24750yX.A0G(c0lo, 1);
        this.key = c0lo;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, this);
    }

    @Override // p000X.C0LZ
    public C0LO getKey() {
        return this.key;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return C0AQ.A00(this, c0lo);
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
