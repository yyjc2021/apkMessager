package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1L implements InterfaceC161927hu {
    public C5N0 A00;
    public InterfaceC164097lZ A01;
    public InterfaceC164097lZ A02;
    public String A03;
    public boolean A04;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        R19 r19 = new R19();
        r19.A00 = AbstractC36435HSq.A0W();
        r19.A01 = AbstractC36435HSq.A0a();
        r19.A03 = new AnonymousClass607();
        r19.A06 = null;
        r19.A08 = this.A03;
        r19.A09 = this.A04;
        r19.A02 = c5mc;
        AbstractC50930OhC abstractC50930OhCAJX = this.A01.AJX();
        r19.A05 = abstractC50930OhCAJX;
        AbstractC50930OhC abstractC50930OhCAJX2 = this.A02.AJX();
        r19.A07 = abstractC50930OhCAJX2;
        AbstractC50930OhC abstractC50930OhCA02 = AbstractC50930OhC.A02(this.A00);
        r19.A04 = abstractC50930OhCA02;
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        abstractC50929OhB.A0A(abstractC50930OhCAJX2);
        abstractC50929OhB.A0A(abstractC50930OhCA02);
        abstractC50930OhCAJX.A0B(r19);
        abstractC50930OhCAJX2.A0B(r19);
        abstractC50930OhCA02.A0B(r19);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r19;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RectangleShape{position=");
        sbA0k.append(this.A01);
        sbA0k.append(", size=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }
}
