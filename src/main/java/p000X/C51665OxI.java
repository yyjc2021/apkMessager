package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import redex.C$StoreFenceHelper;

/* renamed from: X.OxI */
/* loaded from: classes10.dex */
public final class C51665OxI extends R5S implements InterfaceC56149Rwo, InterfaceC55682Rmj {
    public static final LinkedHashMap A0C = C18N.A10();
    public int A00;
    public final Handler A01;
    public final InterfaceC55628Rlq A02;
    public final QYK A03;
    public final InterfaceC56158Rwx A04;
    public final QX0 A05;
    public final InterfaceC55984Rtl A06;
    public final C54137Qq0 A07;
    public final C8F9 A08;
    public volatile InterfaceC55857RrA A09;
    public volatile InterfaceC55994Rtv A0A;
    public volatile CountDownLatch A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C51665OxI(InterfaceC56103Rvt interfaceC56103Rvt) {
        boolean z;
        Handler handlerAqv;
        super(interfaceC56103Rvt);
        boolean z2 = true;
        this.A08 = AbstractC50863Ofy.A0U();
        Q6E q6e = InterfaceC56158Rwx.A00;
        InterfaceC56103Rvt interfaceC56103Rvt2 = super.A00;
        this.A04 = interfaceC56103Rvt2.BVy(q6e) ? InterfaceC56103Rvt.A02(interfaceC56103Rvt2, q6e) : null;
        this.A02 = (InterfaceC55628Rlq) interfaceC56103Rvt2.Afr(InterfaceC56062RvB.A0G);
        QSt qSt = InterfaceC56062RvB.A0A;
        Boolean boolA0g = C18N.A0g();
        boolean zA09 = R5S.A09(this, qSt, boolA0g);
        HashMap mapA0w = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapA0w.put(QH2.A02, A0A(InterfaceC56062RvB.A02, QX0.A05));
        mapA0w.put(QH2.A09, A0A(InterfaceC56062RvB.A0H, AbstractC165607oQ.A11()));
        mapA0w.put(QH2.A01, A0A(InterfaceC56062RvB.A01, boolA0g));
        mapA0w.put(QH2.A06, A0A(InterfaceC56062RvB.A0D, boolA0g));
        mapA0w.put(QH2.A0D, interfaceC56103Rvt2.Afr(InterfaceC56062RvB.A03));
        boolean z3 = true;
        mapA0w.put(QH2.A07, true);
        mapA0w.put(QH2.A0B, A0A(InterfaceC56062RvB.A0I, true));
        mapA0w.put(QH2.A03, A0A(InterfaceC56062RvB.A04, boolA0g));
        mapA0w.put(QH2.A04, A0A(InterfaceC56062RvB.A07, boolA0g));
        mapA0w.put(QH2.A05, A0A(InterfaceC56062RvB.A08, boolA0g));
        Q67 q67 = QH2.A0F;
        if (!zA09 && !A02(101)) {
            z2 = false;
        }
        AbstractC93734aB.A1U(q67, mapA0w, z2);
        Q67 q672 = QH2.A0E;
        if (!zA09) {
            z = A02(102);
        }
        AbstractC93734aB.A1U(q672, mapA0w, z);
        Q67 q673 = QH2.A0G;
        if (!zA09 && !A02(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
            z3 = false;
        }
        AbstractC93734aB.A1U(q673, mapA0w, z3);
        AbstractC93734aB.A1U(QH2.A0A, mapA0w, A02(105));
        AbstractC93734aB.A1U(QH2.A08, mapA0w, A02(179));
        if (R5S.A09(this, InterfaceC56062RvB.A0C, boolA0g) || A02(100)) {
            Looper looper = ((InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00)).Aqv("Lite-GPU-Monitor-Thread").getLooper();
            C24750yX.A0C(looper);
            mapA0w.put(QH2.A0C, looper);
        }
        Context context = interfaceC56103Rvt2.getContext();
        QH2 qh2 = new QH2();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        qh2.A00 = mapA0w2;
        mapA0w2.putAll(mapA0w);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55681Rmi interfaceC55681Rmi = (InterfaceC55681Rmi) A0A(InterfaceC56062RvB.A0E, new R64());
        QEF qef = new QEF(this);
        QX0 qx0 = new QX0();
        qx0.A00 = context.getApplicationContext();
        qx0.A03 = qh2;
        qx0.A01 = qef;
        qx0.A04 = interfaceC55681Rmi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = qx0;
        QYK qyk = (QYK) A0A(InterfaceC56062RvB.A00, new QYK());
        this.A03 = qyk;
        this.A01 = AbstractC52943Pw5.A00(interfaceC56103Rvt);
        if (R5S.A09(this, InterfaceC56062RvB.A09, boolA0g)) {
            InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00);
            P35.A01().A00("GlCanvasFrameAvailableListenerThread", 0);
            handlerAqv = interfaceC56157Rww.Aqv("GlCanvasFrameAvailableListenerThread");
            C24750yX.A0C(handlerAqv);
        } else {
            handlerAqv = null;
        }
        QjH qjH = new QjH(qx0.A00, this.A01.getLooper(), handlerAqv != null ? handlerAqv.getLooper() : null, qx0.A01, QX0.A00(qx0), qx0.A03, qx0.A04);
        qjH.A09.A02 = new QEG(this);
        boolean zA092 = R5S.A09(this, InterfaceC56058Rv6.A00, boolA0g);
        InterfaceC55994Rtv c54452R6l = this.A0A;
        if (c54452R6l == null) {
            c54452R6l = new C54452R6l(this);
            this.A0A = c54452R6l;
        }
        C54137Qq0 c54137Qq0 = new C54137Qq0(qyk, qjH, c54452R6l, zA092);
        this.A07 = c54137Qq0;
        C54448R6h c54448R6h = new C54448R6h(this.A03, this.A04, c54137Qq0.A03);
        boolean zA093 = R5S.A09(this, InterfaceC56062RvB.A0B, boolA0g);
        C54450R6j c54450R6j = new C54450R6j();
        c54450R6j.A02 = c54137Qq0;
        c54450R6j.A01 = c54448R6h;
        c54450R6j.A00 = new Handler(c54448R6h.A03.A00.getLooper(), c54450R6j);
        c54450R6j.A03 = zA093;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c54450R6j;
        InterfaceC56156Rwv interfaceC56156Rwv = (InterfaceC56156Rwv) interfaceC56103Rvt2.Afr(InterfaceC56062RvB.A0F);
        if (interfaceC56156Rwv != null) {
            this.A07.A02(interfaceC56156Rwv);
        }
    }

