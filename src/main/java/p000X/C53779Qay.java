package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qay */
/* loaded from: classes10.dex */
public final class C53779Qay {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C53382QEt A06;
    public C40655JMx A07;
    public C41694Jlv A08;
    public C52829Pu8 A09;
    public CanvasEditorView A0A;
    public EffectItem A0B;
    public EffectItem A0C;
    public C209529xi A0D;
    public C209529xi A0E;
    public C43961wV A0F;
    public ImmutableMap A0G;

    public static final void A00(FbUserSession fbUserSession, C53779Qay c53779Qay) {
        TextureView textureView;
        C43961wV c43961wV = c53779Qay.A0F;
        if (c43961wV != null) {
            C52829Pu8 c52829Pu8 = c53779Qay.A09;
            if (c52829Pu8 != null) {
                View viewA01 = c43961wV.A01();
                C24750yX.A0C(viewA01);
                TextureView textureView2 = (TextureView) viewA01;
                C24750yX.A0I(fbUserSession, textureView2);
                C53916QiY c53916QiY = c52829Pu8.A03;
                if (textureView2 != c53916QiY.A01) {
                    C53916QiY.A01(fbUserSession, c53916QiY);
                    c53916QiY.A03();
                    c53916QiY.A01 = textureView2;
                    R2F r2f = c53916QiY.A04;
                    if (r2f != null && (textureView = r2f.A01) != textureView2) {
                        SurfaceView surfaceView = r2f.A00;
                        if (surfaceView != null) {
                            r2f.A02.A0K(surfaceView);
                            textureView = null;
                            r2f.A01 = null;
                            r2f.A00 = null;
                            r2f.A04 = null;
                            r2f.A03 = null;
                        }
                        r2f.A01(textureView);
                        C8D2.A02(textureView2, r2f.A02, null, null, null);
                        r2f.A01 = textureView2;
                        R2F.A00(textureView2, r2f);
                    }
                    TextureView textureView3 = c53916QiY.A01;
                    if (textureView3 != null) {
                        textureView3.setOnTouchListener(new ViewOnTouchListenerC54173Qxf(c53916QiY, 2));
                    }
                }
            }
            c43961wV.A03 = new KHY(c53779Qay);
            c43961wV.A04();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x01d5 A[Catch: all -> 0x01ea, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:255:0x0182, B:259:0x01d5), top: B:274:0x0182 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC56122RwN interfaceC56122RwN, C53779Qay c53779Qay) {
        Throwable th;
        InterfaceC56122RwN interfaceC56122RwN2;
        EffectItem effectItem;
        C52829Pu8 c52829Pu8;
        C2D2 c2d2;
        Bitmap bitmapA0D;
        C174378Ce c174378Ce;
        List list;
        Integer num;
        C42349K4c c42349K4c = c53779Qay.A06.A00;
        CallerContext callerContext = C42349K4c.A1j;
        if (!c42349K4c.A1L.A0T.A01 || (effectItem = c53779Qay.A0B) == null) {
            C52829Pu8 c52829Pu82 = c53779Qay.A09;
            if (c52829Pu82 == null) {
                return;
            }
            FbUserSession fbUserSession = c53779Qay.A01;
            QNB qnb = new QNB(interfaceC56122RwN, c53779Qay);
            C24750yX.A0G(fbUserSession, 0);
            C53916QiY c53916QiY = c52829Pu82.A03;
            if (c53916QiY.A0R) {
                R2F r2f = c53916QiY.A04;
                if (r2f == null) {
                    throw AnonymousClass001.A0O();
                }
                r2f.DEj(null, new C54347R1u(qnb, 0), c53916QiY.A03, null);
                return;
            }
            th = new Throwable("PostCapturePhotoController is paused!");
            interfaceC56122RwN2 = qnb.A00;
        } else {
            if (!effectItem.A0m) {
                return;
            }
            double d = effectItem.A01;
            if (Double.valueOf(d) == null || d <= 0.0d || (c52829Pu8 = c53779Qay.A09) == null) {
                return;
            }
            FbUserSession fbUserSession2 = c53779Qay.A01;
            QNB qnb2 = new QNB(interfaceC56122RwN, c53779Qay);
            C24750yX.A0G(fbUserSession2, 0);
            C53916QiY c53916QiY2 = c52829Pu8.A03;
            if (c53916QiY2.A0R && (c2d2 = c53916QiY2.A07) != null && c2d2.A0A()) {
                if (c53916QiY2.A04 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                File fileA01 = ((N22) AbstractC29061Hl.A04(c53916QiY2.A00, fbUserSession2, 114893)).A01("MSGR_ANIAMTED_PHOTO_", ".mp4");
                C2D2 c2d22 = c53916QiY2.A07;
                if (c2d22 == null || (bitmapA0D = AbstractC22353AkE.A0D(c2d22)) == null) {
                    return;
                }
                int width = bitmapA0D.getWidth();
                int height = bitmapA0D.getHeight();
                if (width < height) {
                    int i = (width * 720) / height;
                    if (i % 2 != 0) {
                        i++;
                    }
                    c174378Ce = new C174378Ce(i, 720);
                } else {
                    int i2 = (height * 720) / width;
                    if (i2 % 2 != 0) {
                        i2++;
                    }
                    c174378Ce = new C174378Ce(720, i2);
                }
                C2D2 c2d2A06 = BitmapUtil.A02((BitmapUtil) C273418w.A0D(c53916QiY2.A09)).A06(bitmapA0D, c174378Ce.A01, c174378Ce.A00, false);
                C53382QEt c53382QEt = qnb2.A01.A06;
                c53382QEt.A00.A1d.execute(new RunnableC54856RQh(c53382QEt, true));
                c53916QiY2.A0K = qnb2;
                C52528Pov c52528Pov = c53916QiY2.A05;
                if (c52528Pov != null) {
                    R3F r3f = new R3F(c53916QiY2);
                    QNZ qnz = new QNZ(c174378Ce, qnb2, c53916QiY2);
                    if (d >= 6.0d) {
                        d = 6.0d;
                    }
                    R3E r3e = new R3E();
                    r3e.A05 = new R3A(null, c2d2A06);
                    r3e.A07 = AnonymousClass001.A0t();
                    r3e.A06 = c2d2A06.A07();
                    r3e.A00 = (long) (AbstractC50864Ofz.A0K() * d);
                    r3e.A02 = new R37(r3e);
                    r3e.A03 = new R38();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C53455QIb c53455QIb = new C53455QIb();
                    c53455QIb.A01 = qnz;
                    c53455QIb.A00 = r3f;
                    c53455QIb.A02 = fileA01;
                    C52636Pqi c52636Pqi = c52528Pov.A01;
                    C8D2 c8d2 = c52528Pov.A00;
                    C1BC c1bc = c52528Pov.A02;
                    HandlerThread handlerThreadA01 = c1bc.A01("VideoEncoder");
                    HandlerThread handlerThreadA012 = c1bc.A01("AudioEncoder");
                    C53876Qhn c53876Qhn = c52636Pqi.A03;
                    if (c53876Qhn != null && ((num = c53876Qhn.A0G) == C0RG.A0Y || num == C0RG.A0N || num == C0RG.A0C)) {
                        IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Cannot process new video while previous one is still processing");
                        QNZ qnz2 = c53455QIb.A01;
                        if (qnz2 == null) {
                            throw illegalStateExceptionA0P;
                        }
                        qnz2.A00();
                        return;
                    }
                    AnonymousClass066.A01(c53455QIb.A02, "VideoProcessingConfig.getOutputFile is null!");
                    R3A r3a = r3e.A05;
                    C174378Ce c174378Ce2 = new C174378Ce(r3a.A06, r3a.A05);
                    InterfaceC55639Rm2 interfaceC55639Rm2 = c53455QIb.A00;
                    if (interfaceC55639Rm2 != null) {
                        List list2 = r3e.A07;
                        synchronized (list2) {
                            list2.add(interfaceC55639Rm2);
                        }
                        QHB qhb = new QHB(c8d2, c52636Pqi);
                        QNZ qnz3 = c53455QIb.A01;
                        Handler handler = c52636Pqi.A01;
                        C174348Cb c174348Cb = c52636Pqi.A02;
                        InterfaceC56158Rwx interfaceC56158Rwx = c52636Pqi.A04;
                        R74 r74 = new R74();
                        r74.A00 = interfaceC56158Rwx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C18O.A1M(handler, 2, handlerThreadA01);
                        C53876Qhn c53876Qhn2 = new C53876Qhn();
                        c53876Qhn2.A0G = C0RG.A0u;
                        c53876Qhn2.A0E = new R79(c53876Qhn2);
                        c53876Qhn2.A05 = new C54341R1o(c53876Qhn2);
                        c53876Qhn2.A0C = qnz3;
                        c53876Qhn2.A09 = qhb;
                        c53876Qhn2.A01 = handler;
                        c53876Qhn2.A0A = r3e;
                        c53876Qhn2.A04 = handlerThreadA01;
                        c53876Qhn2.A03 = handlerThreadA012;
                        c53876Qhn2.A08 = c174348Cb;
                        c53876Qhn2.A0D = r74;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c52636Pqi.A03 = c53876Qhn2;
                        R3G r3g = new R3G(c8d2, c53455QIb, c53876Qhn2, c52636Pqi);
                        list = r3e.A07;
                        synchronized (list) {
                            list.add(r3g);
                        }
                        C53876Qhn.A02(c53876Qhn2, new RT6(c174378Ce2, new R2E(c8d2, c53455QIb, c53876Qhn2, c52636Pqi, r3e), c53876Qhn2));
                        c8d2.A0E();
                        return;
                    }
                    QHB qhb2 = new QHB(c8d2, c52636Pqi);
                    QNZ qnz32 = c53455QIb.A01;
                    Handler handler2 = c52636Pqi.A01;
                    C174348Cb c174348Cb2 = c52636Pqi.A02;
                    InterfaceC56158Rwx interfaceC56158Rwx2 = c52636Pqi.A04;
                    R74 r742 = new R74();
                    r742.A00 = interfaceC56158Rwx2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C18O.A1M(handler2, 2, handlerThreadA01);
                    C53876Qhn c53876Qhn22 = new C53876Qhn();
                    c53876Qhn22.A0G = C0RG.A0u;
                    c53876Qhn22.A0E = new R79(c53876Qhn22);
                    c53876Qhn22.A05 = new C54341R1o(c53876Qhn22);
                    c53876Qhn22.A0C = qnz32;
                    c53876Qhn22.A09 = qhb2;
                    c53876Qhn22.A01 = handler2;
                    c53876Qhn22.A0A = r3e;
                    c53876Qhn22.A04 = handlerThreadA01;
                    c53876Qhn22.A03 = handlerThreadA012;
                    c53876Qhn22.A08 = c174348Cb2;
                    c53876Qhn22.A0D = r742;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c52636Pqi.A03 = c53876Qhn22;
                    R3G r3g2 = new R3G(c8d2, c53455QIb, c53876Qhn22, c52636Pqi);
                    list = r3e.A07;
                    synchronized (list) {
                    }
                }
                return;
            }
            th = new Throwable("PostCapturePhotoController is paused!");
            interfaceC56122RwN2 = qnb2.A00;
        }
        interfaceC56122RwN2.BtY(th);
    }

    public void A02() {
        C52829Pu8 c52829Pu8 = this.A09;
        if (c52829Pu8 != null) {
            C53916QiY c53916QiY = c52829Pu8.A03;
            if (c53916QiY.A04 != null) {
                c53916QiY.A0K = null;
                c53916QiY.A03 = null;
                C2D2.A04(c53916QiY.A07);
                R2F r2f = c53916QiY.A04;
                if (r2f != null) {
                    r2f.destroy();
                }
                c53916QiY.A04 = null;
            }
            QXU qxu = c53916QiY.A0M;
            if (qxu != null) {
                C52532Poz c52532Poz = qxu.A07;
                FbUserSession fbUserSession = qxu.A01;
                C24750yX.A0G(fbUserSession, 0);
                Context context = c52532Poz.A00;
                ((HTL) C273318u.A05(context, 502)).A0j(context, fbUserSession).AEA();
                qxu.A0C.A0N(qxu.A0A);
                c53916QiY.A0M = null;
            }
            if (c53916QiY.A05 != null) {
                c53916QiY.A05 = null;
            }
            c53916QiY.A0P = null;
            c52829Pu8.A02 = null;
            this.A09 = null;
        }
        ((C470925g) C273418w.A0D(this.A03)).A00();
        ((C470925g) C273418w.A0D(this.A03)).A00 = null;
    }

    public void A03() {
        C209529xi c209529xi = this.A0D;
        if (c209529xi != null) {
            A07(this.A0B, c209529xi);
        }
        C209529xi c209529xi2 = this.A0E;
        if (c209529xi2 != null) {
            A06(this.A0C, c209529xi2);
        }
    }

    public void A04(C2D2 c2d2) {
        C52829Pu8 c52829Pu8 = this.A09;
        if (c52829Pu8 != null) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C53916QiY c53916QiY = c52829Pu8.A03;
            R2F r2f = c53916QiY.A04;
            if (r2f != null) {
                c53916QiY.A0R = true;
                r2f.resume();
            }
            c53916QiY.A07 = c2d2.A07();
            c53916QiY.A03 = new C174378Ce(AbstractC22353AkE.A0D(c2d2).getWidth(), AbstractC22353AkE.A0D(c2d2).getHeight());
            C53916QiY.A01(fbUserSession, c53916QiY);
            R2F r2f2 = c53916QiY.A04;
            if (r2f2 != null) {
                C8D2 c8d2 = r2f2.A02;
                c8d2.A0I = C0RG.A0C;
                c8d2.A0L(null, new R3A(null, c2d2));
            }
        }
    }

    public void A05(C2D2 c2d2, boolean z) {
        C52829Pu8 c52829Pu8 = this.A09;
        if (c52829Pu8 != null) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C53916QiY c53916QiY = c52829Pu8.A03;
            c53916QiY.A04(fbUserSession);
            R2F r2f = c53916QiY.A04;
            if (r2f != null) {
                c53916QiY.A0R = true;
                r2f.resume();
            }
            c53916QiY.A07 = c2d2.A07();
            c53916QiY.A03 = new C174378Ce(AbstractC22353AkE.A0D(c2d2).getWidth(), AbstractC22353AkE.A0D(c2d2).getHeight());
            C53916QiY.A01(fbUserSession, c53916QiY);
            R2F r2f2 = c53916QiY.A04;
            if (r2f2 != null) {
                C8D2 c8d2 = r2f2.A02;
                c8d2.A0I = C0RG.A0C;
                c8d2.A0L(null, new R3A(null, c2d2));
            }
            if (z) {
                c53916QiY.A0S = true;
                QXU qxu = c53916QiY.A0M;
                if (qxu != null) {
                    C209529xi c209529xi = qxu.A0B;
                    QF2 qf2A00 = QXU.A00(qxu);
                    FbUserSession fbUserSession2 = qxu.A01;
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C273418w.A0D(qf2A00.A00);
                    if (c209529xi != null) {
                        quickPerformanceLogger.markerStart(5505185);
                        C273418w.A0C(QXU.A00(qxu).A00).markerPoint(5505185, "APPLY_FACE_DETECTION_EFFECT");
                        C53388QEz c53388QEz = qxu.A08;
                        C209529xi c209529xi2 = qxu.A0B;
                        P1v p1v = new P1v(qxu, 2);
                        C53916QiY c53916QiY2 = c53388QEz.A00;
                        C53916QiY.A02(c53916QiY2.A02, c53916QiY2, c209529xi2, p1v);
                        return;
                    }
                    quickPerformanceLogger.markerStart(5505185);
                    C52532Poz c52532Poz = qxu.A07;
                    C24750yX.A0G(fbUserSession2, 0);
                    Context context = c52532Poz.A00;
                    C197179Qq c197179QqA0j = ((HTL) C273318u.A05(context, 502)).A0j(context, fbUserSession2);
                    ((AbstractC36548HYb) c197179QqA0j).A00 = new C51721OzH(c52532Poz);
                    c197179QqA0j.A0A(((C41733Jme) C273418w.A0D(c52532Poz.A01)).A02(ImmutableList.m411of((Object) "1568834613233542")));
                }
            }
        }
    }

