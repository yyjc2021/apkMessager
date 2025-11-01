package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P2N extends P38 implements InterfaceC56148Rwn {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public QRD A04;
    public C53456QIc A05;
    public C53627QTx A06;
    public P30 A07;
    public R6C A08;
    public R6C A09;
    public R6Z A0A;
    public R6Z A0B;
    public InterfaceC55984Rtl A0C;
    public boolean A0D;

    public static final void A00(P2N p2n) {
        QRD qrd = p2n.A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        if (qrd.A02 == null) {
            P3F p3f = InterfaceC56143Rwi.A01;
            if (((P38) p2n).A00.BVx(p3f)) {
                InterfaceC56156Rwv interfaceC56156RwvAyS = ((InterfaceC56143Rwi) p2n.A0D(p3f)).AyS();
                C24750yX.A0C(interfaceC56156RwvAyS);
                if ((interfaceC56156RwvAyS.Adz() & 1) != 0) {
                    interfaceC56156RwvAyS.DJt(new C54372R2w(p2n));
                }
            }
        }
    }

    @Override // p000X.AbstractC54466R6z
    public void A0C() {
        String str;
        InterfaceC56103Rvt interfaceC56103Rvt = ((P38) this).A00;
        Q6E q6e = InterfaceC56158Rwx.A00;
        InterfaceC56158Rwx interfaceC56158Rwx = (InterfaceC56158Rwx) (interfaceC56103Rvt.BVy(q6e) ? interfaceC56103Rvt.AfK(q6e) : new C174988Ev());
        C24750yX.A0F(interfaceC56158Rwx);
        InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00);
        this.A05 = new C53456QIc(this, interfaceC56158Rwx, interfaceC56157Rww);
        this.A06 = C53627QTx.A00;
        if (AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56062RvB.A06, interfaceC56103Rvt, false))) {
            InterfaceC56160Rwz interfaceC56160RwzA0D = A0D(InterfaceC56149Rwo.A01);
            C24750yX.A0C(interfaceC56160RwzA0D);
            InterfaceC56149Rwo interfaceC56149Rwo = (InterfaceC56149Rwo) interfaceC56160RwzA0D;
            ((C51665OxI) interfaceC56149Rwo).A08.A01(this);
            P35.A01().A00("ArEngineRenderThread", 0);
            Handler handlerAqv = interfaceC56157Rww.Aqv("ArEngineRenderThread");
            C24750yX.A0C(handlerAqv);
            C54449R6i c54449R6iALv = interfaceC56149Rwo.ALv(handlerAqv, 3);
            R6Z r6z = new R6Z();
            r6z.A06 = new C54447R6f(c54449R6iALv, 0);
            R6C r6cA00 = C51793P2y.A00(r6z);
            this.A0A = r6z;
            this.A08 = r6cA00;
            InterfaceC55993Rtu interfaceC55993Rtu = c54449R6iALv.A01;
            QYK qyk = QYK.A01;
            interfaceC55993Rtu.D04(new R6B(qyk, r6cA00), 0);
            InterfaceC55993Rtu interfaceC55993RtuAyT = interfaceC56149Rwo.AyT();
            SurfaceTexture surfaceTextureA00 = r6z.A04;
            if (surfaceTextureA00 == null) {
                surfaceTextureA00 = R6Z.A00(r6z);
            }
            interfaceC55993RtuAyT.A65(new R6H(qyk, new C53777Qau(surfaceTextureA00, false)), 2000);
            R6Z r6z2 = new R6Z();
            R6C r6cA002 = C51793P2y.A00(r6z2);
            this.A0B = r6z2;
            this.A09 = r6cA002;
            SurfaceTexture surfaceTextureA002 = r6z2.A04;
            if (surfaceTextureA002 == null) {
                surfaceTextureA002 = R6Z.A00(r6z2);
            }
            interfaceC55993Rtu.A65(new R6H(qyk, new C53777Qau(surfaceTextureA002, false)), 0);
            interfaceC56149Rwo.AyT().D04(new R6B(qyk, r6cA002), 2000);
            this.A0C = c54449R6iALv;
        }
        InterfaceC55984Rtl interfaceC55984Rtl = this.A0C;
        ((Number) InterfaceC56103Rvt.A03(InterfaceC56062RvB.A0M, interfaceC56103Rvt, 0)).intValue();
        interfaceC56103Rvt.Afr(InterfaceC56062RvB.A05);
        QRD qrd = new QRD();
        qrd.A06 = interfaceC55984Rtl;
        qrd.A03 = new C21133A9p(qrd);
        qrd.A07 = new C54453R6m(qrd, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = qrd;
        P30 p30 = (P30) interfaceC56103Rvt.Afr(InterfaceC56060Rv8.A02);
        this.A07 = p30;
        if (p30 != null) {
            C24750yX.A0G(interfaceC56158Rwx, 0);
            p30.A0B = interfaceC56158Rwx;
            QRD qrd2 = this.A04;
            if (qrd2 == null) {
                str = "arEngineHelper";
            } else {
                P30 p302 = this.A07;
                if (p302 == null) {
                    throw AnonymousClass001.A0O();
                }
                C53456QIc c53456QIc = this.A05;
                if (c53456QIc == null) {
                    str = "glRenderersListUpdatedNotifier";
                } else {
                    C53627QTx c53627QTx = this.A06;
                    if (c53627QTx != null) {
                        qrd2.A01(c53456QIc, c53627QTx, p302);
                        return;
                    }
                    str = "onReleaseListener";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        P3F p3f = InterfaceC56148Rwn.A01;
        C24750yX.A0D(p3f);
        return p3f;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0043  */
    @Override // p000X.InterfaceC56148Rwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CPH(InterfaceC55820RqG interfaceC55820RqG) {
        P30 p30;
        Handler handler;
        if (!this.A0D) {
            C8F8 c8f8BLR = interfaceC55820RqG.BLR();
            C8F8 c8f8 = C8F8.A0W;
            if (c8f8BLR == c8f8 && AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56148Rwn.A00, ((P38) this).A00, false))) {
                QRD qrd = this.A04;
                if (qrd != null) {
                    if (interfaceC55820RqG.BLR() != c8f8 || ((AHP) interfaceC55820RqG).A00 != null || (p30 = qrd.A02) == null || (handler = p30.A08) == null) {
                        return;
                    }
                    handler.post(new RQA(qrd, interfaceC55820RqG));
                    return;
                }
            } else {
                if (!this.A0D) {
                    return;
                }
                QRD qrd2 = this.A04;
                if (qrd2 != null) {
                    P30 p302 = qrd2.A02;
                    if (p302 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    p302.CjM(interfaceC55820RqG);
                    return;
                }
            }
        }
        C24750yX.A0O("arEngineHelper");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56148Rwn
    public void CPI(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        if (this.A0D) {
            QRD qrd = this.A04;
            if (qrd == null) {
                C24750yX.A0O("arEngineHelper");
                throw C0RU.createAndThrow();
            }
            P30 p30 = qrd.A02;
            if (p30 == null) {
                throw AnonymousClass001.A0O();
            }
            p30.CjN(interfaceC55820RqG, interfaceC55821RqH);
        }
    }

    @Override // p000X.InterfaceC56148Rwn
    public void CzT(InterfaceC22245AiP interfaceC22245AiP) {
        C24750yX.A0G(interfaceC22245AiP, 0);
        QRD qrd = this.A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(interfaceC22245AiP);
        qrd.A02(arrayListA0u);
    }

    @Override // p000X.InterfaceC56148Rwn
    public void CzU(List list) {
        QRD qrd = this.A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        qrd.A02(list);
    }

    @Override // p000X.AbstractC54466R6z, p000X.InterfaceC55995Rtw
    public void pause() {
        this.A0D = false;
        InterfaceC55984Rtl interfaceC55984Rtl = this.A0C;
        if (interfaceC55984Rtl != null) {
            P30 p30 = this.A07;
            if (p30 != null) {
                p30.A0W = false;
            }
            interfaceC55984Rtl.pause();
        }
    }

    @Override // p000X.AbstractC54466R6z, p000X.InterfaceC55995Rtw
    public void resume() {
        this.A0D = true;
        InterfaceC55984Rtl interfaceC55984Rtl = this.A0C;
        if (interfaceC55984Rtl != null) {
            interfaceC55984Rtl.resume();
        }
    }
}
