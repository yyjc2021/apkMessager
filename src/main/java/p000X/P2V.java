package p000X;

import android.os.Handler;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P2V extends P38 implements L6I, InterfaceC56053Rv1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InterfaceC56149Rwo A04;
    public InterfaceC56140Rwf A05;
    public InterfaceC56147Rwm A06;
    public InterfaceC56152Rwr A07;
    public Integer A08;
    public final Handler A09;
    public final InterfaceC55790Rpg A0A;
    public final InterfaceC55790Rpg A0B;
    public final R8S A0C;
    public final InterfaceC55688Rmp A0D;
    public final InterfaceC22331Ajs A0E;
    public final C52751Psm A0F;
    public final InterfaceC22229Ai7 A0G;

    public P2V(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        this.A0D = new C54463R6w(this, 2);
        this.A0A = new R27(this);
        this.A0B = new R28(this);
        Q6E q6e = InterfaceC22331Ajs.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) this).A00;
        this.A0E = interfaceC56103Rvt2.BVy(q6e) ? (InterfaceC22331Ajs) interfaceC56103Rvt2.AfK(q6e) : null;
        Q6E q6e2 = InterfaceC56158Rwx.A00;
        InterfaceC56158Rwx interfaceC56158RwxA02 = interfaceC56103Rvt2.BVy(q6e2) ? InterfaceC56103Rvt.A02(interfaceC56103Rvt2, q6e2) : null;
        this.A09 = InterfaceC56103Rvt.A00(interfaceC56103Rvt2, InterfaceC56157Rww.A00);
        this.A0C = new R8S(this);
        this.A0F = (C52751Psm) interfaceC56103Rvt2.Afr(InterfaceC56053Rv1.A01);
        R74 r74 = new R74();
        r74.A00 = interfaceC56158RwxA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0G = r74;
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        this.A05 = (InterfaceC56140Rwf) A0D(InterfaceC56140Rwf.A00);
        P3F p3f = InterfaceC56147Rwm.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        if (interfaceC56103Rvt.BVx(p3f)) {
            this.A06 = (InterfaceC56147Rwm) A0D(p3f);
        }
        P3F p3f2 = InterfaceC56152Rwr.A00;
        if (interfaceC56103Rvt.BVx(p3f2)) {
            InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) A0D(p3f2);
            this.A07 = interfaceC56152Rwr;
            interfaceC56152Rwr.A7j(this.A0D);
            this.A07.D6R(this.A0C);
        } else {
            InterfaceC55995Rtw interfaceC55995Rtw = this.A06;
            if (interfaceC55995Rtw != null) {
                ((InterfaceC56152Rwr) ((R5S) interfaceC55995Rtw).A00.AfJ(p3f2)).D6R(this.A0C);
            }
        }
        P3F p3f3 = InterfaceC56149Rwo.A01;
        if (interfaceC56103Rvt.BVx(p3f3)) {
            this.A04 = (InterfaceC56149Rwo) A0D(p3f3);
        }
        this.A08 = C0RG.A00;
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return L6I.A00;
    }

    @Override // p000X.L6I
    public synchronized void DEU(Integer num) {
        if (this.A08 != num) {
            InterfaceC55935Rsm interfaceC55935RsmAJG = this.A05.AJG(this.A09, this.A0G, num);
            R8S r8s = this.A0C;
            InterfaceC55935Rsm interfaceC55935Rsm = r8s.A01;
            if (interfaceC55935Rsm != null) {
                interfaceC55935Rsm.release();
            }
            r8s.A01 = interfaceC55935RsmAJG;
            this.A08 = num;
        }
    }
}
