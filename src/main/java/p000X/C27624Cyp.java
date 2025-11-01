package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Cyp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27624Cyp {
    public InterfaceC60216UDy A00;

    public C27624Cyp() {
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(C17700kr.A00);
        C24750yX.A0G(interfaceC60216UDyA00, 1);
        this.A00 = interfaceC60216UDyA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C27624Cyp) && C24750yX.areEqual(this.A00, ((C27624Cyp) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineMEmuResponse(extendedCaptureImages=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