    public void A06(EffectItem effectItem, C209529xi c209529xi) {
        C8D2 c8d2;
        this.A0E = c209529xi;
        this.A0C = effectItem;
        C52829Pu8 c52829Pu8 = this.A09;
        if (c52829Pu8 != null) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C53916QiY c53916QiY = c52829Pu8.A03;
            QF1 qf1 = c52829Pu8.A04;
            if (c53916QiY.A0R) {
                c53916QiY.A0S = false;
                P1u p1u = new P1u(qf1, c53916QiY, 1);
                if (c53916QiY.A0N != null) {
                    if (c53916QiY.A04 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c209529xi != null) {
                        A2S a2s = new A2S(c209529xi);
                        NjK njK = ((NiS) AbstractC29061Hl.A04(c53916QiY.A00, fbUserSession, 131779)).A01.A08;
                        a2s.A03 = njK == null ? new Ni8() : new Ni9(njK);
                        c209529xi = new C209529xi(a2s);
                    }
                    AHP ahp = new AHP(c209529xi, p1u);
                    R2F r2f = c53916QiY.A04;
                    if (r2f == null || (c8d2 = r2f.A02) == null) {
                        return;
                    }
                    C174978Eu c174978Eu = c53916QiY.A0N;
                    if (c174978Eu == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c8d2.A0O(ahp, c174978Eu);
                }
            }
        }
    }

    public void A07(EffectItem effectItem, C209529xi c209529xi) {
        this.A0D = c209529xi;
        this.A0B = effectItem;
        C52829Pu8 c52829Pu8 = this.A09;
        if (c52829Pu8 != null) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C53916QiY c53916QiY = c52829Pu8.A03;
            QF1 qf1 = c52829Pu8.A04;
            if (c53916QiY.A0R) {
                c53916QiY.A0S = false;
                C53916QiY.A02(fbUserSession, c53916QiY, c209529xi, new P1u(qf1, c53916QiY, 1));
            }
        }
    }
}
