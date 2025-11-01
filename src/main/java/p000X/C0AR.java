package p000X;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0AR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0AR implements InterfaceC09530Lf, Serializable {
    public static final C0AR A00 = new C0AR();
    public static final long serialVersionUID = 0;

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 0);
        return interfaceC09530Lf;
    }

    private final Object readResolve() {
        return A00;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        return obj;
    }

    @Override // p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        return null;
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        return this;
    }
}
