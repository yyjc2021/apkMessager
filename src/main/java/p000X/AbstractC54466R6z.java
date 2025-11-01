package p000X;

import android.os.ConditionVariable;
import android.view.TextureView;
import com.facebook.onecamera.outputcontrollers.camera.basic.BasicCameraOutputController;
import com.facebook.onecamera.outputcontrollers.touchgesture.basic.BasicTouchGestureOutputController;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.R6z */
/* loaded from: classes10.dex */
public abstract class AbstractC54466R6z implements InterfaceC55995Rtw {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public void A06() {
        if (this instanceof C51775P2g) {
            C51775P2g.A02((C51775P2g) this);
            return;
        }
        if (this instanceof P2U) {
            P2U p2u = (P2U) this;
            P2U.A01(p2u, new C55321RfK(p2u, 17));
            return;
        }
        if (this instanceof P2N) {
            P2N p2n = (P2N) this;
            p2n.A0D = true;
            InterfaceC55984Rtl interfaceC55984Rtl = p2n.A0C;
            if (interfaceC55984Rtl != null) {
                interfaceC55984Rtl.resume();
                return;
            }
            return;
        }
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).connect();
            }
            return;
        }
        if (this instanceof C51774P2f) {
            C51774P2f.A03((C51774P2f) this);
            return;
        }
        if (this instanceof C51771P2c) {
            C53777Qau c53777Qau = ((C51771P2c) this).A08;
            if (c53777Qau != null) {
                c53777Qau.A0D = true;
                return;
            }
            return;
        }
        if (this instanceof P2H) {
            P3F p3f = InterfaceC56152Rwr.A00;
            InterfaceC56103Rvt interfaceC56103Rvt = ((P37) this).A00;
            InterfaceC56152Rwr interfaceC56152Rwr = (InterfaceC56152Rwr) InterfaceC56103Rvt.A01(interfaceC56103Rvt, p3f);
            InterfaceC56149Rwo interfaceC56149Rwo = (InterfaceC56149Rwo) InterfaceC56103Rvt.A01(interfaceC56103Rvt, InterfaceC56149Rwo.A01);
            QSt qSt = InterfaceC56126RwR.A03;
            Object objAfr = interfaceC56103Rvt.Afr(qSt);
            if (objAfr == null) {
                throw AnonymousClass002.A05(qSt, "Configuration is not available: ", AnonymousClass001.A0k());
            }
            int iA01 = AnonymousClass001.A01(objAfr);
            QSt qSt2 = InterfaceC56126RwR.A02;
            Object objAfr2 = interfaceC56103Rvt.Afr(qSt2);
            if (objAfr2 == null) {
                throw AnonymousClass002.A05(qSt2, "Configuration is not available: ", AnonymousClass001.A0k());
            }
            int iA012 = AnonymousClass001.A01(objAfr2);
            R6E r6e = new R6E();
            r6e.A03 = new C54443R6b();
            r6e.A04 = new C51793P2y();
            r6e.A05 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r6e.A01 = iA01;
            r6e.A00 = iA012;
            R6E.A00(r6e);
            R6E.A01(r6e);
            interfaceC56152Rwr.D06(iA01, iA012, r6e);
            r6e.A02(iA01, iA012, 0);
            TextureView textureView = (TextureView) interfaceC56103Rvt.Afr(QDK.A03);
            if (textureView != null) {
                textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC54160QxP(interfaceC56149Rwo, interfaceC56152Rwr));
                return;
            }
            return;
        }
        if (this instanceof C51776P2h) {
            C51776P2h c51776P2h = (C51776P2h) this;
            ((InterfaceC56151Rwq) c51776P2h.A0D(InterfaceC56151Rwq.A00)).A7M(c51776P2h);
            InterfaceC55934Rsl interfaceC55934Rsl = c51776P2h.A0J;
            if (interfaceC55934Rsl != null) {
                interfaceC55934Rsl.DBf(c51776P2h.A0C);
                return;
            }
            return;
        }
        if (!(this instanceof P2Y)) {
            if (this instanceof P2W) {
                A0G.A00 = Boolean.valueOf(((P2W) this).A05);
                return;
            }
            return;
        }
        P2Y p2y = (P2Y) this;
        if (p2y.A00) {
            return;
        }
        p2y.A00 = true;
        C54043Qmt c54043Qmt = p2y.A02;
        InterfaceC55954RtA interfaceC55954RtA = p2y.A04;
        interfaceC55954RtA.hashCode();
        c54043Qmt.A0N.A01(interfaceC55954RtA);
        Q64 q64 = AbstractC53361QDt.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) p2y).A00;
        Number number = (Number) interfaceC56103Rvt2.Afq(q64);
        if (number != null) {
            c54043Qmt.A08(number.intValue());
        }
        interfaceC56103Rvt2.Afq(AbstractC53361QDt.A03);
        InterfaceC55913RsF interfaceC55913RsF = (InterfaceC55913RsF) interfaceC56103Rvt2.Afq(AbstractC53361QDt.A02);
        if (interfaceC55913RsF != null) {
            c54043Qmt.A0A(interfaceC55913RsF);
        }
        Object objAfq = interfaceC56103Rvt2.Afq(AbstractC53361QDt.A07);
        c54043Qmt.A0I = AnonymousClass001.A1U(objAfq != null ? objAfq : true);
        Q64 q642 = AbstractC53361QDt.A04;
        Object objA0g = C18N.A0g();
        Object objAfq2 = interfaceC56103Rvt2.Afq(q642);
        if (objAfq2 != null) {
            objA0g = objAfq2;
        }
        c54043Qmt.A0E = AnonymousClass001.A1U(objA0g);
        InterfaceC56101Rvr interfaceC56101RvrA00 = (InterfaceC56101Rvr) interfaceC56103Rvt2.Afq(AbstractC53361QDt.A01);
        if (interfaceC56101RvrA00 == null) {
            interfaceC56101RvrA00 = P2Y.A00(interfaceC55913RsF);
        }
        c54043Qmt.A07 = interfaceC56101RvrA00;
        c54043Qmt.A0P.D5l(!interfaceC56103Rvt2.BVx(InterfaceC56152Rwr.A00));
        Boolean bool = (Boolean) interfaceC56103Rvt2.Afq(AbstractC53361QDt.A05);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            c54043Qmt.A0G = zBooleanValue;
            c54043Qmt.A0O.D1F(zBooleanValue);
        }
        interfaceC56103Rvt2.Afq(AbstractC53361QDt.A06);
        c54043Qmt.A0C(true);
    }

    public void A07() {
        C53777Qau c53777Qau;
        if (this instanceof C51775P2g) {
            C51775P2g.A01((C51775P2g) this);
            return;
        }
        if (this instanceof P2U) {
            P2U p2u = (P2U) this;
            P2U.A01(p2u, new C55321RfK(p2u, 18));
            return;
        }
        if (this instanceof P2N) {
            P2N p2n = (P2N) this;
            p2n.A0D = false;
            InterfaceC55984Rtl interfaceC55984Rtl = p2n.A0C;
            if (interfaceC55984Rtl != null) {
                P30 p30 = p2n.A07;
                if (p30 != null) {
                    p30.A0W = false;
                }
                interfaceC55984Rtl.pause();
                return;
            }
            return;
        }
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).disconnect();
            }
            return;
        }
        if (this instanceof C51774P2f) {
            C51774P2f.A02((C51774P2f) this);
            return;
        }
        if (this instanceof C51776P2h) {
            C51776P2h c51776P2h = (C51776P2h) this;
            ((InterfaceC56151Rwq) c51776P2h.A0D(InterfaceC56151Rwq.A00)).CpQ(c51776P2h);
            InterfaceC55934Rsl interfaceC55934Rsl = c51776P2h.A0J;
            if (interfaceC55934Rsl != null) {
                interfaceC55934Rsl.stop();
            }
            c51776P2h.A0B.post(new RunnableC54775RMt(c51776P2h));
            return;
        }
        if (this instanceof P2Y) {
            P2Y p2y = (P2Y) this;
            if (p2y.A00) {
                p2y.A00 = false;
                C54043Qmt c54043Qmt = p2y.A02;
                C54043Qmt.A03(c54043Qmt, p2y.A04);
                c54043Qmt.A06();
                return;
            }
            return;
        }
        if (this instanceof P2W) {
            P2W p2w = (P2W) this;
            p2w.A04 = false;
            p2w.A03 = false;
            p2w.A02 = false;
            return;
        }
        if (!(this instanceof C51771P2c) || (c53777Qau = ((C51771P2c) this).A08) == null) {
            return;
        }
        c53777Qau.A0D = false;
    }

    public void A08() {
        boolean zA1W;
        if (this instanceof P2V) {
            P2V p2v = (P2V) this;
            InterfaceC56140Rwf interfaceC56140Rwf = p2v.A05;
            Integer num = p2v.A08;
            InterfaceC55935Rsm interfaceC55935RsmAJG = interfaceC56140Rwf.AJG(p2v.A09, p2v.A0G, num);
            R8S r8s = p2v.A0C;
            InterfaceC22331Ajs interfaceC22331Ajs = p2v.A0E;
            if (interfaceC22331Ajs == null) {
                interfaceC22331Ajs = (InterfaceC22331Ajs) ((P38) p2v).A00.AfK(InterfaceC22331Ajs.A00);
            }
            C52751Psm c52751Psm = p2v.A0F;
            r8s.A00 = interfaceC22331Ajs;
            r8s.A02 = c52751Psm;
            InterfaceC55935Rsm interfaceC55935Rsm = r8s.A01;
            if (interfaceC55935Rsm != null) {
                interfaceC55935Rsm.release();
            }
            r8s.A01 = interfaceC55935RsmAJG;
            return;
        }
        if (this instanceof P2N) {
            P2N p2n = (P2N) this;
            P2N.A00(p2n);
            QRD qrd = p2n.A04;
            if (qrd == null) {
                C24750yX.A0O("arEngineHelper");
                throw C0RU.createAndThrow();
            }
            InterfaceC56103Rvt interfaceC56103Rvt = ((P38) p2n).A00;
            C24750yX.A0C(interfaceC56103Rvt);
            qrd.A00 = new ViewOnTouchListenerC54172Qxe();
            P3F p3f = InterfaceC56151Rwq.A00;
            if (interfaceC56103Rvt.BVx(p3f)) {
                InterfaceC56151Rwq interfaceC56151Rwq = (InterfaceC56151Rwq) interfaceC56103Rvt.AfJ(p3f);
                qrd.A08 = interfaceC56151Rwq;
                if (interfaceC56151Rwq == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC56151Rwq.A7M(qrd.A07);
            }
            P3F p3f2 = InterfaceC56150Rwp.A04;
            if (interfaceC56103Rvt.BVx(p3f2)) {
                InterfaceC56150Rwp interfaceC56150Rwp = (InterfaceC56150Rwp) interfaceC56103Rvt.AfJ(p3f2);
                qrd.A01 = interfaceC56150Rwp;
                if (interfaceC56150Rwp == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC56150Rwp.D3G(qrd.A00);
                qrd.A00();
            }
            P3F p3f3 = InterfaceC56139Rwe.A00;
            if (interfaceC56103Rvt.BVx(p3f3)) {
                InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(p3f3);
                C24750yX.A0C(interfaceC56160RwzAfJ);
                qrd.A02(AnonymousClass001.A0v(((InterfaceC56139Rwe) interfaceC56160RwzAfJ).B9q()));
                return;
            }
            return;
        }
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).BTa();
            }
            return;
        }
        if (this instanceof P2W) {
            P2W p2w = (P2W) this;
            P3F p3f4 = L6K.A00;
            InterfaceC56103Rvt interfaceC56103Rvt2 = ((P38) p2w).A00;
            if (interfaceC56103Rvt2.BVx(p3f4)) {
                C51678OxX c51678OxX = (C51678OxX) ((L6K) p2w.A0D(p3f4));
                p2w.A0D = c51678OxX.A0i;
                zA1W = C18O.A1W(c51678OxX.A0g, EnumC52151Pdb.CAMERA2);
            } else {
                C54043Qmt c54043Qmt = ((P2Y) ((InterfaceC56133RwY) p2w.A0D(InterfaceC56133RwY.A00))).A02;
                p2w.A0D = c54043Qmt.A0O;
                zA1W = C18O.A1W(c54043Qmt.A0M, EnumC52151Pdb.CAMERA2);
            }
            p2w.A05 = zA1W;
            if (p2w.A0D != null) {
                p2w.A0D.A6D(p2w.A06);
            }
            p2w.A0C = (InterfaceC56148Rwn) p2w.A0D(InterfaceC56148Rwn.A01);
            p2w.A00 = AbstractC52933Pvv.A00(interfaceC56103Rvt2.getContext(), p2w.A09);
            ((InterfaceC56152Rwr) p2w.A0D(InterfaceC56152Rwr.A00)).D2G(InterfaceC56056Rv4.A00, p2w.A00);
            P2W.A00(p2w).CmM(p2w.A07, C8F8.A07);
            RAT ratA00 = P2W.A00(p2w);
            InterfaceC55872RrR interfaceC55872RrR = p2w.A08;
            C24750yX.A0G(interfaceC55872RrR, 0);
            QWc qWc = ratA00.A01;
            qWc.A01[interfaceC55872RrR.B9m().ordinal()] = interfaceC55872RrR;
            QWc.A00(qWc);
        }
    }

    public void A09() {
        C53777Qau c53777Qau;
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).pause();
            }
            return;
        }
        if (this instanceof C51774P2f) {
            C51774P2f.A02((C51774P2f) this);
            return;
        }
        if (this instanceof C51775P2g) {
            C51775P2g.A01((C51775P2g) this);
            return;
        }
        if (this instanceof C51769P2a) {
            R66 r66 = ((C51769P2a) this).A00.A0K;
            if (r66 != null) {
                C54122Qpj c54122Qpj = r66.A00;
                c54122Qpj.A0G = false;
                c54122Qpj.A05.post(c54122Qpj.A0B);
                return;
            }
            return;
        }
        if (this instanceof P2Y) {
            P2Y p2y = (P2Y) this;
            InterfaceC56103Rvt.A02(((P38) p2y).A00, InterfaceC56158Rwx.A00).C3f(19, "camera_pausing");
            p2y.A02.A06();
        } else {
            if (this instanceof P2W) {
                P2W p2w = (P2W) this;
                p2w.A04 = false;
                p2w.A03 = false;
                p2w.A02 = false;
                return;
            }
            if (!(this instanceof C51771P2c) || (c53777Qau = ((C51771P2c) this).A08) == null) {
                return;
            }
            c53777Qau.A0D = false;
        }
    }

    public void A0A() {
        C8F9 c8f9;
        if (this instanceof C51775P2g) {
            C51775P2g c51775P2g = (C51775P2g) this;
            c51775P2g.A0Q.A00();
            c51775P2g.A0U = null;
            c51775P2g.A0E = null;
            c8f9 = c51775P2g.A0R;
        } else {
            if (this instanceof P2V) {
                P2V p2v = (P2V) this;
                InterfaceC56152Rwr interfaceC56152Rwr = p2v.A07;
                if (interfaceC56152Rwr != null) {
                    interfaceC56152Rwr.Cpd(p2v.A0D);
                }
                R8S r8s = p2v.A0C;
                InterfaceC55935Rsm interfaceC55935Rsm = r8s.A01;
                if (interfaceC55935Rsm != null) {
                    interfaceC55935Rsm.release();
                }
                r8s.A01 = null;
                return;
            }
            if (this instanceof P2U) {
                P2U p2u = (P2U) this;
                InterfaceC56160Rwz interfaceC56160RwzA0D = p2u.A0D(InterfaceC56151Rwq.A00);
                C24750yX.A0C(interfaceC56160RwzA0D);
                ((InterfaceC56151Rwq) interfaceC56160RwzA0D).CpQ((InterfaceC55933Rsk) p2u.A05.getValue());
                return;
            }
            if (this instanceof P2N) {
                P2N p2n = (P2N) this;
                if (p2n.A04 == null) {
                    C24750yX.A0O("arEngineHelper");
                    throw C0RU.createAndThrow();
                }
                p2n.A0D = false;
                InterfaceC55984Rtl interfaceC55984Rtl = p2n.A0C;
                if (interfaceC55984Rtl != null) {
                    interfaceC55984Rtl.release();
                }
                p2n.A0C = null;
                p2n.A0A = null;
                p2n.A08 = null;
                p2n.A0B = null;
                p2n.A09 = null;
                p2n.A01 = 0;
                p2n.A00 = 0;
                p2n.A03 = 0;
                p2n.A02 = 0;
                ((InterfaceC56157Rww) ((P38) p2n).A00.AfK(InterfaceC56157Rww.A00)).CkZ("ArEngineRenderThread");
                return;
            }
            if (this instanceof BasicTouchGestureOutputController) {
                ((BasicTouchGestureOutputController) this).A01 = null;
                return;
            }
            if (this instanceof BasicCameraOutputController) {
                BasicCameraOutputController basicCameraOutputController = (BasicCameraOutputController) this;
                C54043Qmt c54043Qmt = basicCameraOutputController.A00;
                if (c54043Qmt != null) {
                    c54043Qmt.A0O.CzB(null);
                }
                basicCameraOutputController.A00 = null;
                return;
            }
            if (this instanceof P3I) {
                P3I p3i = (P3I) this;
                p3i.A00 = null;
                p3i.A01 = null;
                return;
            }
            if (!(this instanceof P3D)) {
                if (this instanceof P36) {
                    Iterator it = ((P36) this).A00.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC55995Rtw) it.next()).release();
                    }
                    return;
                }
                if (this instanceof P2K) {
                    P2K p2k = (P2K) this;
                    p2k.A04 = null;
                    p2k.A02 = null;
                    p2k.A03 = null;
                    return;
                }
                if (this instanceof C51778P2j) {
                    C51778P2j c51778P2j = (C51778P2j) this;
                    c51778P2j.A01 = null;
                    c51778P2j.A02 = null;
                    return;
                }
                if (this instanceof C51774P2f) {
                    C51774P2f c51774P2f = (C51774P2f) this;
                    c51774P2f.A0F.A00();
                    c51774P2f.A0R = null;
                    return;
                }
                if (this instanceof C51776P2h) {
                    C51776P2h c51776P2h = (C51776P2h) this;
                    c51776P2h.A0J = null;
                    c51776P2h.A0E.A00();
                    c51776P2h.A0D.A00();
                    c51776P2h.A0B.post(new RunnableC54776RMu(c51776P2h));
                    return;
                }
                if (this instanceof C51770P2b) {
                    C51770P2b c51770P2b = (C51770P2b) this;
                    c51770P2b.A05 = null;
                    c51770P2b.A04 = null;
                    c51770P2b.A06 = null;
                    return;
                }
                if (this instanceof P2Y) {
                    P2Y p2y = (P2Y) this;
                    P3F p3f = InterfaceC56151Rwq.A00;
                    if (((P38) p2y).A00.BVx(p3f)) {
                        ((InterfaceC56151Rwq) p2y.A0D(p3f)).CpQ(p2y.A01);
                    }
                    C54043Qmt c54043Qmt2 = p2y.A02;
                    QWR qwr = c54043Qmt2.A0S;
                    if (c54043Qmt2.A0T) {
                        qwr.A00 = null;
                    } else {
                        qwr.A01 = null;
                    }
                    p2y.A03.release();
                    return;
                }
                if (!(this instanceof P2W)) {
                    if (this instanceof C51771P2c) {
                        C51771P2c.A00((C51771P2c) this);
                        return;
                    }
                    return;
                } else {
                    P2W p2w = (P2W) this;
                    if (p2w.A0D != null) {
                        p2w.A0D.Coo(p2w.A06);
                    }
                    p2w.A0D = null;
                    p2w.A0C = null;
                    return;
                }
            }
            P3D p3d = (P3D) this;
            C54043Qmt c54043Qmt3 = p3d.A00;
            if (c54043Qmt3 != null) {
                InterfaceC55954RtA interfaceC55954RtA = p3d.A02;
                C54043Qmt.A03(c54043Qmt3, interfaceC55954RtA);
                interfaceC55954RtA.C0s();
                p3d.A00 = null;
            }
            c8f9 = p3d.A01;
        }
        c8f9.A00();
    }

    public void A0B() {
        C53777Qau c53777Qau;
        R66 r66;
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).resume();
            }
            return;
        }
        if (this instanceof C51774P2f) {
            C51774P2f.A03((C51774P2f) this);
            return;
        }
        if (this instanceof C51775P2g) {
            C51775P2g.A02((C51775P2g) this);
            return;
        }
        if (this instanceof C51769P2a) {
            C51769P2a c51769P2a = (C51769P2a) this;
            if (!AnonymousClass001.A1U(InterfaceC56103Rvt.A03(InterfaceC56060Rv8.A01, ((P38) c51769P2a).A00, C18N.A0g())) || (r66 = c51769P2a.A00.A0K) == null) {
                return;
            }
            C54122Qpj c54122Qpj = r66.A00;
            c54122Qpj.A0G = true;
            c54122Qpj.A05.post(c54122Qpj.A0A);
            if (c54122Qpj.A0D) {
                ConditionVariable conditionVariable = c54122Qpj.A04;
                conditionVariable.block();
                conditionVariable.close();
                return;
            }
            return;
        }
        if (this instanceof P2Y) {
            P2Y p2y = (P2Y) this;
            C54043Qmt c54043Qmt = p2y.A02;
            InterfaceC55954RtA interfaceC55954RtA = p2y.A04;
            interfaceC55954RtA.hashCode();
            c54043Qmt.A0N.A01(interfaceC55954RtA);
            c54043Qmt.A0C(true);
            return;
        }
        if (this instanceof P2W) {
            A0G.A00 = Boolean.valueOf(((P2W) this).A05);
        } else {
            if (!(this instanceof C51771P2c) || (c53777Qau = ((C51771P2c) this).A08) == null) {
                return;
            }
            c53777Qau.A0D = true;
        }
    }

    public void A0C() {
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void BTa() {
        C06D.A06(this.A00, "Observer not initialized.");
        A08();
    }

    @Override // p000X.InterfaceC55995Rtw
    public void Ci2() {
        C06D.A06(this.A00, "Observer not initialized.");
        if (this instanceof P36) {
            Iterator it = ((P36) this).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC55995Rtw) it.next()).Ci2();
            }
        } else if (this instanceof P3D) {
            P3D p3d = (P3D) this;
            Object objAfq = ((P3E) p3d).A00.Afq(InterfaceC56162Rx1.A00);
            if (objAfq != null) {
                p3d.A01.A01(objAfq);
            }
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void ClL() {
        C06D.A06(this.A00, "Observer cannot reconfigure, not initialized.");
        if (this.A02) {
            if (this instanceof P36) {
                Iterator it = ((P36) this).A00.iterator();
                while (it.hasNext()) {
                    ((InterfaceC55995Rtw) it.next()).ClL();
                }
                return;
            }
            if (this instanceof P2Y) {
                P2Y p2y = (P2Y) this;
                if (p2y.A00) {
                    Q64 q64 = AbstractC53361QDt.A00;
                    InterfaceC56103Rvt interfaceC56103Rvt = ((P38) p2y).A00;
                    Number number = (Number) interfaceC56103Rvt.Afq(q64);
                    if (number != null) {
                        p2y.A02.A08(number.intValue());
                    }
                    InterfaceC55913RsF interfaceC55913RsF = (InterfaceC55913RsF) interfaceC56103Rvt.Afq(AbstractC53361QDt.A02);
                    if (interfaceC55913RsF != null) {
                        p2y.A02.A0A(interfaceC55913RsF);
                    }
                    InterfaceC56101Rvr interfaceC56101Rvr = (InterfaceC56101Rvr) interfaceC56103Rvt.Afq(AbstractC53361QDt.A01);
                    if (interfaceC56101Rvr != null) {
                        p2y.A02.A07 = interfaceC56101Rvr;
                    } else {
                        p2y.A02.A07 = P2Y.A00(interfaceC55913RsF);
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void connect() {
        C06D.A06(this.A00, "Observer not initialized.");
        if (this.A02) {
            return;
        }
        this.A02 = true;
        if (this.A03) {
            A06();
            this.A01 = true;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void disable() {
        C06D.A06(this.A00, "Observer cannot disable, not initialized.");
        if (this.A03) {
            this.A03 = false;
            if (this instanceof P2Y) {
                A07();
            }
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void disconnect() {
        C06D.A06(this.A00, "Observer not initialized.");
        if (this.A02) {
            if (this.A01) {
                A07();
                this.A01 = false;
            }
            this.A02 = false;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void init() {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        this.A03 = true;
        this.A01 = false;
        A0C();
    }

    @Override // p000X.InterfaceC55995Rtw
    public void pause() {
        C06D.A06(this.A00, "Observer cannot pause, not initialized.");
        if (this.A02) {
            A09();
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public final void release() {
        if (this.A00) {
            A0A();
            this.A03 = false;
            this.A00 = false;
            this.A01 = false;
        }
    }

    @Override // p000X.InterfaceC55995Rtw
    public void resume() {
        C06D.A06(this.A00, "Observer cannot resume, not initialized.");
        if (this.A02) {
            A0B();
        }
    }
}
