package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7bo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158407bo implements InterfaceC161927hu {
    public InterfaceC164097lZ A00;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        C60E c60e = new C60E();
        c60e.A00 = c5mc;
        AbstractC50930OhC abstractC50930OhCAJX = this.A00.AJX();
        c60e.A01 = abstractC50930OhCAJX;
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        abstractC50930OhCAJX.A0B(c60e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c60e;
    }
}
