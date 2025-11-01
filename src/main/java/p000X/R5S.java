package p000X;

import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class R5S implements InterfaceC56160Rwz {
    public final InterfaceC56103Rvt A00;

    public R5S(InterfaceC56103Rvt interfaceC56103Rvt) {
        this.A00 = interfaceC56103Rvt;
    }

    public static boolean A09(R5S r5s, QSt qSt, Object obj) {
        return ((Boolean) r5s.A0A(qSt, obj)).booleanValue();
    }

    public final Object A0A(QSt qSt, Object obj) {
        Object objAfr = this.A00.Afr(qSt);
        return objAfr != null ? objAfr : obj;
    }

    @Override // p000X.InterfaceC56160Rwz
    public P3F Aur() {
        P3F p3f;
        if (this instanceof C51665OxI) {
            return InterfaceC56149Rwo.A01;
        }
        if (!(this instanceof C51666OxJ)) {
            if (!(this instanceof C51663OxG)) {
                if (this instanceof C51670OxN) {
                    p3f = L6I.A00;
                } else if ((this instanceof C51669OxM) || (this instanceof C51668OxL)) {
                    p3f = InterfaceC56140Rwf.A00;
                } else if (this instanceof C51672OxP) {
                    p3f = InterfaceC56151Rwq.A00;
                } else {
                    if (this instanceof C51667OxK) {
                        return L6J.A01;
                    }
                    if (this instanceof C51671OxO) {
                        return InterfaceC56147Rwm.A00;
                    }
                    if (!(this instanceof C51664OxH)) {
                        if (this instanceof C51661OxE) {
                            return InterfaceC56142Rwh.A01;
                        }
                        throw AnonymousClass001.A0q("getKey() not supported");
                    }
                }
            }
            return InterfaceC56150Rwp.A04;
        }
        p3f = InterfaceC56146Rwl.A01;
        C24750yX.A0D(p3f);
        return p3f;
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void BTa() {
        if (this instanceof C51665OxI) {
            C51665OxI c51665OxI = (C51665OxI) this;
            P3F p3f = InterfaceC56143Rwi.A01;
            InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51665OxI).A00;
            if (interfaceC56103Rvt.BVx(p3f)) {
                InterfaceC56156Rwv interfaceC56156RwvAyS = ((InterfaceC56143Rwi) interfaceC56103Rvt.AfJ(p3f)).AyS();
                C24750yX.A0C(interfaceC56156RwvAyS);
                if ((interfaceC56156RwvAyS.Adz() & 1) != 0) {
                    interfaceC56156RwvAyS.DJt(new C54373R2x(c51665OxI));
                }
            }
            if (interfaceC56103Rvt.BVx(p3f)) {
                InterfaceC56156Rwv interfaceC56156RwvAyS2 = ((InterfaceC56143Rwi) interfaceC56103Rvt.AfJ(p3f)).AyS();
                C24750yX.A0C(interfaceC56156RwvAyS2);
                c51665OxI.A07.A02(interfaceC56156RwvAyS2);
            }
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void Ci2() {
    }

    @Override // p000X.InterfaceC55995Rtw
    public void ClL() {
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void connect() {
        boolean z;
        C53777Qau c53777Qau;
        if (this instanceof C51672OxP) {
            z = true;
            c53777Qau = ((C51672OxP) this).A07;
        } else {
            if (this instanceof C51667OxK) {
                ((C51667OxK) this).A09 = false;
                return;
            }
            if (this instanceof C51671OxO) {
                synchronized (((C51671OxO) this).A03) {
                }
                return;
            }
            if (this instanceof C51678OxX) {
                C51678OxX c51678OxX = (C51678OxX) this;
                if (c51678OxX.A0T) {
                    c51678OxX.A0T = false;
                    InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) ((R5S) c51678OxX).A00.AfJ(InterfaceC56151Rwq.A00);
                    InterfaceC55933Rsk c54453R6m = c51678OxX.A0E;
                    if (c54453R6m == null) {
                        c54453R6m = new C54453R6m(c51678OxX, 1);
                        c51678OxX.A0E = c54453R6m;
                    }
                    interfaceC56151Rwq.A7M(c54453R6m);
                    if (c51678OxX.A0S) {
                        C51678OxX.A03(c51678OxX);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this instanceof C51665OxI) {
                C51665OxI c51665OxI = (C51665OxI) this;
                C54137Qq0 c54137Qq0 = c51665OxI.A07;
                C54130Qpt c54130Qpt = c54137Qq0.A03.A09;
                C24750yX.A0C(c54130Qpt);
                c54130Qpt.A05 = false;
                if (c51665OxI.A05 != null) {
                    c54137Qq0.A01.sendEmptyMessage(1);
                    return;
                }
                return;
            }
            if (this instanceof C51664OxH) {
                C51664OxH c51664OxH = (C51664OxH) this;
                P3F p3f = InterfaceC56151Rwq.A00;
                InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51664OxH).A00;
                InterfaceC56151Rwq interfaceC56151Rwq2 = (InterfaceC56151Rwq) interfaceC56103Rvt.AfJ(p3f);
                if (((InterfaceC56151Rwq) interfaceC56103Rvt.AfJ(p3f)).BRk()) {
                    View viewB7A = interfaceC56151Rwq2.B7A();
                    c51664OxH.A03 = viewB7A;
                    viewB7A.setOnTouchListener(c51664OxH.A08);
                    return;
                }
                return;
            }
            if (!(this instanceof C51673OxQ)) {
                if (this instanceof OxR) {
                    OxR oxR = (OxR) this;
                    InterfaceC56151Rwq interfaceC56151Rwq3 = oxR.A06;
                    if (interfaceC56151Rwq3 != null) {
                        interfaceC56151Rwq3.A7M(oxR.A05);
                    }
                    if (!oxR.A0C) {
                        oxR.A00 = 0;
                        oxR.A0D = false;
                    }
                    InterfaceC55934Rsl interfaceC55934Rsl = oxR.A07;
                    if (interfaceC55934Rsl != null) {
                        interfaceC55934Rsl.DBf(new C54454R6n(oxR, 0));
                        return;
                    }
                    return;
                }
                return;
            }
            z = true;
            c53777Qau = ((C51673OxQ) this).A07;
        }
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void disable() {
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void disconnect() {
        boolean z;
        C53777Qau c53777Qau;
        if (this instanceof C51672OxP) {
            z = false;
            c53777Qau = ((C51672OxP) this).A07;
        } else {
            if (this instanceof C51667OxK) {
                C51667OxK c51667OxK = (C51667OxK) this;
                synchronized (c51667OxK.A07) {
                    if (c51667OxK.A08 != null) {
                        QHE qhe = c51667OxK.A08;
                        C24750yX.A0F(qhe);
                        InterfaceC55791Rph interfaceC55791Rph = qhe.A01;
                        if (interfaceC55791Rph == null) {
                            throw AnonymousClass001.A0O();
                        }
                        RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("Photo capture already in progress: cancel request");
                        if (C54138Qq1.A0A()) {
                            interfaceC55791Rph.BtS();
                        } else {
                            C18N.A1C(C54138Qq1.A00(), new Object[]{interfaceC55791Rph, runtimeExceptionA0T}, 8);
                        }
                        C51667OxK.A01(c51667OxK);
                    }
                }
                c51667OxK.A09 = true;
                return;
            }
            if (this instanceof C51671OxO) {
                C51671OxO c51671OxO = (C51671OxO) this;
                synchronized (c51671OxO.A03) {
                    Integer num = c51671OxO.A05;
                    Integer num2 = C0RG.A01;
                    if (num == num2) {
                        CountDownLatch countDownLatch = new CountDownLatch(1);
                        if (c51671OxO.A05 == num2) {
                            c51671OxO.A00.DDS(new P3T(countDownLatch, c51671OxO, 1), false);
                        }
                        c51671OxO.A05 = C0RG.A00;
                        C51671OxO.A00(c51671OxO);
                        InterfaceC55902Rs4 interfaceC55902Rs4 = c51671OxO.A04;
                        c51671OxO.A04 = null;
                        if (interfaceC55902Rs4 != null) {
                            C54138Qq1.A05(interfaceC55902Rs4, AnonymousClass001.A0T("Camera is backgrounded during recording"));
                        }
                    }
                }
                return;
            }
            if (this instanceof C51678OxX) {
                C51678OxX c51678OxX = (C51678OxX) this;
                if (c51678OxX.A0T) {
                    return;
                }
                InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) ((R5S) c51678OxX).A00.AfJ(InterfaceC56151Rwq.A00);
                InterfaceC55933Rsk c54453R6m = c51678OxX.A0E;
                if (c54453R6m == null) {
                    c54453R6m = new C54453R6m(c51678OxX, 1);
                    c51678OxX.A0E = c54453R6m;
                }
                interfaceC56151Rwq.CpQ(c54453R6m);
                c51678OxX.A05 = null;
                c51678OxX.A04 = null;
                QZf qZfA00 = C51678OxX.A00(c51678OxX);
                qZfA00.A00 = 0;
                if (qZfA00.A02) {
                    qZfA00.A00();
                }
                c51678OxX.A0T = true;
                List list = c51678OxX.A0h.A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    C51671OxO c51671OxO2 = ((QEJ) list.get(i)).A00;
                    synchronized (c51671OxO2.A03) {
                        if (c51671OxO2.A05 == C0RG.A01) {
                            c51671OxO2.DDT();
                        }
                    }
                }
                C51678OxX.A04(c51678OxX);
                return;
            }
            if (this instanceof C51665OxI) {
                C51665OxI.A00((C51665OxI) this);
                return;
            }
            if (this instanceof C51664OxH) {
                C51664OxH c51664OxH = (C51664OxH) this;
                View view = c51664OxH.A03;
                if (view != null) {
                    view.setOnTouchListener(null);
                    c51664OxH.A03 = null;
                    return;
                }
                return;
            }
            if (!(this instanceof C51673OxQ)) {
                if (this instanceof OxR) {
                    OxR oxR = (OxR) this;
                    InterfaceC55934Rsl interfaceC55934Rsl = oxR.A07;
                    if (interfaceC55934Rsl != null) {
                        interfaceC55934Rsl.stop();
                    }
                    InterfaceC56151Rwq interfaceC56151Rwq2 = oxR.A06;
                    if (interfaceC56151Rwq2 != null) {
                        interfaceC56151Rwq2.CpQ(oxR.A05);
                    }
                    C53777Qau c53777Qau2 = oxR.A09;
                    if (c53777Qau2 != null) {
                        oxR.CpK(c53777Qau2);
                        oxR.A09 = null;
                        return;
                    }
                    return;
                }
                return;
            }
            z = false;
            c53777Qau = ((C51673OxQ) this).A07;
        }
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void init() {
        InterfaceC56128RwT interfaceC56128RwT;
        InterfaceC55632Rlu c54369R2t;
        if (this instanceof C51667OxK) {
            C51667OxK c51667OxK = (C51667OxK) this;
            P3F p3f = L6K.A00;
            InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51667OxK).A00;
            c51667OxK.A01 = (L6K) interfaceC56103Rvt.AfJ(p3f);
            c51667OxK.A02 = (InterfaceC56151Rwq) interfaceC56103Rvt.AfJ(InterfaceC56151Rwq.A00);
            P3F p3f2 = InterfaceC56152Rwr.A00;
            if (interfaceC56103Rvt.BVx(p3f2)) {
                InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) interfaceC56103Rvt.AfJ(p3f2);
                c51667OxK.A03 = interfaceC56152Rwr;
                C24750yX.A0F(interfaceC56152Rwr);
                interfaceC56152Rwr.A7j(c51667OxK.A05);
            }
            if (A09(c51667OxK, InterfaceC56061Rv9.A03, false)) {
                c51667OxK.A09 = false;
                return;
            }
            return;
        }
        if (this instanceof C51671OxO) {
            C51671OxO c51671OxO = (C51671OxO) this;
            C51678OxX c51678OxX = (C51678OxX) ((L6K) ((R5S) c51671OxO).A00.AfJ(L6K.A00));
            c51671OxO.A00 = c51678OxX.A0i;
            c51678OxX.A0h.A01(c51671OxO.A01);
            return;
        }
        if (this instanceof C51678OxX) {
            C51678OxX c51678OxX2 = (C51678OxX) this;
            P3F p3f3 = InterfaceC56150Rwp.A04;
            InterfaceC56103Rvt interfaceC56103Rvt2 = ((R5S) c51678OxX2).A00;
            if (interfaceC56103Rvt2.BVx(p3f3)) {
                InterfaceC56150Rwp interfaceC56150Rwp = (InterfaceC56150Rwp) interfaceC56103Rvt2.AfJ(p3f3);
                QEI qei = c51678OxX2.A09;
                if (qei == null) {
                    qei = new QEI(c51678OxX2);
                    c51678OxX2.A09 = qei;
                }
                interfaceC56150Rwp.D2C(qei);
                QEH qeh = c51678OxX2.A08;
                if (qeh == null) {
                    qeh = new QEH(c51678OxX2);
                    c51678OxX2.A08 = qeh;
                }
                interfaceC56150Rwp.D1v(qeh);
                C52637Pqj c52637Pqj = c51678OxX2.A07;
                if (c52637Pqj == null) {
                    InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX2.A0i;
                    c52637Pqj = new C52637Pqj();
                    c52637Pqj.A04 = true;
                    c52637Pqj.A03 = interfaceC56033Ruf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c51678OxX2.A07 = c52637Pqj;
                }
                interfaceC56150Rwp.D2B(c52637Pqj);
            }
            P3F p3f4 = InterfaceC56128RwT.A00;
            if (!interfaceC56103Rvt2.BVx(p3f4)) {
                return;
            }
            interfaceC56128RwT = (InterfaceC56128RwT) interfaceC56103Rvt2.AfJ(p3f4);
            c54369R2t = c51678OxX2.A0B;
            if (c54369R2t == null) {
                c54369R2t = new C54368R2s(c51678OxX2);
                c51678OxX2.A0B = c54369R2t;
            }
        } else {
            if (!(this instanceof C51666OxJ)) {
                if (!(this instanceof C51670OxN)) {
                    if (this instanceof OxR) {
                        OxR oxR = (OxR) this;
                        P3F p3f5 = InterfaceC56151Rwq.A00;
                        InterfaceC56103Rvt interfaceC56103Rvt3 = ((R5S) oxR).A00;
                        if (interfaceC56103Rvt3.BVx(p3f5)) {
                            oxR.A06 = (InterfaceC56151Rwq) interfaceC56103Rvt3.AfJ(p3f5);
                        }
                        C53874Qhl c53874Qhl = oxR.A03;
                        InterfaceC56103Rvt interfaceC56103Rvt4 = c53874Qhl.A07;
                        InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt4.AfJ(InterfaceC56149Rwo.A01);
                        AnonymousClass066.A00(interfaceC56160RwzAfJ);
                        c53874Qhl.A06 = (InterfaceC56149Rwo) interfaceC56160RwzAfJ;
                        interfaceC56103Rvt4.Afr(InterfaceC56043Rur.A00);
                        return;
                    }
                    return;
                }
                C51670OxN c51670OxN = (C51670OxN) this;
                Q6E q6e = InterfaceC56158Rwx.A00;
                InterfaceC56103Rvt interfaceC56103Rvt5 = ((R5S) c51670OxN).A00;
                InterfaceC56158Rwx interfaceC56158RwxA02 = InterfaceC56103Rvt.A02(interfaceC56103Rvt5, q6e);
                InterfaceC56152Rwr interfaceC56152Rwr2 = (InterfaceC56152Rwr) interfaceC56103Rvt5.AfJ(InterfaceC56152Rwr.A00);
                c51670OxN.A00 = interfaceC56152Rwr2;
                C24750yX.A0F(interfaceC56152Rwr2);
                interfaceC56152Rwr2.A7j(c51670OxN.A01);
                R8Z r8z = new R8Z(c51670OxN, interfaceC56158RwxA02);
                R8R r8r = new R8R();
                C54469R7c c54469R7c = new C54469R7c(r8r);
                r8r.A05 = c54469R7c;
                r8r.A06 = new N2I(c54469R7c);
                r8r.A07 = r8z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51670OxN.A03 = r8r;
                InterfaceC56152Rwr interfaceC56152Rwr3 = c51670OxN.A00;
                C24750yX.A0F(interfaceC56152Rwr3);
                R8R r8r2 = c51670OxN.A03;
                C24750yX.A0F(r8r2);
                interfaceC56152Rwr3.D6R(r8r2);
                return;
            }
            C51666OxJ c51666OxJ = (C51666OxJ) this;
            P3F p3f6 = InterfaceC56151Rwq.A00;
            InterfaceC56103Rvt interfaceC56103Rvt6 = ((R5S) c51666OxJ).A00;
            InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) InterfaceC56103Rvt.A01(interfaceC56103Rvt6, p3f6);
            InterfaceC55933Rsk c54453R6m = c51666OxJ.A02;
            if (c54453R6m == null) {
                c54453R6m = new C54453R6m(c51666OxJ, 3);
                c51666OxJ.A02 = c54453R6m;
            }
            interfaceC56151Rwq.A7M(c54453R6m);
            if (!A09(c51666OxJ, InterfaceC56146Rwl.A00, C18N.A0g())) {
                return;
            }
            P3F p3f7 = InterfaceC56128RwT.A00;
            if (!interfaceC56103Rvt6.BVx(p3f7)) {
                return;
            }
            interfaceC56128RwT = (InterfaceC56128RwT) InterfaceC56103Rvt.A01(interfaceC56103Rvt6, p3f7);
            c54369R2t = c51666OxJ.A01;
            if (c54369R2t == null) {
                c54369R2t = new C54369R2t(c51666OxJ);
                c51666OxJ.A01 = c54369R2t;
            }
        }
        P2U p2u = (P2U) interfaceC56128RwT;
        p2u.A04.A01(c54369R2t);
        c54369R2t.CIk(p2u.A01, p2u.A00);
    }

    @Override // p000X.InterfaceC55995Rtw
    public void pause() {
        boolean z;
        C53777Qau c53777Qau;
        if (this instanceof C51672OxP) {
            z = false;
            c53777Qau = ((C51672OxP) this).A07;
        } else {
            if (!(this instanceof C51673OxQ)) {
                if (this instanceof C51665OxI) {
                    C51665OxI.A00((C51665OxI) this);
                    return;
                }
                return;
            }
            z = false;
            c53777Qau = ((C51673OxQ) this).A07;
        }
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void release() {
        if (this instanceof C51672OxP) {
            C51672OxP c51672OxP = (C51672OxP) this;
            synchronized (this) {
                TextureView textureView = c51672OxP.A06;
                c51672OxP.A06 = null;
                Iterator it = c51672OxP.A00.A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC55933Rsk) it.next()).CMH(c51672OxP.A06);
                }
                if (textureView != null) {
                    textureView.setSurfaceTextureListener(null);
                }
                C53777Qau c53777Qau = c51672OxP.A07;
                c51672OxP.A07 = null;
                if (c53777Qau != null) {
                    c53777Qau.A01();
                }
            }
        }
        if (this instanceof C51678OxX) {
            C51678OxX c51678OxX = (C51678OxX) this;
            QZf qZfA00 = C51678OxX.A00(c51678OxX);
            qZfA00.A00 = 0;
            if (qZfA00.A02) {
                qZfA00.A00();
            }
            qZfA00.A01 = null;
            P3F p3f = InterfaceC56150Rwp.A04;
            InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51678OxX).A00;
            if (interfaceC56103Rvt.BVx(p3f)) {
                InterfaceC56150Rwp interfaceC56150Rwp = (InterfaceC56150Rwp) interfaceC56103Rvt.AfJ(p3f);
                interfaceC56150Rwp.D2C(null);
                interfaceC56150Rwp.D1v(null);
                interfaceC56150Rwp.D2B(null);
            }
            P3F p3f2 = InterfaceC56128RwT.A00;
            if (interfaceC56103Rvt.BVx(p3f2)) {
                InterfaceC56128RwT interfaceC56128RwT = (InterfaceC56128RwT) interfaceC56103Rvt.AfJ(p3f2);
                InterfaceC55632Rlu c54368R2s = c51678OxX.A0B;
                if (c54368R2s == null) {
                    c54368R2s = new C54368R2s(c51678OxX);
                    c51678OxX.A0B = c54368R2s;
                }
                ((P2U) interfaceC56128RwT).A04.A02(c54368R2s);
                return;
            }
            return;
        }
        if (this instanceof C51665OxI) {
            C51665OxI c51665OxI = (C51665OxI) this;
            QX0 qx0 = c51665OxI.A05;
            if (qx0 != null) {
                c51665OxI.A0B = new CountDownLatch(1);
                c51665OxI.A07.A01.sendEmptyMessage(3);
                C8DN c8dn = qx0.A02;
                if (c8dn != null) {
                    c8dn.A0A();
                    qx0.A02 = null;
                }
                QH2 qh2 = qx0.A03;
                boolean zA1U = AnonymousClass001.A1U(AbstractC50864Ofz.A0t(qh2, QH2.A07, C18N.A0g()));
                C8DN c8dn2 = (C8DN) qh2.A00.remove(QH2.A0D);
                if (zA1U && c8dn2 != null) {
                    c8dn2.A0A();
                }
                InterfaceC56103Rvt interfaceC56103Rvt2 = ((R5S) c51665OxI).A00;
                InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00);
                if (C18O.A1Y(interfaceC56103Rvt2.Afr(InterfaceC56062RvB.A09), true)) {
                    interfaceC56157Rww.CkZ("GlCanvasFrameAvailableListenerThread");
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof C51670OxN) {
            C51670OxN c51670OxN = (C51670OxN) this;
            InterfaceC56152Rwr interfaceC56152Rwr = c51670OxN.A00;
            C24750yX.A0F(interfaceC56152Rwr);
            interfaceC56152Rwr.Cpd(c51670OxN.A01);
            return;
        }
        if (!(this instanceof C51673OxQ)) {
            if (!(this instanceof OxR)) {
                if (this instanceof C51666OxJ) {
                    C51666OxJ c51666OxJ = (C51666OxJ) this;
                    InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) InterfaceC56103Rvt.A01(((R5S) c51666OxJ).A00, InterfaceC56151Rwq.A00);
                    InterfaceC55933Rsk c54453R6m = c51666OxJ.A02;
                    if (c54453R6m == null) {
                        c54453R6m = new C54453R6m(c51666OxJ, 3);
                        c51666OxJ.A02 = c54453R6m;
                    }
                    interfaceC56151Rwq.CpQ(c54453R6m);
                    return;
                }
                return;
            }
            OxR oxR = (OxR) this;
            oxR.A09 = null;
            oxR.A08.A00();
            C53874Qhl c53874Qhl = oxR.A03;
            if (c53874Qhl.A02.getLooper() != Looper.myLooper()) {
                c53874Qhl.A02.post(new RunnableC54743RLn(c53874Qhl));
                return;
            }
            c53874Qhl.A09.clear();
            c53874Qhl.A0A.clear();
            c53874Qhl.A04.clear();
            c53874Qhl.A03.clear();
            c53874Qhl.A05.clear();
            return;
        }
        C51673OxQ c51673OxQ = (C51673OxQ) this;
        synchronized (this) {
            TextureView textureView2 = c51673OxQ.A05;
            c51673OxQ.A05 = null;
            Iterator it2 = c51673OxQ.A02.A00.iterator();
            while (it2.hasNext()) {
                ((InterfaceC55933Rsk) it2.next()).CMH(c51673OxQ.A05);
            }
            if (textureView2 != null) {
                textureView2.setSurfaceTextureListener(null);
            }
            C53777Qau c53777Qau2 = c51673OxQ.A07;
            c51673OxQ.A07 = null;
            if (c53777Qau2 != null) {
                c53777Qau2.A01();
            }
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void resume() {
        boolean z;
        C53777Qau c53777Qau;
        if (this instanceof C51672OxP) {
            z = true;
            c53777Qau = ((C51672OxP) this).A07;
        } else {
            if (!(this instanceof C51673OxQ)) {
                if (this instanceof C51665OxI) {
                    C51665OxI c51665OxI = (C51665OxI) this;
                    C54137Qq0 c54137Qq0 = c51665OxI.A07;
                    C54130Qpt c54130Qpt = c54137Qq0.A03.A09;
                    C24750yX.A0C(c54130Qpt);
                    c54130Qpt.A05 = false;
                    if (c51665OxI.A05 != null) {
                        c54137Qq0.A01.sendEmptyMessage(1);
                        return;
                    }
                    return;
                }
                return;
            }
            z = true;
            c53777Qau = ((C51673OxQ) this).A07;
        }
        if (c53777Qau != null) {
            c53777Qau.A0D = z;
        }
    }
}
