package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1E implements InterfaceC161927hu {
    public C51571Ovd A00;
    public InterfaceC164097lZ A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        R18 r18 = new R18();
        r18.A00 = AbstractC36435HSq.A0W();
        r18.A02 = new AnonymousClass607();
        r18.A06 = this.A02;
        r18.A01 = c5mc;
        AbstractC50930OhC c127685zv = new C127685zv(this.A00.A00);
        r18.A04 = c127685zv;
        AbstractC50930OhC abstractC50930OhCAJX = this.A01.AJX();
        r18.A03 = abstractC50930OhCAJX;
        r18.A05 = this;
        abstractC50929OhB.A0A(c127685zv);
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        c127685zv.A0B(r18);
        abstractC50930OhCAJX.A0B(r18);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r18;
    }
}
