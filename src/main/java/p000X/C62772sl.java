package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62772sl implements C0M4, InterfaceC12750aj {

    /* renamed from: $t */
    public final int f197$t;
    public final Object A00;

    @NeverInline
    public C62772sl(Object obj, int i) {
        this.f197$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public final Object get() {
        switch (this.f197$t) {
            case 0:
                return this.A00;
            case 1:
                return ((C31201Rs) this.A00).A01();
            default:
                return C28961Hb.A00(C272118f.A02(52), AbstractC272018e.A0A(73));
        }
    }
}
