package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import redex.C$StoreFenceHelper;

/* renamed from: X.RcM */
/* loaded from: classes10.dex */
public final class C55200RcM extends Thread {
    public static final String __redex_internal_original_name = "VoiceEmbodimentGLTextureView$GLThread";
    public int A00;
    public int A01;
    public int A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public QX8 A0D;
    public boolean A0E;
    public boolean A0F;
    public final WeakReference A0G;
    public final ArrayList A0H;

    public C55200RcM(WeakReference weakReference) {
        C24750yX.A0G(weakReference, 1);
        this.A09 = true;
        this.A0H = AnonymousClass001.A0t();
        this.A05 = true;
        this.A00 = 1;
        this.A0G = weakReference;
    }

    /* JADX WARN: Code restructure failed: missing block: B:665:0x03c8, code lost:
    
        throw p000X.AnonymousClass001.A0L("eglChooseConfig failed");
     */
    /* JADX WARN: Removed duplicated region for block: B:503:0x01dc A[Catch: RuntimeException -> 0x03d0, all -> 0x03dc, TryCatch #6 {all -> 0x03dc, blocks: (B:377:0x0036, B:380:0x003c, B:382:0x0044, B:383:0x004a, B:385:0x004e, B:387:0x005a, B:388:0x0062, B:390:0x0066, B:392:0x006a, B:394:0x006e, B:395:0x0071, B:396:0x0078, B:398:0x007c, B:400:0x0080, B:402:0x0087, B:403:0x0090, B:405:0x0094, B:407:0x0098, B:409:0x009c, B:411:0x00a0, B:413:0x00a4, B:415:0x00a8, B:419:0x00b1, B:424:0x00be, B:426:0x00c2, B:428:0x00c8, B:429:0x00ca, B:430:0x00cc, B:432:0x00d0, B:433:0x00d2, B:439:0x00e1, B:441:0x00e5, B:445:0x00f8, B:446:0x00fe, B:448:0x0104, B:450:0x010c, B:452:0x0112, B:453:0x0118, B:454:0x0119, B:456:0x0123, B:457:0x0127, B:459:0x012f, B:460:0x013c, B:521:0x0213, B:461:0x013d, B:463:0x0141, B:465:0x0149, B:467:0x015d, B:469:0x0161, B:471:0x016f, B:472:0x0177, B:474:0x0184, B:475:0x0186, B:477:0x0190, B:482:0x019a, B:484:0x01a4, B:485:0x01a6, B:487:0x01b0, B:488:0x01b2, B:490:0x01bc, B:491:0x01be, B:493:0x01c7, B:507:0x01e4, B:509:0x01ea, B:511:0x01fd, B:515:0x0205, B:516:0x0209, B:518:0x020d, B:658:0x03ad, B:659:0x03b3, B:503:0x01dc, B:660:0x03b4, B:661:0x03ba, B:662:0x03bb, B:663:0x03c1, B:664:0x03c2, B:665:0x03c8, B:666:0x03c9, B:667:0x03cf, B:522:0x0215, B:669:0x03d1, B:671:0x03d5, B:672:0x03d8, B:673:0x03db, B:423:0x00b8, B:434:0x00d5, B:436:0x00d9, B:438:0x00dd, B:524:0x0220, B:526:0x0224, B:528:0x0228, B:529:0x0238, B:530:0x023e), top: B:699:0x0036, outer: #1, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:636:0x037b A[Catch: all -> 0x03e6, TRY_LEAVE, TryCatch #1 {all -> 0x03e6, blocks: (B:375:0x0033, B:376:0x0035, B:645:0x038f, B:531:0x0243, B:534:0x0247, B:536:0x0251, B:538:0x0255, B:540:0x0259, B:542:0x025d, B:544:0x0261, B:546:0x026f, B:548:0x0273, B:550:0x0277, B:551:0x0280, B:553:0x0286, B:555:0x028a, B:557:0x028e, B:559:0x0292, B:561:0x029c, B:568:0x02af, B:570:0x02b5, B:564:0x02a1, B:650:0x0399, B:678:0x03e5, B:677:0x03df, B:651:0x03a0, B:562:0x029f, B:374:0x0032, B:656:0x03ab, B:573:0x02ba, B:575:0x02be, B:577:0x02c3, B:578:0x02c7, B:579:0x02cc, B:580:0x02d5, B:598:0x0308, B:601:0x030d, B:603:0x0315, B:605:0x0319, B:607:0x031d, B:608:0x031f, B:612:0x032a, B:614:0x0332, B:616:0x0336, B:618:0x0341, B:621:0x034b, B:623:0x034f, B:624:0x0354, B:626:0x0358, B:628:0x035e, B:630:0x0368, B:631:0x036c, B:633:0x0372, B:636:0x037b, B:638:0x0381, B:675:0x03dd, B:569:0x02b0, B:567:0x02a6, B:637:0x037c, B:377:0x0036, B:380:0x003c, B:382:0x0044, B:383:0x004a, B:385:0x004e, B:387:0x005a, B:388:0x0062, B:390:0x0066, B:392:0x006a, B:394:0x006e, B:395:0x0071, B:396:0x0078, B:398:0x007c, B:400:0x0080, B:402:0x0087, B:403:0x0090, B:405:0x0094, B:407:0x0098, B:409:0x009c, B:411:0x00a0, B:413:0x00a4, B:415:0x00a8, B:419:0x00b1, B:424:0x00be, B:426:0x00c2, B:428:0x00c8, B:429:0x00ca, B:430:0x00cc, B:432:0x00d0, B:433:0x00d2, B:439:0x00e1, B:441:0x00e5, B:445:0x00f8, B:446:0x00fe, B:448:0x0104, B:450:0x010c, B:452:0x0112, B:453:0x0118, B:454:0x0119, B:456:0x0123, B:457:0x0127, B:459:0x012f, B:460:0x013c, B:521:0x0213, B:461:0x013d, B:463:0x0141, B:465:0x0149, B:467:0x015d, B:469:0x0161, B:471:0x016f, B:472:0x0177, B:474:0x0184, B:475:0x0186, B:477:0x0190, B:482:0x019a, B:484:0x01a4, B:485:0x01a6, B:487:0x01b0, B:488:0x01b2, B:490:0x01bc, B:491:0x01be, B:493:0x01c7, B:507:0x01e4, B:509:0x01ea, B:511:0x01fd, B:515:0x0205, B:516:0x0209, B:518:0x020d, B:658:0x03ad, B:659:0x03b3, B:503:0x01dc, B:660:0x03b4, B:661:0x03ba, B:662:0x03bb, B:663:0x03c1, B:664:0x03c2, B:665:0x03c8, B:666:0x03c9, B:667:0x03cf, B:522:0x0215, B:669:0x03d1, B:671:0x03d5, B:672:0x03d8, B:673:0x03db, B:423:0x00b8, B:434:0x00d5, B:436:0x00d9, B:438:0x00dd, B:524:0x0220, B:526:0x0224, B:528:0x0228, B:529:0x0238, B:530:0x023e), top: B:691:0x0033, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:722:0x038b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0033 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        GLSurfaceView.Renderer renderer;
        GLSurfaceView.Renderer renderer2;
        GLSurfaceView.Renderer renderer3;
        EGLSurface eGLSurfaceEglCreateWindowSurface;
        EGL10 egl10;
        EGL10 egl102;
        EGLConfig eGLConfig;
        EGLContext eGLContextEglCreateContext;
        WeakReference weakReference = this.A0G;
        C24750yX.A0G(weakReference, 1);
        QX8 qx8 = new QX8();
        qx8.A00 = weakReference;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = qx8;
        this.A07 = false;
        this.A08 = false;
        GL10 gl10 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int i = 0;
        int i2 = 0;
        Object objRemove = null;
        loop0: while (true) {
            try {
                QO3 qo3 = AbstractTextureViewSurfaceTextureListenerC51384Os9.A09;
                synchronized (qo3) {
                    while (!this.A0F) {
                        try {
                            ArrayList arrayList = this.A0H;
                            if (arrayList.isEmpty()) {
                                if (this.A0A) {
                                    A02();
                                    A01();
                                    this.A0A = false;
                                    z8 = true;
                                }
                                if (z4) {
                                    A02();
                                    A01();
                                    z4 = false;
                                }
                                if (!this.A06 && !this.A0C) {
                                    if (this.A08) {
                                        A02();
                                    }
                                    this.A0C = true;
                                    this.A0B = false;
                                    qo3.notifyAll();
                                }
                                if (this.A06 && this.A0C) {
                                    this.A0C = false;
                                    qo3.notifyAll();
                                }
                                if (z7) {
                                    z6 = false;
                                    z7 = false;
                                    this.A0E = true;
                                    qo3.notifyAll();
                                }
                                if (this.A06 && !this.A0B && this.A02 > 0 && this.A01 > 0 && (this.A09 || this.A00 == 1)) {
                                    if (!this.A07) {
                                        if (z8) {
                                            z8 = false;
                                        } else {
                                            C55200RcM c55200RcM = qo3.A00;
                                            try {
                                                if (c55200RcM == this || c55200RcM == null) {
                                                    qo3.A00 = this;
                                                    qo3.notifyAll();
                                                } else {
                                                    if (!qo3.A02) {
                                                        if (AbstractTextureViewSurfaceTextureListenerC51384Os9.A08 >= 131072) {
                                                            qo3.A03 = true;
                                                        }
                                                        qo3.A02 = true;
                                                    }
                                                    if (!qo3.A03) {
                                                        c55200RcM.A0A = true;
                                                    }
                                                    qo3.notifyAll();
                                                }
                                                QX8 qx82 = this.A0D;
                                                if (qx82 != null) {
                                                    EGL egl = EGLContext.getEGL();
                                                    C24750yX.A0K(egl, "null cannot be cast to non-null type javax.microedition.khronos.egl.EGL10");
                                                    EGL10 egl103 = (EGL10) egl;
                                                    qx82.A01 = egl103;
                                                    EGLDisplay eGLDisplayEglGetDisplay = egl103 != null ? egl103.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY) : null;
                                                    qx82.A04 = eGLDisplayEglGetDisplay;
                                                    if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                                                        throw AnonymousClass001.A0T("eglGetDisplay failed");
                                                    }
                                                    int[] iArrA1Z = AbstractC36435HSq.A1Z();
                                                    EGL10 egl104 = qx82.A01;
                                                    if (egl104 != null && !egl104.eglInitialize(eGLDisplayEglGetDisplay, iArrA1Z)) {
                                                        throw AnonymousClass001.A0T("eglInitialize failed");
                                                    }
                                                    AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os9 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) qx82.A00.get();
                                                    if (abstractTextureViewSurfaceTextureListenerC51384Os9 == null) {
                                                        qx82.A02 = null;
                                                        qx82.A03 = null;
                                                    } else {
                                                        QI5 qi5 = abstractTextureViewSurfaceTextureListenerC51384Os9.A02;
                                                        if (qi5 != null) {
                                                            EGL10 egl105 = qx82.A01;
                                                            EGLDisplay eGLDisplay = qx82.A04;
                                                            int[] iArr = new int[1];
                                                            if (egl105 == null) {
                                                                break loop0;
                                                            }
                                                            int[] iArr2 = qi5.A00;
                                                            if (!egl105.eglChooseConfig(eGLDisplay, iArr2, null, 0, iArr)) {
                                                                break loop0;
                                                            }
                                                            int i3 = iArr[0];
                                                            if (i3 <= 0) {
                                                                throw AnonymousClass001.A0L("No configs match configSpec");
                                                            }
                                                            EGLConfig[] eGLConfigArr = new EGLConfig[i3];
                                                            if (!egl105.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr, i3, iArr)) {
                                                                throw AnonymousClass001.A0L("eglChooseConfig#2 failed");
                                                            }
                                                            Pb6 pb6 = (Pb6) qi5;
                                                            int length = eGLConfigArr.length;
                                                            int i4 = 0;
                                                            while (true) {
                                                                eGLConfig = eGLConfigArr[i4];
                                                                int[] iArr3 = pb6.A02;
                                                                int i5 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12325, iArr3) ? iArr3[0] : 0;
                                                                int i6 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12326, iArr3) ? iArr3[0] : 0;
                                                                if (i5 >= 16 && i6 >= 0) {
                                                                    int i7 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12324, iArr3) ? iArr3[0] : 0;
                                                                    int i8 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12323, iArr3) ? iArr3[0] : 0;
                                                                    int i9 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12322, iArr3) ? iArr3[0] : 0;
                                                                    int i10 = egl105.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12321, iArr3) ? iArr3[0] : 0;
                                                                    if (i7 == 8 && i8 == 8 && i9 == 8 && i10 == 8) {
                                                                        if (eGLConfig == null) {
                                                                            break loop0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    i4++;
                                                                    if (i4 >= length) {
                                                                        break loop0;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            eGLConfig = null;
                                                        }
                                                        qx82.A02 = eGLConfig;
                                                        QGY qgy = abstractTextureViewSurfaceTextureListenerC51384Os9.A03;
                                                        if (qgy != null) {
                                                            EGL10 egl106 = qx82.A01;
                                                            EGLDisplay eGLDisplay2 = qx82.A04;
                                                            int i11 = qgy.A00.A00;
                                                            int[] iArr4 = {12440, i11, 12344};
                                                            eGLContextEglCreateContext = null;
                                                            if (egl106 != null) {
                                                                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                                                                if (i11 == 0) {
                                                                    iArr4 = null;
                                                                }
                                                                eGLContextEglCreateContext = egl106.eglCreateContext(eGLDisplay2, eGLConfig, eGLContext, iArr4);
                                                            }
                                                        } else {
                                                            eGLContextEglCreateContext = null;
                                                        }
                                                        qx82.A03 = eGLContextEglCreateContext;
                                                        if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == EGL10.EGL_NO_CONTEXT) {
                                                        }
                                                        qx82.A05 = null;
                                                    }
                                                    qx82.A03 = null;
                                                    EGL10 egl107 = qx82.A01;
                                                    if (egl107 != null) {
                                                        QX8.A06.A00("createContext", egl107.eglGetError());
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    qx82.A05 = null;
                                                }
                                                this.A07 = true;
                                                z = true;
                                                qo3.notifyAll();
                                            } catch (RuntimeException e) {
                                                if (qo3.A00 == this) {
                                                    qo3.A00 = null;
                                                }
                                                qo3.notifyAll();
                                                throw e;
                                            }
                                        }
                                    }
                                    if (this.A07 && !this.A08) {
                                        this.A08 = true;
                                        z2 = true;
                                        z3 = true;
                                        z5 = true;
                                    }
                                    if (this.A08) {
                                        if (this.A05) {
                                            z5 = true;
                                            i = this.A02;
                                            i2 = this.A01;
                                            z6 = true;
                                            z2 = true;
                                            this.A05 = false;
                                        }
                                        this.A09 = false;
                                        qo3.notifyAll();
                                    }
                                }
                                qo3.wait();
                            } else {
                                objRemove = arrayList.remove(0);
                            }
                            GL gl = null;
                            if (objRemove != null) {
                                ((Runnable) objRemove).run();
                                objRemove = null;
                            } else {
                                if (z2) {
                                    QX8 qx83 = this.A0D;
                                    if (qx83 != null) {
                                        if (qx83.A01 == null) {
                                            throw AnonymousClass001.A0T("egl not initialized");
                                        }
                                        if (qx83.A04 == null) {
                                            throw AnonymousClass001.A0T("eglDisplay not initialized");
                                        }
                                        if (qx83.A02 == null) {
                                            throw AnonymousClass001.A0T("eglConfig not initialized");
                                        }
                                        QX8.A00(qx83);
                                        AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os92 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) qx83.A00.get();
                                        if (abstractTextureViewSurfaceTextureListenerC51384Os92 == null || (egl102 = qx83.A01) == null || abstractTextureViewSurfaceTextureListenerC51384Os92.A04 == null) {
                                            eGLSurfaceEglCreateWindowSurface = null;
                                        } else {
                                            EGLDisplay eGLDisplay3 = qx83.A04;
                                            EGLConfig eGLConfig2 = qx83.A02;
                                            SurfaceTexture surfaceTexture = abstractTextureViewSurfaceTextureListenerC51384Os92.getSurfaceTexture();
                                            eGLSurfaceEglCreateWindowSurface = null;
                                            try {
                                                eGLSurfaceEglCreateWindowSurface = egl102.eglCreateWindowSurface(eGLDisplay3, eGLConfig2, surfaceTexture, null);
                                            } catch (IllegalArgumentException unused) {
                                            }
                                        }
                                        qx83.A05 = eGLSurfaceEglCreateWindowSurface;
                                        if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                            egl10 = qx83.A01;
                                            if (egl10 != null) {
                                                egl10.eglGetError();
                                            }
                                        } else {
                                            egl10 = qx83.A01;
                                            if (egl10 == null || egl10.eglMakeCurrent(qx83.A04, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, qx83.A03)) {
                                                synchronized (qo3) {
                                                    try {
                                                        this.A04 = true;
                                                        qo3.notifyAll();
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                z2 = false;
                                            } else {
                                                egl10.eglGetError();
                                            }
                                        }
                                    }
                                    synchronized (qo3) {
                                        this.A04 = true;
                                        this.A0B = true;
                                        qo3.notifyAll();
                                    }
                                }
                                if (z3) {
                                    QX8 qx84 = this.A0D;
                                    if (qx84 != null) {
                                        EGLContext eGLContext2 = qx84.A03;
                                        gl = eGLContext2 != null ? eGLContext2.getGL() : null;
                                        qx84.A00.get();
                                    }
                                    C24750yX.A0K(gl, "null cannot be cast to non-null type javax.microedition.khronos.opengles.GL10");
                                    GL10 gl102 = (GL10) gl;
                                    gl10 = gl102;
                                    synchronized (qo3) {
                                        try {
                                            if (!qo3.A01) {
                                                if (!qo3.A02) {
                                                    if (AbstractTextureViewSurfaceTextureListenerC51384Os9.A08 >= 131072) {
                                                        qo3.A03 = true;
                                                    }
                                                    qo3.A02 = true;
                                                }
                                                String strGlGetString = gl102 != null ? gl102.glGetString(7937) : null;
                                                if (AbstractTextureViewSurfaceTextureListenerC51384Os9.A08 < 131072) {
                                                    if (strGlGetString != null) {
                                                        qo3.A03 = !C24750yX.A0W("Q3Dimension MSM7500 ", 1, strGlGetString);
                                                    }
                                                    qo3.notifyAll();
                                                }
                                                qo3.A01 = true;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    z3 = false;
                                }
                                if (z) {
                                    AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os93 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) weakReference.get();
                                    if (abstractTextureViewSurfaceTextureListenerC51384Os93 != null && (renderer3 = abstractTextureViewSurfaceTextureListenerC51384Os93.A01) != null) {
                                        QX8 qx85 = this.A0D;
                                        renderer3.onSurfaceCreated(gl10, qx85 != null ? qx85.A02 : null);
                                    }
                                    z = false;
                                }
                                if (z5) {
                                    AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os94 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) weakReference.get();
                                    if (abstractTextureViewSurfaceTextureListenerC51384Os94 != null && (renderer2 = abstractTextureViewSurfaceTextureListenerC51384Os94.A01) != null) {
                                        renderer2.onSurfaceChanged(gl10, i, i2);
                                    }
                                    z5 = false;
                                }
                                AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os95 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) weakReference.get();
                                if (gl10 != null && abstractTextureViewSurfaceTextureListenerC51384Os95 != null && (renderer = abstractTextureViewSurfaceTextureListenerC51384Os95.A01) != null) {
                                    renderer.onDrawFrame(gl10);
                                }
                                QX8 qx86 = this.A0D;
                                if (qx86 != null) {
                                    EGL10 egl108 = qx86.A01;
                                    int iEglGetError = 12288;
                                    if (egl108 != null && !egl108.eglSwapBuffers(qx86.A04, qx86.A05)) {
                                        iEglGetError = egl108.eglGetError();
                                    }
                                    Integer numValueOf = Integer.valueOf(iEglGetError);
                                    if (numValueOf == null) {
                                        synchronized (qo3) {
                                            this.A0B = true;
                                            qo3.notifyAll();
                                        }
                                        if (!z6) {
                                            z7 = true;
                                        }
                                    } else {
                                        int iIntValue = numValueOf.intValue();
                                        if (iIntValue != 12288) {
                                            if (iIntValue == 12302) {
                                                z4 = true;
                                            }
                                        }
                                        if (!z6) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    synchronized (qo3) {
                        A02();
                        A01();
                    }
                    return;
                }
            } catch (Throwable th4) {
                synchronized (AbstractTextureViewSurfaceTextureListenerC51384Os9.A09) {
                    A02();
                    A01();
                    throw th4;
                }
            }
        }
        throw AnonymousClass001.A0L("No config chosen");
    }

    private final void A01() {
        if (this.A07) {
            QX8 qx8 = this.A0D;
            if (qx8 != null) {
                EGLContext eGLContext = qx8.A03;
                if (eGLContext != null) {
                    AbstractTextureViewSurfaceTextureListenerC51384Os9 abstractTextureViewSurfaceTextureListenerC51384Os9 = (AbstractTextureViewSurfaceTextureListenerC51384Os9) qx8.A00.get();
                    if (abstractTextureViewSurfaceTextureListenerC51384Os9 != null && abstractTextureViewSurfaceTextureListenerC51384Os9.A03 != null) {
                        EGL10 egl10 = qx8.A01;
                        EGLDisplay eGLDisplay = qx8.A04;
                        if (egl10 != null && !egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                            QX8.A06.A00("eglDestroyContex", egl10.eglGetError());
                            throw C0RU.createAndThrow();
                        }
                    }
                    qx8.A03 = null;
                }
                EGLDisplay eGLDisplay2 = qx8.A04;
                if (eGLDisplay2 != null) {
                    EGL10 egl102 = qx8.A01;
                    if (egl102 != null) {
                        egl102.eglTerminate(eGLDisplay2);
                    }
                    qx8.A04 = null;
                }
            }
            this.A07 = false;
            QO3 qo3 = AbstractTextureViewSurfaceTextureListenerC51384Os9.A09;
            if (qo3.A00 == this) {
                qo3.A00 = null;
            }
            qo3.notifyAll();
        }
    }

    private final void A02() {
        if (this.A08) {
            this.A08 = false;
            QX8 qx8 = this.A0D;
            if (qx8 != null) {
                QX8.A00(qx8);
            }
        }
    }

    public final void A03() {
        QO3 qo3 = AbstractTextureViewSurfaceTextureListenerC51384Os9.A09;
        synchronized (qo3) {
            this.A0F = true;
            qo3.notifyAll();
            while (!this.A03) {
                try {
                    qo3.wait();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            }
        }
    }

    public final void A04(int i, int i2) {
        QO3 qo3 = AbstractTextureViewSurfaceTextureListenerC51384Os9.A09;
        synchronized (qo3) {
            this.A02 = i;
            this.A01 = i2;
            this.A05 = true;
            this.A09 = true;
            this.A0E = false;
            qo3.notifyAll();
            while (!this.A03 && !this.A0E && this.A07 && this.A08 && this.A06 && !this.A0B && this.A02 > 0 && this.A01 > 0 && (this.A09 || this.A00 == 1)) {
                try {
                    qo3.wait();
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AbstractC50866Og1.A1Q("GLThread ", this);
        try {
            A00();
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            AbstractTextureViewSurfaceTextureListenerC51384Os9.A09.A00(this);
            throw th;
        }
        AbstractTextureViewSurfaceTextureListenerC51384Os9.A09.A00(this);
    }
}
