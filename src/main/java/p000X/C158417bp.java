package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158417bp implements InterfaceC161927hu {
    public C5N0 A00;
    public C5N0 A01;
    public C5N0 A02;
    public Integer A03;
    public boolean A04;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        C60D c60d = new C60D();
        c60d.A04 = AnonymousClass001.A0t();
        c60d.A05 = this.A04;
        c60d.A03 = this.A03;
        AbstractC50930OhC c127705zx = new C127705zx(this.A02.A00);
        c60d.A02 = c127705zx;
        AbstractC50930OhC c127705zx2 = new C127705zx(this.A00.A00);
        c60d.A00 = c127705zx2;
        AbstractC50930OhC c127705zx3 = new C127705zx(this.A01.A00);
        c60d.A01 = c127705zx3;
        abstractC50929OhB.A0A(c127705zx);
        abstractC50929OhB.A0A(c127705zx2);
        abstractC50929OhB.A0A(c127705zx3);
        c127705zx.A0B(c60d);
        c127705zx2.A0B(c60d);
        c127705zx3.A0B(c60d);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c60d;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Trim Path: {start: ");
        sbA0k.append(this.A02);
        sbA0k.append(", end: ");
        sbA0k.append(this.A00);
        sbA0k.append(", offset: ");
        sbA0k.append(this.A01);
        return C18O.A0n(sbA0k);
    }
}
