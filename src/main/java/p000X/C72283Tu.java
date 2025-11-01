package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3Tu */
/* loaded from: classes2.dex */
public final class C72283Tu implements InterfaceC36430HSk {
    public final long stringLengthLimit_ = -1;
    public final long containerLengthLimit_ = -1;
    public final boolean strictRead_ = false;
    public final boolean strictWrite_ = true;

    @Override // p000X.InterfaceC36430HSk
    public AbstractC30253EFc B82(C58972lH c58972lH) {
        long j = this.stringLengthLimit_;
        long j2 = this.containerLengthLimit_;
        C677135g c677135g = new C677135g();
        ((AbstractC30253EFc) c677135g).A00 = c58972lH;
        c677135g.A02 = new byte[8];
        c677135g.A01 = j;
        c677135g.A00 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c677135g;
    }
}
