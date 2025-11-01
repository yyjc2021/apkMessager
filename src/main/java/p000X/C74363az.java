package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.3az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74363az implements InterfaceC42761uF {
    public final Object A00;
    public final ThreadLocal A01;
    public final C0LO A02;

    public C74363az(Object obj, ThreadLocal threadLocal) {
        this.A00 = obj;
        this.A01 = threadLocal;
        C74303at c74303at = new C74303at();
        c74303at.A00 = threadLocal;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c74303at;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 2);
        return function2.invoke(obj, this);
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        if (C24750yX.areEqual(this.A02, c0lo)) {
            return this;
        }
        return null;
    }

    @Override // p000X.C0LZ
    public C0LO getKey() {
        return this.A02;
    }

    @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return C24750yX.areEqual(this.A02, c0lo) ? C0AR.A00 : this;
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        return C0AQ.A02(this, interfaceC09530Lf);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadLocal(value=");
        sbA0k.append(this.A00);
        sbA0k.append(", threadLocal = ");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
