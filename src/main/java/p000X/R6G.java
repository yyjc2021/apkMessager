package p000X;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes10.dex */
public final class R6G implements InterfaceC55910RsC, InterfaceC56016RuM, InterfaceC55682Rmj {
    public int A00;
    public int A01;
    public int A02;
    public QjH A03;
    public C53541QNg A04;
    public final InterfaceC22252AiY A05;
    public final AbstractC54072Qnj A06;
    public final int A07;
    public final InterfaceC21931Acq A08;
    public final InterfaceC22299AjM A09;
    public final InterfaceC22088AfV A0A;
    public final InterfaceC55638Rm1 A0B;
    public final C9CB A0C;
    public final QYK A0D;
    public final C53909QiR A0E;
    public volatile InterfaceC55992Rtt A0F;
    public volatile boolean A0G;

    public R6G(InterfaceC22252AiY interfaceC22252AiY, QYK qyk) {
        C24750yX.A0G(qyk, 2);
        this.A05 = interfaceC22252AiY;
        this.A0D = qyk;
        EnumC52169Pdz enumC52169PdzAtI = interfaceC22252AiY.AtI();
        this.A06 = (enumC52169PdzAtI == null ? EnumC52169Pdz.A04 : enumC52169PdzAtI).ordinal() != 1 ? new C51788P2t() : new C51789P2u();
        C8DT c8dtBNO = interfaceC22252AiY.BNO();
        C24750yX.A0C(c8dtBNO);
        int iOrdinal = c8dtBNO.ordinal();
        int i = 1;
        if (iOrdinal != 2) {
            i = 2;
            if (iOrdinal != 3) {
                i = 3;
                if (iOrdinal != 4) {
                    i = 4;
                    if (iOrdinal != 5) {
                        i = 0;
                    }
                }
            }
        }
        this.A07 = i;
        this.A0C = interfaceC22252AiY instanceof C9CB ? (C9CB) interfaceC22252AiY : null;
        this.A08 = interfaceC22252AiY instanceof InterfaceC21931Acq ? (InterfaceC21931Acq) interfaceC22252AiY : null;
        this.A09 = interfaceC22252AiY instanceof InterfaceC22299AjM ? (InterfaceC22299AjM) interfaceC22252AiY : null;
        this.A0E = new C53909QiR();
        this.A0A = new R3C(this);
        this.A0B = new R3D(this);
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        C24750yX.A0G(interfaceC55992Rtt, 0);
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            this.A0F = interfaceC55992Rtt;
            interfaceC22252AiY.BTL(this.A0A, this.A0B);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        Handler handler;
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            interfaceC22252AiY.destroy();
            this.A0F = null;
        }
        QjH qjH = this.A03;
        if (qjH == null || (handler = qjH.A09.A00) == null) {
            return;
        }
        handler.removeMessages(1, this);
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ int Af8() {
        return 0;
    }

    @Override // p000X.InterfaceC55682Rmj
    public String AlN() {
        return "GlSurfaceOutput";
    }

    @Override // p000X.InterfaceC56016RuM
    public Object Awo() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ int B3k() {
        return 0;
    }

    @Override // p000X.InterfaceC56016RuM
    public int B3q() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        C24750yX.A0G(qjH, 0);
        this.A03 = qjH;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // p000X.InterfaceC56016RuM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWu(InterfaceC55999Ru2 interfaceC55999Ru2) {
        boolean z;
        C24750yX.A0G(interfaceC55999Ru2, 0);
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            if (this.A0G) {
                z = interfaceC22252AiY.ADS(this.A0E.A02(interfaceC55999Ru2.getTimestamp()), interfaceC55999Ru2.getTimestamp());
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ boolean BZi() {
        return false;
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean Bc8() {
        return false;
    }

    @Override // p000X.InterfaceC56016RuM
    public Exception Bi2() {
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            try {
                interfaceC22252AiY.Bi3();
            } catch (C55182Rc2 e) {
                this.A0D.A00(PhV.A0M);
                return e;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ void CxS(int i) {
    }

    @Override // p000X.InterfaceC56016RuM
    public void D21(C53541QNg c53541QNg) {
        this.A04 = c53541QNg;
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ void D5D(int i) {
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DId(InterfaceC55999Ru2 interfaceC55999Ru2) {
        return DIe(interfaceC55999Ru2, this.A06);
    }

    @Override // p000X.InterfaceC56016RuM
    public C53554QNu DIe(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj) {
        boolean zA1P;
        boolean zA1P2;
        int i;
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            C53554QNu c53554QNuBOC = interfaceC55999Ru2.BOC();
            if (c53554QNuBOC == null || !c53554QNuBOC.A00()) {
                return null;
            }
            this.A02 = interfaceC22252AiY.getWidth();
            this.A01 = interfaceC22252AiY.getHeight();
            int i2 = this.A00;
            InterfaceC22299AjM interfaceC22299AjM = this.A09;
            if (interfaceC22299AjM != null) {
                int iBBr = interfaceC22299AjM.BBr();
                zA1P = AnonymousClass001.A1P(iBBr & 2, 2);
                zA1P2 = AnonymousClass001.A1P(iBBr & 1, 1);
                if ((iBBr & 4) == 4) {
                    i = 90;
                } else if ((iBBr & 8) == 8) {
                    i = 180;
                } else {
                    int i3 = iBBr & 16;
                    i = 0;
                    if (i3 == 16) {
                        i = 270;
                    }
                }
                i2 += i;
            } else {
                zA1P = false;
                zA1P2 = false;
            }
            long timestamp = interfaceC55999Ru2.BbE() ? interfaceC55999Ru2.getTimestamp() : SystemClock.elapsedRealtimeNanos();
            C9CB c9cb = this.A0C;
            if (c9cb != null) {
                c9cb.A02 = timestamp;
            }
            InterfaceC21931Acq interfaceC21931Acq = this.A08;
            if (interfaceC21931Acq != null) {
                interfaceC21931Acq.D3L(timestamp);
            }
            abstractC54072Qnj.A0A(c53554QNuBOC.A01, c53554QNuBOC.A00, this.A02, this.A01, i2, zA1P, zA1P2);
            return abstractC54072Qnj.A09();
        }
    }

    @Override // p000X.InterfaceC56016RuM
    public /* synthetic */ C53554QNu DIf(InterfaceC55999Ru2 interfaceC55999Ru2, AbstractC54072Qnj abstractC54072Qnj, Long l) {
        return DIe(interfaceC55999Ru2, this.A06);
    }

    @Override // p000X.InterfaceC56016RuM
    public boolean contains(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A05 == obj;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        Handler handler;
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            interfaceC22252AiY.release();
        }
        QjH qjH = this.A03;
        if (qjH == null || (handler = qjH.A09.A00) == null) {
            return;
        }
        handler.removeMessages(1, this);
    }

    @Override // p000X.InterfaceC56016RuM
    public void swapBuffers() {
        InterfaceC22252AiY interfaceC22252AiY = this.A05;
        synchronized (interfaceC22252AiY) {
            C53541QNg c53541QNg = this.A04;
            if (c53541QNg != null) {
                c53541QNg.A00(interfaceC22252AiY.getWidth(), interfaceC22252AiY.getHeight());
            }
            interfaceC22252AiY.CYg();
            interfaceC22252AiY.swapBuffers();
        }
        QjH qjH = this.A03;
        if (qjH != null) {
            qjH.A09.A00(this);
        }
    }
}
