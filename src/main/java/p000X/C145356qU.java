package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6qU */
/* loaded from: classes4.dex */
public final class C145356qU implements InterfaceC164907mx {
    public final C0M4 A00 = new C271818c(49371);

    @NeverInline
    public void A00() {
        ((C139996gs) this.A00.get()).A04.get();
        InterfaceC140006gt interfaceC140006gtA01 = C125205uu.A01(196685);
        if (interfaceC140006gtA01 != null) {
            interfaceC140006gtA01.Bij();
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, boolean z) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerEnd(int i, int i2, long j, long j2, short s) {
        if (i != 196685) {
            A00();
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerPoint(int i, int i2, String str, String str2, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerStart(int i, int i2, long j) {
        if (i != 196685) {
            A00();
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String str2) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String[] strArr) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, double d) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, int i3) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, long j) {
    }
}