    public static final void A00(C51665OxI c51665OxI) {
        C54137Qq0 c54137Qq0 = c51665OxI.A07;
        QjH qjH = c54137Qq0.A03;
        C54130Qpt c54130Qpt = qjH.A09;
        C24750yX.A0C(c54130Qpt);
        c54130Qpt.A05 = true;
        Handler handler = c54130Qpt.A00;
        if (handler != null) {
            handler.sendEmptyMessage(3);
        }
        if (c51665OxI.A05 != null) {
            if (!c54137Qq0.A05) {
                qjH.A02();
            } else if (qjH.A0D) {
                qjH.A0G = true;
            }
            c54137Qq0.A01.sendEmptyMessage(2);
        }
    }

    public static final void A01(C51665OxI c51665OxI, C51779P2k c51779P2k) {
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            Throwable cause = c51779P2k.getCause();
            interfaceC56158Rwx.Bg5(c51779P2k, "MediaGraphControllerImpl", ((cause instanceof Error) || (cause instanceof RuntimeException)) ? "high" : SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "MediaGraphControllerImpl", null, AbstractC165607oQ.A06(c51665OxI));
        }
    }

    private final boolean A02(int i) {
        Q6E q6e = InterfaceC22331Ajs.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = super.A00;
        if (interfaceC56103Rvt.BVy(q6e)) {
            return ((InterfaceC22331Ajs) interfaceC56103Rvt.AfK(q6e)).BXU(i);
        }
        return false;
    }

    @Override // p000X.InterfaceC56149Rwo
    public C54449R6i ALv(Handler handler, int i) {
        QX0 qx0 = this.A05;
        if (qx0 == null) {
            throw AnonymousClass001.A0P("Failed to create standalone renderer session");
        }
        C54449R6i c54449R6i = new C54449R6i();
        c54449R6i.A03 = AbstractC36435HSq.A1K(false);
        c54449R6i.A00 = new Handler(handler.getLooper(), c54449R6i);
        Looper looper = handler.getLooper();
        QH2 qh2 = qx0.A03;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(qh2.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Q67 q67 = QH2.A03;
        Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1P(i, 7));
        mapA0w.put(q67, boolValueOf);
        mapA0w.put(QH2.A04, boolValueOf);
        Context context = qx0.A00;
        QH2 qh22 = new QH2();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        qh22.A00 = mapA0w2;
        mapA0w2.putAll(mapA0w);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QjH qjH = new QjH(context, looper, null, qx0.A01, QX0.A00(qx0), qh22, qx0.A04);
        QYK qyk = QYK.A01;
        c54449R6i.A02 = new C54137Qq0(qyk, qjH, new C54451R6k(c54449R6i), false);
        c54449R6i.A01 = new C54448R6h(qyk, null, qjH);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54449R6i;
    }

    @Override // p000X.InterfaceC55682Rmj
    public String AlN() {
        return "MediaGraphControllerImpl";
    }

    @Override // p000X.InterfaceC56149Rwo
    public InterfaceC55993Rtu AyT() {
        InterfaceC55993Rtu interfaceC55993RtuAyT = this.A06.AyT();
        C24750yX.A0C(interfaceC55993RtuAyT);
        return interfaceC55993RtuAyT;
    }

    @Override // p000X.InterfaceC56149Rwo
    public void Cpx() {
        this.A06.Cpu(super.A00.getContext());
    }

    @Override // p000X.InterfaceC56149Rwo
    public void D1E(InterfaceC56156Rwv interfaceC56156Rwv) {
        Handler handler = this.A01;
        if (C24750yX.areEqual(handler.getLooper(), Looper.myLooper())) {
            this.A07.A02(interfaceC56156Rwv);
        } else {
            handler.post(new RQB(this, interfaceC56156Rwv));
        }
    }

    @Override // p000X.InterfaceC56149Rwo
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        InterfaceC55993Rtu interfaceC55993RtuAyT;
        QjH qjH;
        this.A06.DIl(i, i2, i3, i4, i5, z);
        List list = this.A08.A00;
        int iA0F = AbstractC50863Ofy.A0F(list);
        for (int i6 = 0; i6 < iA0F; i6++) {
            P2N p2n = (P2N) list.get(i6);
            InterfaceC55984Rtl interfaceC55984Rtl = p2n.A0C;
            if (interfaceC55984Rtl != null && (interfaceC55993RtuAyT = interfaceC55984Rtl.AyT()) != null && (qjH = ((C54448R6h) interfaceC55993RtuAyT).A03) != null) {
                qjH.A00.post(new RunnableC54980RVn(p2n, i2, i3, i4, i5, i, z));
            }
        }
    }
}
