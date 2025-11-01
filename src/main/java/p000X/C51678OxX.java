package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.OxX */
/* loaded from: classes10.dex */
public final class C51678OxX extends AbstractC51679OxY {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Display A04;
    public TextureView A05;
    public InterfaceC55626Rlo A06;
    public C52637Pqj A07;
    public QEH A08;
    public QEI A09;
    public P3O A0A;
    public InterfaceC55632Rlu A0B;
    public JNA A0C;
    public JNB A0D;
    public InterfaceC55933Rsk A0E;
    public InterfaceC55690Rmr A0F;
    public InterfaceC22015AeD A0G;
    public InterfaceC55691Rms A0H;
    public InterfaceC55692Rmt A0I;
    public InterfaceC55693Rmu A0J;
    public QQJ A0K;
    public QQJ A0L;
    public InterfaceC55699Rn0 A0M;
    public InterfaceC55913RsF A0N;
    public C53689QWx A0O;
    public Float A0P;
    public Integer A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public int A0V;
    public int A0W;
    public int A0X;
    public int A0Y;
    public QZf A0Z;
    public C53995QlD A0a;
    public InterfaceC22331Ajs A0b;
    public InterfaceC56020RuQ A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public final EnumC52151Pdb A0g;
    public final C8F9 A0h;
    public final InterfaceC56033Ruf A0i;
    public final Context A0j;
    public final InterfaceC56157Rww A0k;
    public final String A0l;
    public volatile boolean A0m;

    public C51678OxX(InterfaceC56103Rvt interfaceC56103Rvt) {
        super(interfaceC56103Rvt);
        super.A01 = AbstractC50863Ofy.A0U();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0h = AbstractC50863Ofy.A0U();
        this.A02 = 0;
        this.A0X = 0;
        this.A0Y = 0;
        this.A00 = -1;
        this.A0d = true;
        this.A0R = true;
        this.A0U = true;
        this.A0e = false;
        InterfaceC56103Rvt interfaceC56103Rvt2 = ((R5S) this).A00;
        this.A0j = interfaceC56103Rvt2.getContext();
        QSt qSt = QWL.A02;
        Object objAfr = interfaceC56103Rvt2.Afr(qSt);
        if (objAfr == null) {
            throw AnonymousClass002.A05(qSt, "Configuration is not available: ", AnonymousClass001.A0k());
        }
        this.A0l = (String) objAfr;
        Boolean bool = (Boolean) interfaceC56103Rvt2.Afr(InterfaceC56061Rv9.A0A);
        EnumC52151Pdb enumC52151Pdb = (bool == null ? Boolean.valueOf(AbstractC205059o7.A00(interfaceC56103Rvt2.getContext(), false)) : bool).booleanValue() ? EnumC52151Pdb.CAMERA2 : EnumC52151Pdb.CAMERA1;
        this.A0g = enumC52151Pdb;
        InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt2.AfK(InterfaceC56157Rww.A00);
        this.A0k = interfaceC56157Rww;
        QSt qSt2 = InterfaceC56061Rv9.A00;
        InterfaceC56033Ruf interfaceC56033Ruf = (InterfaceC56033Ruf) interfaceC56103Rvt2.Afr(qSt2);
        this.A0i = interfaceC56033Ruf == null ? (InterfaceC56033Ruf) A0A(qSt2, Q6K.A00(interfaceC56103Rvt2.getContext(), interfaceC56157Rww.Aqv("Lite-Controller-Thread"), enumC52151Pdb, false)) : interfaceC56033Ruf;
        ((AbstractC51679OxY) this).A00 = 0;
        this.A0T = true;
        this.A0S = true;
        this.A0e = R5S.A09(this, InterfaceC56061Rv9.A02, false);
        if (R5S.A09(this, InterfaceC56061Rv9.A01, false)) {
            this.A0F = new InterfaceC55690Rmr() { // from class: X.R7M
                @Override // p000X.InterfaceC55690Rmr
                public final void C3I(C55177Rbq c55177Rbq) {
                    C54138Qq1.A07(c55177Rbq, ((AbstractC51679OxY) this.A00).A01.A00);
                }
            };
        }
        Q6E q6e = InterfaceC22331Ajs.A00;
        if (interfaceC56103Rvt2.BVy(q6e)) {
            this.A0b = (InterfaceC22331Ajs) interfaceC56103Rvt2.AfK(q6e);
        }
        this.A0W = 1920;
        this.A0V = 1080;
        this.A0f = true;
    }

