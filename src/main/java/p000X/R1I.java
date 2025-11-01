package p000X;

import android.graphics.PathMeasure;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1I implements InterfaceC161927hu {
    public C5N0 A00;
    public C5N0 A01;
    public C5N0 A02;
    public C5N0 A03;
    public C5N0 A04;
    public C5N0 A05;
    public InterfaceC164097lZ A06;
    public Integer A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        C127705zx c127705zxA02;
        R1A r1a = new R1A();
        r1a.A01 = AbstractC36435HSq.A0W();
        r1a.A00 = AbstractC36435HSq.A0W();
        r1a.A02 = new PathMeasure();
        r1a.A0H = new float[2];
        r1a.A04 = new AnonymousClass607();
        r1a.A03 = c5mc;
        r1a.A0D = this.A08;
        Integer num = this.A07;
        r1a.A0C = num;
        r1a.A0E = this.A09;
        r1a.A0G = this.A0A;
        AbstractC50930OhC abstractC50930OhCA02 = AbstractC50930OhC.A02(this.A04);
        r1a.A09 = abstractC50930OhCA02;
        AbstractC50930OhC abstractC50930OhCAJX = this.A06.AJX();
        r1a.A0A = abstractC50930OhCAJX;
        AbstractC50930OhC abstractC50930OhCA022 = AbstractC50930OhC.A02(this.A05);
        r1a.A0B = abstractC50930OhCA022;
        AbstractC50930OhC abstractC50930OhCA023 = AbstractC50930OhC.A02(this.A02);
        r1a.A07 = abstractC50930OhCA023;
        AbstractC50930OhC abstractC50930OhCA024 = AbstractC50930OhC.A02(this.A03);
        r1a.A08 = abstractC50930OhCA024;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            r1a.A05 = AbstractC50930OhC.A02(this.A00);
            c127705zxA02 = AbstractC50930OhC.A02(this.A01);
        } else {
            c127705zxA02 = null;
            r1a.A05 = null;
        }
        r1a.A06 = c127705zxA02;
        abstractC50929OhB.A0A(abstractC50930OhCA02);
        abstractC50929OhB.A0A(abstractC50930OhCAJX);
        abstractC50929OhB.A0A(abstractC50930OhCA022);
        abstractC50929OhB.A0A(abstractC50930OhCA023);
        abstractC50929OhB.A0A(abstractC50930OhCA024);
        if (num == num2) {
            abstractC50929OhB.A0A(r1a.A05);
            abstractC50929OhB.A0A(r1a.A06);
        }
        abstractC50930OhCA02.A0B(r1a);
        abstractC50930OhCAJX.A0B(r1a);
        abstractC50930OhCA022.A0B(r1a);
        abstractC50930OhCA023.A0B(r1a);
        abstractC50930OhCA024.A0B(r1a);
        if (num == num2) {
            r1a.A05.A0B(r1a);
            r1a.A06.A0B(r1a);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r1a;
    }
}
