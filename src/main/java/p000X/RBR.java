package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBR implements InterfaceC56029Rua, InterfaceC55822RqI {
    public static boolean A0f;
    public static final Object A0g = AnonymousClass001.A0S();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Context A06;
    public Handler A07;
    public Handler A08;
    public HandlerThread A09;
    public InterfaceC56149Rwo A0A;
    public InterfaceC55637Rm0 A0B;
    public InterfaceC55907Rs9 A0C;
    public QYK A0D;
    public InterfaceC55992Rtt A0E;
    public InterfaceC56077RvR A0F;
    public C53734QZx A0G;
    public InterfaceC55917RsL A0H;
    public QYP A0I;
    public C52399Pmf A0J;
    public QGL A0K;
    public QSX A0L;
    public Object A0M;
    public Object A0N;
    public Map A0O;
    public Map A0P;
    public Map A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public volatile C54044Qmv A0b;
    public volatile Exception A0c;
    public volatile boolean A0d;
    public volatile boolean A0e;

    private final void A00(long j, boolean z) {
        if (this.A0O != null && ((C51665OxI) this.A0A).A07.A03.A05.A01 < 3) {
            throw AnonymousClass001.A0T("enableAsyncRendering can be only enabled for devices supporting open gl es 3");
        }
        InterfaceC56149Rwo interfaceC56149Rwo = this.A0A;
        C51665OxI c51665OxI = (C51665OxI) interfaceC56149Rwo;
        c51665OxI.A06.Cpv(((R5S) c51665OxI).A00.getContext(), Long.valueOf(j), z);
    }

    public static final void A01(RBR rbr) {
        Object obj = rbr.A0N;
        synchronized (obj) {
            rbr.A0W = true;
            rbr.A01--;
            obj.notifyAll();
        }
    }

    public static final void A02(String str, HashMap map) {
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(str, map);
        if (abstractMapA10 != null) {
            Iterator itA10 = AnonymousClass001.A10(abstractMapA10);
            while (itA10.hasNext() && !(((C53906QiN) C18P.A0g(itA10)).A01 instanceof P6W)) {
            }
        }
    }

    public static final boolean A03(RBR rbr) {
        C52872Pus c52872Pus;
        C53734QZx c53734QZx = rbr.A0G;
        if (c53734QZx.A09 == 7 || ((c52872Pus = c53734QZx.A0G) != null && c52872Pus.A04)) {
            return rbr.A0L.A1l();
        }
        return false;
    }

    public final void A04() {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A0A).A07.A00;
        if (interfaceC56156Rwv instanceof InterfaceC56155Rwu) {
            InterfaceC56155Rwu interfaceC56155Rwu = (InterfaceC56155Rwu) interfaceC56156Rwv;
            interfaceC56155Rwu.D20(new QGF(this));
            interfaceC56155Rwu.D27(new QGG(this));
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void A5l(MediaEffect mediaEffect, String str, String str2, int i) {
        this.A07.post(new RVP(mediaEffect, this, str2, str, i));
    }

    @Override // p000X.InterfaceC56029Rua
    public void AOV(String str) {
        this.A0b.A05(PfR.A05, str);
        this.A07.post(new RunnableC54897RRw(this, str));
    }

    @Override // p000X.InterfaceC56029Rua
    public void AP4(long j) {
        if (this.A0U || this.A0S) {
            return;
        }
        AbstractC53794QbQ.A02("ArFrameLiteRenderer.displayFrame() ts: ", AbstractC93734aB.A07(j));
        try {
            try {
                synchronized (this.A0N) {
                    CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
                    this.A07.post(new RU3(this, countDownLatchA17, j));
                    countDownLatchA17.await(this.A04, TimeUnit.MILLISECONDS);
                }
            } catch (InterruptedException e) {
                if (this.A0L.A0a()) {
                    AnonymousClass001.A16();
                    throw AnonymousClass001.A0U(e);
                }
            }
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public synchronized void APg(long j) throws Exception {
        IllegalStateException illegalStateExceptionA0O;
        R6I r6i;
        try {
            long jA07 = AbstractC93734aB.A07(j);
            AbstractC53794QbQ.A02("ArFrameLiteRenderer.drawFrame() ts: ", jA07);
            AnonymousClass066.A07(!this.A0Q.isEmpty(), "init() hasn't been called yet!");
            InterfaceC55637Rm0 interfaceC55637Rm0 = this.A0B;
            if (interfaceC55637Rm0 instanceof R36) {
                R36 r36 = (R36) interfaceC55637Rm0;
                synchronized (r36) {
                    try {
                        r36.A00 = j;
                    } finally {
                    }
                }
            }
            if (this.A0O != null) {
                AbstractC53794QbQ.A02("ArFrameLiteRenderer.renderAsync() ts: ", jA07);
                Map map = this.A0O;
                if (map == null) {
                    throw AnonymousClass001.A0O();
                }
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    int iA0G = AbstractC50864Ofz.A0G(entryA13);
                    C54445R6d c54445R6d = (C54445R6d) entryA13.getValue();
                    Object objA0h = AbstractC93744aC.A0h(this.A0Q, iA0G);
                    if (objA0h != null && (objA0h instanceof R6D)) {
                        R6D r6d = (R6D) objA0h;
                        if (!this.A0R) {
                            InterfaceC55992Rtt interfaceC55992Rtt = this.A0E;
                            if (interfaceC55992Rtt == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C52770Pt6 c52770Pt6 = c54445R6d.A03;
                            synchronized (c52770Pt6) {
                                try {
                                    c52770Pt6.A02 = interfaceC55992Rtt;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            c54445R6d.A07.AAP(interfaceC55992Rtt);
                        }
                        InterfaceC55992Rtt interfaceC55992Rtt2 = this.A0E;
                        InterfaceC55999Ru2 interfaceC55999Ru2A00 = r6d.A00();
                        C24750yX.A0C(interfaceC55999Ru2A00);
                        try {
                            Object obj = c54445R6d.A08;
                            synchronized (obj) {
                                while (true) {
                                    int i = c54445R6d.A01;
                                    if (i >= c54445R6d.A00) {
                                        obj.wait(c54445R6d.A02);
                                        if (c54445R6d.A01 >= c54445R6d.A00) {
                                            th = AnonymousClass001.A0T("media pipeline rendering took too long :(");
                                            break;
                                        }
                                    } else {
                                        c54445R6d.A01 = i + 1;
                                        C52770Pt6 c52770Pt62 = c54445R6d.A03;
                                        synchronized (c52770Pt62) {
                                            try {
                                                if (c52770Pt62.A02 != null) {
                                                    LinkedList linkedList = c52770Pt62.A03;
                                                    if (linkedList.isEmpty()) {
                                                        C51793P2y c51793P2y = new C51793P2y();
                                                        ((AbstractC54072Qnj) c51793P2y).A00 = "glBufferedInputInput";
                                                        C51789P2u c51789P2u = new C51789P2u();
                                                        ((AbstractC54072Qnj) c51789P2u).A00 = "glBufferedInputOutput";
                                                        r6i = new R6I(c52770Pt62.A01, c51793P2y, c51789P2u);
                                                        if (interfaceC55999Ru2A00.BOC() != null) {
                                                            C53554QNu c53554QNuBOC = interfaceC55999Ru2A00.BOC();
                                                            C24750yX.A0F(c53554QNuBOC);
                                                            int i2 = c53554QNuBOC.A01;
                                                            C53554QNu c53554QNuBOC2 = interfaceC55999Ru2A00.BOC();
                                                            C24750yX.A0F(c53554QNuBOC2);
                                                            r6i.A02(i2, c53554QNuBOC2.A00, interfaceC55999Ru2A00.Ajq());
                                                            InterfaceC55992Rtt interfaceC55992Rtt3 = c52770Pt62.A02;
                                                            C24750yX.A0F(interfaceC55992Rtt3);
                                                            r6i.AAP(interfaceC55992Rtt3);
                                                            c52770Pt62.A00++;
                                                            long timestamp = interfaceC55999Ru2A00.getTimestamp();
                                                            Boolean boolBaT = interfaceC55999Ru2A00.BaT();
                                                            EnumC52162Pdq enumC52162PdqBJs = interfaceC55999Ru2A00.BJs();
                                                            C54443R6b c54443R6b = r6i.A0A;
                                                            c54443R6b.A03 = timestamp;
                                                            c54443R6b.A09 = boolBaT;
                                                            c54443R6b.A08 = enumC52162PdqBJs;
                                                        } else {
                                                            illegalStateExceptionA0O = AnonymousClass001.A0O();
                                                        }
                                                    } else {
                                                        r6i = (R6I) linkedList.remove(0);
                                                        if (r6i == null) {
                                                            illegalStateExceptionA0O = AnonymousClass001.A0O();
                                                        }
                                                        long timestamp2 = interfaceC55999Ru2A00.getTimestamp();
                                                        Boolean boolBaT2 = interfaceC55999Ru2A00.BaT();
                                                        EnumC52162Pdq enumC52162PdqBJs2 = interfaceC55999Ru2A00.BJs();
                                                        C54443R6b c54443R6b2 = r6i.A0A;
                                                        c54443R6b2.A03 = timestamp2;
                                                        c54443R6b2.A09 = boolBaT2;
                                                        c54443R6b2.A08 = enumC52162PdqBJs2;
                                                    }
                                                }
                                                illegalStateExceptionA0O = AnonymousClass001.A0O();
                                                throw illegalStateExceptionA0O;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                        c54445R6d.A07.A00(interfaceC55992Rtt2, interfaceC55999Ru2A00, r6i);
                                        QEE qee = c54445R6d.A04;
                                        qee.A00 = GLES30.glFenceSync(37143, 0);
                                        AbstractC50863Ofy.A1Q("after gl fence");
                                        if (qee.A00 != 0) {
                                            GLES20.glFlush();
                                            c54445R6d.A09.add(r6i);
                                            obj.notifyAll();
                                        } else {
                                            th = AnonymousClass001.A0T("gl fence creation failed");
                                        }
                                    }
                                }
                                throw th;
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                    throw AnonymousClass001.A0O();
                }
                synchronized (this.A0N) {
                    try {
                        this.A01++;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                A00(j, false);
                AbstractC53794QbQ.A00();
            } else {
                try {
                    AbstractC53794QbQ.A02("ArFrameLiteRenderer.renderSync() ts: ", jA07);
                    Object obj2 = this.A0N;
                    synchronized (obj2) {
                        do {
                            if (!this.A0W) {
                                A00(j, this.A0Y);
                                try {
                                    if (this.A0L.A0S()) {
                                        long j2 = 0;
                                        do {
                                            long j3 = this.A04;
                                            obj2.wait(j3);
                                            j2 += j3;
                                            if (this.A0W || this.A0d) {
                                                break;
                                            }
                                        } while (j2 < 10000);
                                    } else {
                                        obj2.wait(this.A04);
                                    }
                                } catch (InterruptedException e) {
                                    if (this.A0L.A0a()) {
                                        AnonymousClass001.A16();
                                        throw AnonymousClass001.A0U(e);
                                    }
                                }
                            }
                            this.A0W = false;
                        } while (this.A0W);
                        Exception exc = this.A0c;
                        this.A0c = null;
                        if (exc == null) {
                            throw new C55166Rbf("ARFrameLiteRenderer render failed with timeout");
                        }
                        if (exc instanceof RuntimeException) {
                            throw exc;
                        }
                        throw C18N.A0r(AbstractC10760Rg.A1C("ARFrameLiteRenderer render failed with exception: ", exc), exc);
                    }
                } catch (IllegalStateException unused2) {
                }
                AbstractC53794QbQ.A00();
            }
            this.A0R = true;
        } catch (Throwable th4) {
            throw th4;
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void AQh(String str) {
        this.A07.post(new RU4(this, str, this.A0b.A05(PfR.A05, str)));
    }

    @Override // p000X.InterfaceC56029Rua
    public SurfaceTexture AtK(int i, boolean z) throws InterruptedException {
        SurfaceTexture surfaceTexture;
        Map map = this.A0Q;
        Integer numValueOf = Integer.valueOf(i);
        AnonymousClass066.A07(map.containsKey(numValueOf), "init() hasn't been called yet!");
        try {
            Object obj = map.get(numValueOf);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!(obj instanceof R6D)) {
                obj = null;
            }
            R6D r6d = (R6D) obj;
            if (r6d == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            R3B r3b = (R3B) r6d.A07;
            if (!r3b.A0F) {
                throw AnonymousClass001.A0P("VideoInput hasn't set to use internal SurfaceTexture!");
            }
            if (r3b.A0E) {
                return null;
            }
            if (r3b.A0C) {
                r3b.A0B = z;
                if (r3b.A00 == null || z) {
                    synchronized (r3b.A08) {
                        r3b.A0J = false;
                        QPw qPw = r3b.A06;
                        surfaceTexture = new SurfaceTexture(qPw != null ? qPw.A00 : 0);
                        QKB qkb = r3b.A02;
                        surfaceTexture.setDefaultBufferSize(qkb.A02, qkb.A01);
                        r3b.A00 = surfaceTexture;
                    }
                    return surfaceTexture;
                }
            } else {
                r3b.A0A.await(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            }
            return r3b.A00;
        } catch (InterruptedException e) {
            if (!this.A0L.A0a()) {
                return null;
            }
            AnonymousClass001.A16();
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void C9a(SurfaceTexture surfaceTexture, int i) {
        R3B r3b;
        Object objA0h = AbstractC93744aC.A0h(this.A0Q, i);
        if (objA0h == null) {
            throw AnonymousClass001.A0O();
        }
        if (!(objA0h instanceof R6D)) {
            objA0h = null;
        }
        R6D r6d = (R6D) objA0h;
        if (r6d == null || (r3b = (R3B) r6d.A07) == null) {
            return;
        }
        synchronized (r3b.A08) {
            if (C24750yX.areEqual(r3b.A00, surfaceTexture)) {
                r3b.A0J = true;
                r3b.A00 = null;
            }
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void CIv() {
        if (this.A0a) {
            Iterator itA12 = AnonymousClass001.A12(this.A0P);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                this.A0A.AyT().A65((InterfaceC56016RuM) entryA13.getValue(), AbstractC50864Ofz.A0G(entryA13));
                this.A0a = false;
            }
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void CIw() {
        Iterator itA12 = AnonymousClass001.A12(this.A0P);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            this.A0A.AyT().Com(AbstractC50864Ofz.A0G(entryA13), entryA13.getValue());
            this.A0a = true;
        }
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        InterfaceC55822RqI interfaceC55822RqIB9l = this.A0H.B9l();
        if (interfaceC55822RqIB9l != null) {
            interfaceC55822RqIB9l.CjM(interfaceC55820RqG);
        }
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        InterfaceC55822RqI interfaceC55822RqIB9l = this.A0H.B9l();
        if (interfaceC55822RqIB9l != null) {
            interfaceC55822RqIB9l.CjN(interfaceC55820RqG, interfaceC55821RqH);
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void CoZ(MediaEffect mediaEffect, String str, String str2) {
        this.A07.post(new RV2(mediaEffect, this, str2, str));
    }

    @Override // p000X.InterfaceC56029Rua
    public Bitmap Ctg() throws Throwable {
        ArrayList arrayListA0t;
        int i;
        if (this.A0L.A1v()) {
            Handler handler = this.A07;
            if (C24750yX.areEqual(handler.getLooper(), Looper.myLooper())) {
                int i2 = this.A05;
                if (i2 <= 0) {
                    i2 = this.A0G.A0C;
                }
                int i3 = this.A03;
                if (i3 <= 0) {
                    i3 = this.A0G.A0A;
                }
                return Q8T.A00(i2, i3);
            }
            Bitmap[] bitmapArr = new Bitmap[1];
            arrayListA0t = AnonymousClass001.A0t();
            synchronized (this.A0N) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                handler.post(new RV4(this, arrayListA0t, countDownLatch, bitmapArr));
                countDownLatch.await(this.A04, TimeUnit.MILLISECONDS);
            }
            i = 0;
            if (arrayListA0t.isEmpty()) {
                Bitmap bitmap = bitmapArr[0];
                if (bitmap == null) {
                    throw AnonymousClass001.A0R("Bitmap is null");
                }
                return bitmap;
            }
        } else {
            Bitmap[] bitmapArr2 = new Bitmap[1];
            arrayListA0t = AnonymousClass001.A0t();
            synchronized (this.A0N) {
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                this.A07.post(new RV3(this, arrayListA0t, countDownLatch2, bitmapArr2));
                countDownLatch2.await(this.A04, TimeUnit.MILLISECONDS);
            }
            i = 0;
            if (arrayListA0t.isEmpty()) {
                Bitmap bitmap2 = bitmapArr2[0];
                if (bitmap2 == null) {
                    throw AnonymousClass001.A0R("Bitmap is null");
                }
                return bitmap2;
            }
        }
        throw ((Throwable) arrayListA0t.get(i));
    }

    @Override // p000X.InterfaceC56029Rua
    public void Cya(int i) {
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) this.A0A).A07.A00;
        if (interfaceC56156Rwv instanceof InterfaceC56155Rwu) {
            ((InterfaceC56155Rwu) interfaceC56156Rwv).Cya(i);
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void D1z(QGL qgl) {
        this.A0K = qgl;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    @Override // p000X.InterfaceC56029Rua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D2Q(Surface surface) {
        boolean z;
        C53777Qau c53777Qau = new C53777Qau(surface, false);
        c53777Qau.A0A = 0;
        C53734QZx c53734QZx = this.A0G;
        c53777Qau.A07 = (c53734QZx.A0B + c53734QZx.A05) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        R6H r6h = new R6H(this.A0D, c53777Qau);
        if (A03(this)) {
            r6h.A00 = 7;
            r6h.A01 = 7;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        r6h.A04 = -1L;
        r6h.A03 = -1L;
        r6h.A07 = timeUnit;
        if (!this.A0U) {
            z = this.A0S;
        }
        r6h.A0A = z;
        r6h.A02 = this.A0X ? 2 : 1;
        this.A0P.put(0, r6h);
        this.A0A.AyT().A65(r6h, 0);
    }

    @Override // p000X.InterfaceC56029Rua
    public void DHe(int i, Bitmap bitmap) throws InterruptedException {
        Map map = this.A0Q;
        Integer numValueOf = Integer.valueOf(i);
        Object obj = map.get(numValueOf);
        if (obj == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55911RsD interfaceC55911RsD = (InterfaceC55911RsD) obj;
        R6D r6d = (R6D) (interfaceC55911RsD instanceof R6D ? interfaceC55911RsD : null);
        if (r6d == null || r6d.A07 == null) {
            return;
        }
        QSX qsx = this.A0L;
        boolean zA0R = qsx.A0R();
        if (!zA0R) {
            AtK(i, false);
        }
        Object obj2 = map.get(numValueOf);
        if (obj2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (!(obj2 instanceof R6D)) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC22256Aic interfaceC22256Aic = ((R6D) obj2).A07;
        C24750yX.A0C(interfaceC22256Aic);
        R3B r3b = (R3B) interfaceC22256Aic;
        if (zA0R) {
            try {
                r3b.A0A.await(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
        }
        if (!qsx.A1v()) {
            QPw qPw = r3b.A06;
            if (qPw != null) {
                GLES20.glBindTexture(3553, qPw.A00);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                GLES20.glFlush();
                return;
            }
            return;
        }
        RunnableC54899RRy runnableC54899RRy = new RunnableC54899RRy(bitmap, r3b);
        CountDownLatch countDownLatchA17 = AbstractC50863Ofy.A17();
        try {
            this.A07.post(new RunnableC54898RRx(runnableC54899RRy, countDownLatchA17));
            if (!this.A0L.A0S()) {
                countDownLatchA17.await(this.A04, TimeUnit.MILLISECONDS);
                return;
            }
            long j = 0;
            do {
                long j2 = this.A04;
                countDownLatchA17.await(j2, TimeUnit.MILLISECONDS);
                j += j2;
                if (countDownLatchA17.getCount() <= 0 || this.A0d) {
                    return;
                }
            } while (j < 10000);
        } catch (InterruptedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void DI8(C52376PmE c52376PmE, int i) {
        Object objA0h = AbstractC93744aC.A0h(this.A0Q, i);
        if (objA0h == null) {
            throw AnonymousClass001.A0O();
        }
        ((InterfaceC55911RsD) objA0h).Czg(c52376PmE);
    }

    @Override // p000X.InterfaceC56029Rua
    public void DIS(C54044Qmv c54044Qmv) {
        this.A0b = c54044Qmv;
        this.A0Q.clear();
        Map map = this.A0O;
        if (map != null) {
            map.clear();
        }
        init();
    }

    @Override // p000X.InterfaceC56029Rua
    public void DIh(int i) {
        if (i != 7 || (A03(this) && this.A0L.A0c())) {
            InterfaceC56149Rwo interfaceC56149Rwo = this.A0A;
            for (InterfaceC56016RuM interfaceC56016RuM : interfaceC56149Rwo.AyT().AqH()) {
                if (interfaceC56016RuM.Af8() != i) {
                    interfaceC56149Rwo.AyT().Com(0, interfaceC56016RuM);
                    interfaceC56016RuM.CxS(i);
                    interfaceC56016RuM.D5D(i);
                    interfaceC56149Rwo.AyT().A65(interfaceC56016RuM, 0);
                }
            }
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public void cancel() {
        this.A0d = true;
    }

    @Override // p000X.InterfaceC56029Rua
    public void flush() {
        if (this.A0O != null) {
            try {
                Object obj = this.A0N;
                synchronized (obj) {
                    int i = this.A01;
                    while (i > 0) {
                        obj.wait(this.A04);
                        int i2 = this.A01;
                        if (i2 >= i) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("waiting for finishing render queue took too long :( ");
                            sbA0k.append(i);
                            sbA0k.append(' ');
                            throw AnonymousClass001.A0T(AbstractC93734aB.A1A(sbA0k, i2));
                        }
                        i = i2;
                    }
                }
            } catch (InterruptedException e) {
                if (this.A0L.A0a()) {
                    AnonymousClass001.A16();
                    throw AnonymousClass001.A0U(e);
                }
            }
        }
    }

    @Override // p000X.InterfaceC56029Rua
    public synchronized void init() {
        C53733QZw c53733QZwA04;
        this.A0d = false;
        this.A0e = false;
        HashMap mapA0E = this.A0b.A0E(PfR.A05);
        if (mapA0E == null) {
            throw AnonymousClass001.A0O();
        }
        Iterator itA10 = AnonymousClass001.A10(mapA0E);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            int iA0G = AbstractC50864Ofz.A0G(entryA13);
            boolean z = false;
            C52891PvD c52891PvD = (C52891PvD) AnonymousClass001.A0v(((C53778Qax) entryA13.getValue()).A04).get(0);
            C52857Pud c52857Pud = c52891PvD.A04;
            File file = c52857Pud.A01;
            URL url = c52857Pud.A02;
            try {
                if (c52891PvD.A02()) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (!c52891PvD.A04(A0f)) {
                    PeT peT = c52891PvD.A04.A00;
                    if (peT == PeT.A02 || peT == PeT.A04) {
                        c53733QZwA04 = null;
                    } else if (url != null) {
                        InterfaceC56077RvR interfaceC56077RvR = this.A0F;
                        if (interfaceC56077RvR != null) {
                            c53733QZwA04 = interfaceC56077RvR.AT3(url);
                        } else {
                            c53733QZwA04 = AbstractC54083QoE.A03(this.A06, AbstractC93734aB.A0F(url.toString()), false);
                            if (c53733QZwA04 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        }
                    } else {
                        if (file == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        InterfaceC56077RvR interfaceC56077RvR2 = this.A0F;
                        if (interfaceC56077RvR2 == null || (c53733QZwA04 = InterfaceC56077RvR.A00(interfaceC56077RvR2, file)) == null) {
                            c53733QZwA04 = AbstractC54083QoE.A04(this.A06, Uri.fromFile(file).toString(), false);
                            if (c53733QZwA04 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        }
                    }
                } else {
                    if (file == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C54549RAk c54549RAk = new C54549RAk();
                    Uri uriFromFile = Uri.fromFile(file);
                    C24750yX.A0C(uriFromFile);
                    c53733QZwA04 = c54549RAk.AT2(uriFromFile);
                    z = true;
                }
                PeT peT2 = c52891PvD.A04.A00;
                if (peT2 == PeT.A04) {
                    this.A0Q.put(Integer.valueOf(iA0G), new C54446R6e());
                } else {
                    QSX qsx = this.A0L;
                    if (peT2 == PeT.A02) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c53733QZwA04 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int i = c53733QZwA04.A05;
                    int i2 = i;
                    boolean z2 = this.A0T;
                    if (z2 && i % 16 != 0) {
                        i2 = ((i / 16) * 16) + 16;
                    }
                    int i3 = c53733QZwA04.A03;
                    int i4 = i3;
                    if (z2 && i3 % 16 != 0) {
                        i4 = ((i3 / 16) * 16) + 16;
                    }
                    int i5 = c53733QZwA04.A04;
                    int i6 = c53733QZwA04.A02;
                    QKB qkb = new QKB();
                    qkb.A02 = i2;
                    qkb.A01 = i4;
                    qkb.A04 = i2;
                    qkb.A03 = i4;
                    qkb.A05 = i5;
                    qkb.A00 = i6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C9Y1 c9y1 = C9Y1.ENABLE;
                    EnumC52169Pdz enumC52169Pdz = EnumC52169Pdz.A04;
                    InterfaceC55637Rm0 interfaceC55637Rm0 = this.A0B;
                    boolean zA1v = qsx.A1v();
                    boolean zA13 = qsx.A13();
                    Object obj = this.A0M;
                    C24750yX.A0G(interfaceC55637Rm0, 7);
                    R3B r3b = new R3B();
                    r3b.A0F = true;
                    r3b.A02 = qkb;
                    r3b.A01 = c9y1;
                    r3b.A05 = enumC52169Pdz;
                    r3b.A0G = true;
                    r3b.A09 = "ARFrameLiteRenderer";
                    r3b.A03 = interfaceC55637Rm0;
                    r3b.A0D = zA1v;
                    r3b.A0E = z;
                    r3b.A0C = zA13;
                    r3b.A07 = obj;
                    float[] fArrA1Y = AbstractC50863Ofy.A1Y();
                    r3b.A0H = fArrA1Y;
                    r3b.A04 = new C190648yL();
                    r3b.A0A = new CountDownLatch(1);
                    r3b.A08 = AnonymousClass001.A0S();
                    Matrix.setIdentityM(fArrA1Y, 0);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    R6D r6d = new R6D(r3b, !z, false);
                    r6d.A08.A00 = "transcoderVideoInput";
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(i);
                    sbA0k.append("x");
                    sbA0k.append(i3);
                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0k.append("rotation:");
                    sbA0k.append(i5);
                    if (this.A0T && (i % 16 != 0 || i3 % 16 != 0)) {
                        sbA0k.append(",multipleOf16FixEnabled:true");
                        r6d.A02 = new RectF(0.0f, 0.0f, i / i2, i3 / i4);
                    }
                    Integer numValueOf = Integer.valueOf(iA0G);
                    this.A0Q.put(numValueOf, r6d);
                    Map map = this.A0O;
                    if (map != null) {
                        QYK qyk = this.A0D;
                        int i7 = this.A00;
                        C24750yX.A0G(qyk, 1);
                        C54445R6d c54445R6d = new C54445R6d();
                        c54445R6d.A05 = qyk;
                        c54445R6d.A00 = 1;
                        c54445R6d.A02 = i7;
                        c54445R6d.A09 = AnonymousClass001.A0t();
                        C52770Pt6 c52770Pt6 = new C52770Pt6();
                        c52770Pt6.A01 = qyk;
                        c52770Pt6.A03 = C18N.A11();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c54445R6d.A03 = c52770Pt6;
                        c54445R6d.A07 = new R69(qyk);
                        c54445R6d.A08 = AnonymousClass001.A0S();
                        c54445R6d.A04 = new QEE();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(numValueOf, c54445R6d);
                    }
                    QMW qmw = this.A0D.A00;
                    String string = sbA0k.toString();
                    synchronized (qmw) {
                        try {
                            qmw.A00.put("ARFrameLiteRenderer.inputMetadata", string);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (IOException e) {
                throw AnonymousClass001.A0U(e);
            }
        }
        this.A07.post(new RU5(this, mapA0E, this.A0Q));
    }

    @Override // p000X.InterfaceC56029Rua
    public void release() throws InterruptedException {
        this.A07.post(new ROH(this));
        Map map = this.A0O;
        if (map != null) {
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                C54445R6d c54445R6d = (C54445R6d) itA0u.next();
                synchronized (c54445R6d.A08) {
                    R6I r6i = c54445R6d.A06;
                    if (r6i != null) {
                        c54445R6d.A03.A00(r6i);
                        c54445R6d.A06 = null;
                    }
                    Iterator it = c54445R6d.A09.iterator();
                    while (it.hasNext()) {
                        c54445R6d.A03.A00((R6I) it.next());
                    }
                    C52770Pt6 c52770Pt6 = c54445R6d.A03;
                    synchronized (c52770Pt6) {
                        try {
                            int i = c52770Pt6.A00;
                            LinkedList linkedList = c52770Pt6.A03;
                            if (i != linkedList.size()) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("not all buffers were returned, we have a memory leak :(");
                                sbA0k.append(i);
                                sbA0k.append(' ');
                                sbA0k.append(linkedList.size());
                                throw AbstractC50864Ofz.A0q(sbA0k);
                            }
                            Iterator itA0z = C18N.A0z(linkedList);
                            while (itA0z.hasNext()) {
                                itA0z.next();
                            }
                        } catch (Exception e) {
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                    c54445R6d.A07.AO1();
                }
            }
        }
        QSX qsx = this.A0L;
        if (qsx.A0m()) {
            Iterator itA12 = AnonymousClass001.A12(this.A0P);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                this.A0A.AyT().Com(AbstractC50864Ofz.A0G(entryA13), entryA13.getValue());
                this.A0a = true;
            }
        }
        this.A0J.A00.destroy();
        if (qsx.A0Y()) {
            InterfaceC56149Rwo interfaceC56149Rwo = this.A0A;
            int i2 = this.A02;
            CountDownLatch countDownLatch = ((C51665OxI) interfaceC56149Rwo).A0B;
            if (countDownLatch != null) {
                try {
                    countDownLatch.await(i2, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                }
            }
        }
        P6W p6w = P6W.A00;
        HandlerThread handlerThread = this.A09;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                handlerThread.join(1000L);
            } catch (InterruptedException e2) {
                AnonymousClass001.A16();
                if (this.A0L.A0a()) {
                    throw AnonymousClass001.A0U(e2);
                }
            }
        }
        this.A0e = true;
    }
}
