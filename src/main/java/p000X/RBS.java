package p000X;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBS implements InterfaceC55825RqL {
    public QYP A00;
    public RBR A01;

    @Override // p000X.InterfaceC55825RqL
    public InterfaceC56029Rua AJH(Context context, EGLContext eGLContext, EGLDisplay eGLDisplay, EGLSurface eGLSurface, C8DN c8dn, InterfaceC55907Rs9 interfaceC55907Rs9, C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, QSX qsx, Integer num) {
        QH2 qh2;
        C24750yX.A0G(num, 3);
        if (c54044Qmv == null) {
            throw AnonymousClass001.A0O();
        }
        R62 r62 = null;
        QYP qyp = this.A00;
        C24750yX.A0G(qyp, 9);
        RBR rbr = new RBR();
        rbr.A06 = context;
        rbr.A0C = interfaceC55907Rs9;
        rbr.A0G = c53734QZx;
        rbr.A0I = qyp;
        rbr.A0Q = AbstractC50863Ofy.A15();
        rbr.A0P = AnonymousClass001.A0w();
        rbr.A0N = AnonymousClass001.A0S();
        rbr.A0B = new R36();
        Object obj = RBR.A0g;
        rbr.A0M = obj;
        rbr.A0D = (QYK) qyp.A00(QYP.A01, QYK.A01);
        rbr.A05 = -1;
        rbr.A03 = -1;
        rbr.A0b = c54044Qmv;
        rbr.A0L = qsx;
        RBR.A0f = qsx.A2I();
        rbr.A04 = AnonymousClass001.A01(qyp.A00(QYP.A07, 60000));
        rbr.A02 = AnonymousClass001.A01(qyp.A00(QYP.A06, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)));
        Q8V q8v = QYP.A0B;
        C24750yX.A0G(q8v, 0);
        Map map = qyp.A00;
        Handler handler = (Handler) map.get(q8v);
        if (handler != null) {
            rbr.A09 = null;
            rbr.A08 = handler;
        } else if (AnonymousClass001.A1U(qyp.A00(QYP.A0F, false))) {
            rbr.A09 = null;
            rbr.A08 = null;
        } else {
            HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V(AbstractC10760Rg.A0V("AR-Frame-Lite-Renderer-Render-Thread-", rbr.hashCode()));
            rbr.A09 = handlerThreadA0V;
            Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadA0V);
            if (looperA0L == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            rbr.A08 = new Handler(looperA0L);
        }
        Q8V q8v2 = QYP.A0A;
        C24750yX.A0G(q8v2, 0);
        Object obj2 = map.get(q8v2);
        if (obj2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55917RsL interfaceC55917RsL = (InterfaceC55917RsL) obj2;
        rbr.A0H = interfaceC55917RsL;
        C52399Pmf c52399PmfALa = interfaceC55917RsL.ALa(eGLContext, rbr.A08, new C54354R2b(rbr), c8dn, c53734QZx, rbr.A0b, qsx, obj);
        rbr.A0J = c52399PmfALa;
        c52399PmfALa.A00.resume();
        InterfaceC56149Rwo interfaceC56149Rwo = (InterfaceC56149Rwo) c52399PmfALa.A00.AfJ(InterfaceC56149Rwo.A01);
        rbr.A0A = interfaceC56149Rwo;
        C51665OxI c51665OxI = (C51665OxI) interfaceC56149Rwo;
        c51665OxI.A09 = new C54355R2c(rbr);
        rbr.A07 = c51665OxI.A01;
        Q8V q8v3 = QYP.A08;
        C24750yX.A0G(q8v3, 0);
        rbr.A0F = (InterfaceC56077RvR) map.get(q8v3);
        Q8V q8v4 = QYP.A09;
        C24750yX.A0G(q8v4, 0);
        map.get(q8v4);
        if (AnonymousClass001.A1U(qyp.A00(QYP.A03, false))) {
            rbr.A0U = true;
            rbr.A0O = AbstractC50863Ofy.A15();
            if (interfaceC55907Rs9 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            QjH qjH = c51665OxI.A07.A03;
            C24750yX.A0C(qjH);
            QX0 qx0 = c51665OxI.A05;
            if (qx0 == null || (qh2 = qx0.A03) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            r62 = new R62();
            r62.A01 = interfaceC55907Rs9;
            r62.A02 = new R6T();
            r62.A03 = new C53584QPs(qh2, qjH);
            r62.A00 = c8dn;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            rbr.A0U = qsx.A0S();
            rbr.A0O = null;
        }
        rbr.A0E = r62;
        rbr.A0T = AnonymousClass001.A1U(qyp.A00(QYP.A04, false));
        rbr.A0Y = AnonymousClass001.A1U(qyp.A00(QYP.A0D, false));
        rbr.A0X = AnonymousClass001.A1U(qyp.A00(QYP.A0C, false));
        rbr.A0Z = AnonymousClass001.A1U(qyp.A00(QYP.A0E, false));
        rbr.A00 = AnonymousClass001.A01(qyp.A00(QYP.A05, 5000));
        rbr.A0S = qsx.A0Q();
        InterfaceC56156Rwv interfaceC56156Rwv = c51665OxI.A07.A00;
        rbr.A0V = ((interfaceC56156Rwv instanceof InterfaceC56155Rwu) && ((InterfaceC56155Rwu) interfaceC56156Rwv).BYO()) || interfaceC55917RsL.Bc5();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = rbr;
        return rbr;
    }

    @Override // p000X.InterfaceC55825RqL
    public boolean BRb() {
        return true;
    }
}
