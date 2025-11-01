package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Tyb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59844Tyb implements C0LZ, InterfaceC60083U7a, U7X {
    public static final C59846Tyd A01 = new C59846Tyd();
    public C11000Sk A00;

    @Override // p000X.InterfaceC60083U7a
    public void AAU(Object obj, Throwable th) {
        N48.A01(th, new C59816Ty8(this, obj, 5));
    }

    @Override // p000X.U7X
    public List ACh() {
        return this.A00.A0y();
    }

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
        return A01;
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