    public static QZf A00(C51678OxX c51678OxX) {
        QZf qZf = c51678OxX.A0Z;
        if (qZf != null) {
            return qZf;
        }
        QZf qZf2 = new QZf(c51678OxX.A0k);
        c51678OxX.A0Z = qZf2;
        return qZf2;
    }

    public static C53995QlD A01(C51678OxX c51678OxX) {
        P3F p3f = InterfaceC56134RwZ.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51678OxX).A00;
        if (interfaceC56103Rvt.BVx(p3f)) {
            interfaceC56103Rvt.AfJ(p3f);
            throw AnonymousClass001.A0R("getCameraEventLogger");
        }
        Q6E q6e = InterfaceC56158Rwx.A00;
        if (interfaceC56103Rvt.BVy(q6e) && interfaceC56103Rvt.BVy(InterfaceC56157Rww.A00) && c51678OxX.A0a == null) {
            c51678OxX.A0a = new C53995QlD(InterfaceC56103Rvt.A02(interfaceC56103Rvt, q6e), new HandlerC51362Ori(Looper.getMainLooper()));
        }
        return c51678OxX.A0a;
    }

    public static InterfaceC56020RuQ A02(C51678OxX c51678OxX) {
        InterfaceC56020RuQ interfaceC56020RuQBHK = c51678OxX.A0c;
        if (interfaceC56020RuQBHK == null) {
            interfaceC56020RuQBHK = ((InterfaceC56152Rwr) ((R5S) c51678OxX).A00.AfJ(InterfaceC56152Rwr.A00)).BHK();
            c51678OxX.A0c = interfaceC56020RuQBHK;
        }
        AnonymousClass066.A00(interfaceC56020RuQBHK);
        return interfaceC56020RuQBHK;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c5 A[Catch: RuntimeException -> 0x00c9, PHI: r1
      0x00c5: PHI (r1v5 android.view.Display) = (r1v4 android.view.Display), (r1v6 android.view.Display) binds: [B:50:0x00b9, B:53:0x00c3] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x00c9, blocks: (B:49:0x00b5, B:52:0x00bd, B:54:0x00c5), top: B:73:0x00b5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(final C51678OxX c51678OxX) {
        if (c51678OxX.A0S) {
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
            InterfaceC55913RsF interfaceC55913RsF = c51678OxX.A0N;
            InterfaceC55913RsF interfaceC55913RsF2 = interfaceC55913RsF;
            if (interfaceC55913RsF == null) {
                int i = c51678OxX.A02;
                int i2 = c51678OxX.A0X;
                int i3 = c51678OxX.A0Y;
                R82 r82 = new R82();
                r82.A01 = i;
                r82.A00 = i2;
                r82.A02 = i3;
                r82.A07 = true;
                r82.A06 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC55913RsF2 = r82;
            }
            PfD pfD = PfD.HIGH;
            Map map = C54488R7v.A01;
            InterfaceC55699Rn0 c54486R7t = c51678OxX.A0M;
            if (c54486R7t == null) {
                c54486R7t = new C54486R7t();
            }
            boolean zClM = ((InterfaceC56152Rwr) ((R5S) c51678OxX).A00.AfJ(InterfaceC56152Rwr.A00)).ClM();
            boolean z = c51678OxX.A0e;
            boolean z2 = !c51678OxX.A0f;
            Object objA0A = c51678OxX.A0A(InterfaceC56061Rv9.A08, false);
            Object objA0A2 = c51678OxX.A0A(InterfaceC56061Rv9.A04, false);
            Object objA0A3 = c51678OxX.A0A(InterfaceC56061Rv9.A07, false);
            Object objA0A4 = c51678OxX.A0A(InterfaceC56061Rv9.A05, false);
            Object objA0A5 = c51678OxX.A0A(InterfaceC56061Rv9.A03, false);
            Integer num = c51678OxX.A0Q;
            InterfaceC22331Ajs interfaceC22331Ajs = c51678OxX.A0b;
            P3O p3o = new P3O(pfD, pfD, c54486R7t, interfaceC55913RsF2, zClM, z, z2);
            p3o.A01 = num;
            p3o.A00 = interfaceC22331Ajs;
            p3o.A00(InterfaceC56101Rvr.A06, (Object) true);
            p3o.A00(InterfaceC56101Rvr.A0I, (Object) false);
            p3o.A00(InterfaceC56101Rvr.A0F, objA0A);
            p3o.A00(InterfaceC56101Rvr.A0C, objA0A2);
            p3o.A00(InterfaceC56101Rvr.A0E, objA0A3);
            p3o.A00(InterfaceC56101Rvr.A0D, objA0A4);
            p3o.A00(InterfaceC56101Rvr.A0B, objA0A5);
            c51678OxX.A0A = p3o;
            int i4 = c51678OxX.A0W;
            int i5 = c51678OxX.A0V;
            InterfaceC56020RuQ interfaceC56020RuQA02 = A02(c51678OxX);
            HashMap mapA0w = AnonymousClass001.A0w();
            int rotation = 0;
            try {
                Display display = c51678OxX.A04;
                TextureView textureView = c51678OxX.A05;
                if (display != null) {
                    rotation = display.getRotation();
                } else if (textureView != null) {
                    display = textureView.getDisplay();
                    c51678OxX.A04 = display;
                    if (display != null) {
                    }
                }
            } catch (RuntimeException unused) {
            }
            c51678OxX.A00 = rotation;
            InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
            InterfaceC22015AeD interfaceC22015AeD = c51678OxX.A0G;
            if (interfaceC22015AeD == null) {
                interfaceC22015AeD = new InterfaceC22015AeD() { // from class: X.KEu
                    @Override // p000X.InterfaceC22015AeD
                    public final void C6Q(Point point, Integer num2) {
                        JNA jna = this.A00.A0C;
                        if (jna != null) {
                            switch (num2.intValue()) {
                                case 0:
                                case 3:
                                    if (point != null) {
                                        C40803JTe c40803JTe = jna.A00.A0S;
                                        float f = point.x;
                                        float f2 = point.y;
                                        if (!c40803JTe.A04) {
                                            c40803JTe.A04 = true;
                                            C43961wV c43961wV = c40803JTe.A03;
                                            c43961wV.A01().setVisibility(0);
                                            c43961wV.A01().setAlpha(0.0f);
                                            RunnableC43126KYw runnableC43126KYw = c40803JTe.A02;
                                            runnableC43126KYw.A00 = f;
                                            runnableC43126KYw.A01 = f2;
                                            c40803JTe.A00.post(runnableC43126KYw);
                                            break;
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                };
                c51678OxX.A0G = interfaceC22015AeD;
            }
            interfaceC56033Ruf.CzB(interfaceC22015AeD);
            String str = c51678OxX.A0l;
            int i6 = ((AbstractC51679OxY) c51678OxX).A00;
            int i7 = 0;
            if (i6 != 0) {
                i7 = 1;
                if (i6 != 1) {
                    throw AbstractC50864Ofz.A11("Could not convert camera facing to optic: ", i6);
                }
            }
            P3O p3o2 = c51678OxX.A0A;
            QPx qPxA00 = QPx.A00(interfaceC56020RuQA02, mapA0w, i4, i5, true);
            qPxA00.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C53995QlD c53995QlDA01 = A01(c51678OxX);
            QQJ c51795P3a = c51678OxX.A0K;
            if (c51795P3a == null) {
                c51795P3a = new C51795P3a(c51678OxX, 6);
                c51678OxX.A0K = c51795P3a;
            }
            interfaceC56033Ruf.AHl(c53995QlDA01, c51795P3a, p3o2, qPxA00, str, i7, rotation);
            InterfaceC55693Rmu r7x = c51678OxX.A0J;
            if (r7x == null) {
                r7x = new R7X(c51678OxX);
                c51678OxX.A0J = r7x;
            }
            interfaceC56033Ruf.A75(r7x);
        }
    }

    public static void A04(C51678OxX c51678OxX) {
        InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
        InterfaceC55693Rmu r7x = c51678OxX.A0J;
        if (r7x == null) {
            r7x = new R7X(c51678OxX);
            c51678OxX.A0J = r7x;
        }
        interfaceC56033Ruf.CpG(r7x);
        interfaceC56033Ruf.CzB(null);
        InterfaceC55690Rmr interfaceC55690Rmr = c51678OxX.A0F;
        if (interfaceC55690Rmr != null) {
            interfaceC56033Ruf.Coe(interfaceC55690Rmr);
        }
        c51678OxX.A0A = null;
        c51678OxX.A0m = false;
        interfaceC56033Ruf.AOd(new C51795P3a(c51678OxX, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001b A[Catch: RuntimeException -> 0x001f, PHI: r1
      0x001b: PHI (r1v3 android.view.Display) = (r1v2 android.view.Display), (r1v4 android.view.Display) binds: [B:30:0x000f, B:33:0x0019] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x001f, blocks: (B:29:0x000b, B:32:0x0013, B:34:0x001b), top: B:42:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(C51678OxX c51678OxX, C53689QWx c53689QWx) {
        InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
        if (!interfaceC56033Ruf.isConnected() || c53689QWx == null) {
            return;
        }
        int rotation = 0;
        try {
            Display display = c51678OxX.A04;
            TextureView textureView = c51678OxX.A05;
            if (display != null) {
                rotation = display.getRotation();
            } else if (textureView != null) {
                display = textureView.getDisplay();
                c51678OxX.A04 = display;
                if (display != null) {
                }
            }
        } catch (RuntimeException unused) {
        }
        if (c51678OxX.A00 == rotation) {
            A06(c51678OxX, c53689QWx, c51678OxX.A03, c51678OxX.A01);
        } else {
            c51678OxX.A00 = rotation;
            interfaceC56033Ruf.D3O(new C51795P3a(c51678OxX, 5), rotation);
        }
    }

    public static void A06(final C51678OxX c51678OxX, C53689QWx c53689QWx, int i, int i2) {
        C53992Qki c53992QkiA0a;
        if (i <= 0 || i2 <= 0 || (c53992QkiA0a = AbstractC50864Ofz.A0a(c53689QWx.A03)) == null) {
            return;
        }
        final Matrix matrixA0T = AbstractC36435HSq.A0T();
        InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
        if (interfaceC56033Ruf.D7A(matrixA0T, i, i2, c53992QkiA0a.A02, c53992QkiA0a.A01, c51678OxX.A0d)) {
            interfaceC56033Ruf.BTq(matrixA0T, i, i2, c53689QWx.A01);
            if (c51678OxX.A05 == null || A02(c51678OxX).DLo()) {
                return;
            }
            ((P35) c51678OxX.A0k).A00.post(new Runnable() { // from class: X.RQC
                public static final String __redex_internal_original_name = "OpticControllerImpl$$ExternalSyntheticLambda8";

                @Override // java.lang.Runnable
                public final void run() {
                    C51678OxX c51678OxX2 = c51678OxX;
                    Matrix matrix = matrixA0T;
                    TextureView textureView = c51678OxX2.A05;
                    if (textureView != null) {
                        textureView.setTransform(matrix);
                    }
                }
            });
        }
    }

    public static void A07(C51678OxX c51678OxX, String str) {
        Q6E q6e = InterfaceC56158Rwx.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51678OxX).A00;
        InterfaceC56158Rwx interfaceC56158RwxA02 = interfaceC56103Rvt.BVy(q6e) ? InterfaceC56103Rvt.A02(interfaceC56103Rvt, q6e) : null;
        C53995QlD c53995QlDA01 = A01(c51678OxX);
        if (interfaceC56158RwxA02 == null || c53995QlDA01 == null) {
            return;
        }
        Map mapA3s = interfaceC56158RwxA02.A3s();
        C53436QHf c53436QHf = c53995QlDA01.A00;
        if (c53436QHf == null) {
            c53436QHf = new C53436QHf(c53995QlDA01);
            c53995QlDA01.A00 = c53436QHf;
        }
        mapA3s.put("timestamp", String.valueOf(c53436QHf.A00.now()));
        interfaceC56158RwxA02.BfJ(str, "OpticControllerImpl", mapA3s, AbstractC165607oQ.A06(c51678OxX));
        interfaceC56158RwxA02.Cmr(mapA3s);
    }

    @Override // p000X.R5S, p000X.InterfaceC56160Rwz
    public P3F Aur() {
        return L6K.A00;
    }

    @Override // p000X.L6K
    public boolean BXJ() {
        QYE qyeA0B = A0B();
        return qyeA0B != null && AbstractC50864Ofz.A1a(QYE.A0L, qyeA0B);
    }

    @Override // p000X.L6K
    public boolean BXg(int i) {
        QYE qyeA0B = A0B();
        if (qyeA0B == null) {
            return false;
        }
        if (((AbstractC51679OxY) this).A00 == 1) {
            QZf qZfA00 = A00(this);
            if (i != 1) {
                return i == 0;
            }
            View view = qZfA00.A01;
            return view != null && (view.getContext() instanceof Activity);
        }
        List listA13 = AbstractC50863Ofy.A13(QYE.A0y, qyeA0B);
        if (listA13 == null) {
            return false;
        }
        int i2 = 0;
        if (i != 0) {
            i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                }
            }
        }
        return AbstractC50864Ofz.A1Y(i2, listA13);
    }

    @Override // p000X.L6K
    public void Cys(float f) {
        InterfaceC56033Ruf interfaceC56033Ruf;
        if (BXJ()) {
            this.A0P = Float.valueOf(f);
            QYE qyeA0B = A0B();
            if (qyeA0B == null || (interfaceC56033Ruf = this.A0i) == null || !interfaceC56033Ruf.isConnected()) {
                return;
            }
            float fA00 = C18N.A00(qyeA0B.A02(QYE.A03));
            float fA09 = AbstractC50864Ofz.A09(QYE.A0p, qyeA0B) * fA00;
            float fA092 = AbstractC50864Ofz.A09(QYE.A0l, qyeA0B) * fA00;
            if (f < fA09) {
                f = fA09;
            } else if (f > fA092) {
                f = fA092;
            }
            int iA03 = AbstractC50863Ofy.A03(f, fA00);
            C53735QZy c53735QZy = new C53735QZy();
            C53735QZy.A00(AbstractC53883Qhv.A09, c53735QZy, iA03);
            interfaceC56033Ruf.BkU(new P3R(1), c53735QZy.A01());
        }
    }

    @Override // p000X.L6K
    public void Cz7(int i) {
        if (((AbstractC51679OxY) this).A00 == 1) {
            A00(this).A00 = i;
            return;
        }
        C53735QZy c53735QZy = new C53735QZy();
        C53393QFe c53393QFe = AbstractC53883Qhv.A0B;
        int i2 = 0;
        if (i != 0) {
            i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        i2 = 4;
                        if (i != 4) {
                            throw AbstractC50864Ofz.A11("Could not convert flash mode to optic: ", i);
                        }
                    }
                }
            }
        }
        C53735QZy.A00(c53393QFe, c53735QZy, i2);
        this.A0i.BkU(new P3R(1), c53735QZy.A01());
    }

    @Override // p000X.L6K
    public void CzP(View view) {
        A00(this).A01 = view;
    }

    @Override // p000X.L6K
    public void D2K(boolean z) {
        this.A0i.D1F(z);
    }

    @Override // p000X.L6K
    public void D2n(int i) {
        if (!this.A0T) {
            throw AnonymousClass001.A0P("Photo resolution level must be set before initializing the camera.");
        }
        this.A0X = i;
    }

    @Override // p000X.L6K
    public void D3N(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw AnonymousClass001.A0L("Width or height for the preview aspect ratio cannot be <= 0");
        }
        if (this.A0i.isConnected()) {
            return;
        }
        this.A0W = 1920;
        this.A0V = (int) Math.ceil(1920.0f / AbstractC50866Og1.A02(i, i2));
    }

    @Override // p000X.L6K
    public void D3Q(InterfaceC55626Rlo interfaceC55626Rlo) {
        if (!this.A0T && this.A0S) {
            InterfaceC56033Ruf interfaceC56033Ruf = this.A0i;
            if (interfaceC56033Ruf.isConnected()) {
                if (interfaceC55626Rlo != null) {
                    InterfaceC55692Rmt r7u = this.A0I;
                    if (r7u == null) {
                        r7u = new R7U(this);
                        this.A0I = r7u;
                    }
                    interfaceC56033Ruf.A74(r7u);
                } else if (this.A06 != null) {
                    InterfaceC55692Rmt r7u2 = this.A0I;
                    if (r7u2 == null) {
                        r7u2 = new R7U(this);
                        this.A0I = r7u2;
                    }
                    interfaceC56033Ruf.CpF(r7u2);
                }
            }
        }
        this.A06 = interfaceC55626Rlo;
    }

    @Override // p000X.L6K
    public void D6Q(int i) {
        if (!this.A0T) {
            throw AnonymousClass001.A0P("Video resolution level must be set before initializing the camera.");
        }
        this.A0Y = i;
    }

    @Override // p000X.L6K
    public void DER() {
        if (this.A0T || !this.A0S) {
            return;
        }
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0i;
        if (interfaceC56033Ruf.Bbh()) {
            SystemClock.elapsedRealtime();
            SystemClock.elapsedRealtime();
            QZf qZfA00 = A00(this);
            qZfA00.A00 = 0;
            if (qZfA00.A02) {
                qZfA00.A00();
            }
            QQJ c51795P3a = this.A0L;
            if (c51795P3a == null) {
                c51795P3a = new C51795P3a(this, 7);
                this.A0L = c51795P3a;
            }
            interfaceC56033Ruf.DEQ(c51795P3a);
        }
    }

    @Override // p000X.L6K
    public void enable(boolean z) {
        if (this.A0S != z) {
            this.A0S = z;
            if (this.A0T) {
                return;
            }
            if (z) {
                A03(this);
            } else {
                A04(this);
            }
        }
    }
}
