package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.0I1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0I1 implements InterfaceC09530Lf {
    public Throwable A00;
    public /* synthetic */ InterfaceC09530Lf A01;

    @Override // p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return this.A01.fold(obj, function2);
    }

    @Override // p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return this.A01.get(c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return this.A01.minusKey(c0lo);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return this.A01.plus(interfaceC09530Lf);
    }

    public C0I1(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        this.A01 = interfaceC09530Lf;
        this.A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
