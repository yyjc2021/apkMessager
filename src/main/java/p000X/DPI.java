package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DPI implements InterfaceC30116E9c {
    public static final DPI A00 = new DPI();
    public static final AnonymousClass289 A01 = C23973BVo.A01;

    @Override // p000X.InterfaceC30116E9c
    public AnonymousClass289 Auy() {
        return A01;
    }

    @Override // p000X.InterfaceC30116E9c
    public /* bridge */ /* synthetic */ InterfaceC30046E6j B0F(C33901cz c33901cz, int i) {
        if (i <= 0) {
            return null;
        }
        C23973BVo c23973BVo = new C23973BVo();
        c23973BVo.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23973BVo;
    }
}
