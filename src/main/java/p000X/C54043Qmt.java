package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qmt */
/* loaded from: classes10.dex */
public final class C54043Qmt {
    public int A00;
    public OrientationEventListener A01;
    public InterfaceC55690Rmr A03;
    public InterfaceC55691Rms A04;
    public PfD A05;
    public PfD A06;
    public InterfaceC56101Rvr A07;
    public InterfaceC55913RsF A08;
    public C53689QWx A09;
    public InterfaceC55866RrK A0A;
    public QN5 A0B;
    public C54043Qmt A0C;
    public String A0D;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0J;
    public final EnumC52151Pdb A0M;
    public final C8F9 A0N;
    public final InterfaceC56033Ruf A0O;
    public final InterfaceC56017RuN A0P;
    public final C53974QkB A0Q;
    public final Q6O A0R;
    public final QWR A0S;
    public final boolean A0T;
    public final PackageManager A0U;
    public C53995QlD A02 = null;
    public int A0L = 0;
    public boolean A0E = false;
    public int A0K = -1;
    public boolean A0I = true;
    public final QQJ A0V = new C51795P3a(this, 20);

    public C54043Qmt(Context context, EnumC52151Pdb enumC52151Pdb, PfD pfD, PfD pfD2, InterfaceC56017RuN interfaceC56017RuN, Q6O q6o, QWR qwr, String str, int i, boolean z, boolean z2) {
        C53974QkB c53974QkB = null;
        this.A0D = str;
        this.A05 = pfD == null ? PfD.HIGH : pfD;
        this.A06 = pfD2 == null ? PfD.HIGH : pfD2;
        this.A0T = z2;
        this.A0P = interfaceC56017RuN;
        interfaceC56017RuN.Cx9(this);
        this.A0R = q6o;
        this.A0H = true;
        this.A0U = context.getApplicationContext().getPackageManager();
        if (enumC52151Pdb != null) {
            this.A0M = enumC52151Pdb;
        } else {
            this.A0M = AbstractC205059o7.A00(context, false) ? EnumC52151Pdb.CAMERA2 : EnumC52151Pdb.CAMERA1;
        }
        A08(i);
        EnumC52151Pdb enumC52151Pdb2 = this.A0M;
        R8F r8fA00 = !z2 ? Q6K.A00(context, null, enumC52151Pdb2, false) : Q6K.A00(context, null, enumC52151Pdb2, true);
        this.A0O = r8fA00;
        this.A0G = z;
        r8fA00.D1F(z);
        this.A0N = AbstractC50863Ofy.A0U();
        this.A0S = qwr;
        if (!z2) {
            String str2 = this.A0D;
            c53974QkB = new C53974QkB();
            c53974QkB.A03 = AbstractC50863Ofy.A0U();
            c53974QkB.A02 = new R7Y(c53974QkB);
            c53974QkB.A01 = new R7Z(c53974QkB);
            c53974QkB.A04 = AbstractC50863Ofy.A0U();
            c53974QkB.A0A = new QMc(c53974QkB);
            c53974QkB.A09 = this;
            c53974QkB.A0B = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A0Q = c53974QkB;
        this.A03 = new InterfaceC55690Rmr() { // from class: X.R7N
            @Override // p000X.InterfaceC55690Rmr
            public final void C3I(C55177Rbq c55177Rbq) {
                List list = this.A00.A0N.A00;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((InterfaceC55954RtA) list.get(i2)).BxZ(c55177Rbq);
                }
            }
        };
    }

    public static InterfaceC56101Rvr A00(C54043Qmt c54043Qmt) {
        InterfaceC56101Rvr interfaceC56101Rvr = c54043Qmt.A07;
        if (interfaceC56101Rvr != null) {
            return interfaceC56101Rvr;
        }
        Map map = C54488R7v.A01;
        PfD pfD = c54043Qmt.A05;
        if (pfD == null) {
            pfD = PfD.HIGH;
        }
        PfD pfD2 = c54043Qmt.A06;
        if (pfD2 == null) {
            pfD2 = PfD.HIGH;
        }
        InterfaceC55913RsF c54490R7x = c54043Qmt.A08;
        if (c54490R7x == null) {
            c54490R7x = new C54490R7x();
        }
        return new C54488R7v(pfD, pfD2, new C54486R7t(), c54490R7x, false, false, false);
    }

    public static void A01(C53689QWx c53689QWx, C54043Qmt c54043Qmt, int i, int i2) {
        AbstractC53883Qhv abstractC53883Qhv = c53689QWx.A03;
        C53992Qki c53992QkiA0a = AbstractC50864Ofz.A0a(abstractC53883Qhv);
        if (c53992QkiA0a == null) {
            throw AbstractC10760Rg.A06("Cannot get preview size, maybe camera was never initialised.\n characteristics.settings=\n", (String) abstractC53883Qhv.A05(AbstractC53883Qhv.A0v));
        }
        int i3 = c53992QkiA0a.A02;
        int i4 = c53992QkiA0a.A01;
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        InterfaceC56033Ruf interfaceC56033Ruf = c54043Qmt.A0O;
        if (!interfaceC56033Ruf.D7A(matrixA0T, i, i2, i3, i4, true)) {
            throw AnonymousClass001.A0T("CameraService doesn't support setting up preview matrix.");
        }
        InterfaceC56017RuN interfaceC56017RuN = c54043Qmt.A0P;
        interfaceC56017RuN.D5j(matrixA0T);
        interfaceC56033Ruf.BTq(matrixA0T, interfaceC56017RuN.getWidth(), interfaceC56017RuN.getHeight(), c53689QWx.A01);
        c54043Qmt.A0F = true;
    }

    public static void A02(C54043Qmt c54043Qmt) {
        Context context = c54043Qmt.A0P.getContext();
        if ((context instanceof Activity) && c54043Qmt.A0J) {
            ((Activity) context).setRequestedOrientation(c54043Qmt.A00);
            c54043Qmt.A0J = false;
        }
    }

    public static void A03(C54043Qmt c54043Qmt, Object obj) {
        obj.hashCode();
        c54043Qmt.A0N.A02(obj);
    }

    public static boolean A04(C54043Qmt c54043Qmt) {
        C53974QkB c53974QkB;
        return (c54043Qmt.A0T || (c53974QkB = c54043Qmt.A0Q) == null || !c53974QkB.A0E) ? false : true;
    }

    public void A05() {
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0O;
        InterfaceC56017RuN interfaceC56017RuN = this.A0P;
        interfaceC56033Ruf.ClZ(interfaceC56017RuN.BNo(), "initialise");
        String str = this.A0D;
        int i = this.A0L;
        InterfaceC56101Rvr interfaceC56101RvrA00 = A00(this);
        int width = interfaceC56017RuN.getWidth();
        int height = interfaceC56017RuN.getHeight();
        InterfaceC56020RuQ interfaceC56020RuQA00 = QWR.A00(this);
        boolean z = this.A0I;
        boolean z2 = this.A0E;
        QPx qPxA00 = QPx.A00(interfaceC56020RuQA00, null, width, height, z);
        qPxA00.A04 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int rotation = 0;
        try {
            WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(interfaceC56017RuN.getContext());
            if (windowManagerA0X != null) {
                rotation = windowManagerA0X.getDefaultDisplay().getRotation();
            }
        } catch (RuntimeException unused) {
        }
        interfaceC56033Ruf.AHl(this.A02, this.A0V, interfaceC56101RvrA00, qPxA00, str, i, rotation);
    }

    public void A06() {
        this.A0H = true;
        C53974QkB c53974QkB = this.A0Q;
        if (c53974QkB == null || !c53974QkB.A0E) {
            A0E(null, "onPause");
        } else if (c53974QkB.A08 != null) {
            AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Pausing");
            C53974QkB.A01(new C51795P3a(c53974QkB, 23), c53974QkB, "onPauseConcurrentFrontBack");
        }
    }

    public void A07() {
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0O;
        if (interfaceC56033Ruf.isConnected()) {
            int rotation = 0;
            try {
                WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(this.A0P.getContext());
                if (windowManagerA0X != null) {
                    rotation = windowManagerA0X.getDefaultDisplay().getRotation();
                }
            } catch (RuntimeException unused) {
            }
            C53689QWx c53689QWx = this.A09;
            if (this.A0K == rotation) {
                if (c53689QWx == null || c53689QWx.A03.A05(AbstractC53883Qhv.A0r) == null) {
                    return;
                }
                InterfaceC56017RuN interfaceC56017RuN = this.A0P;
                A01(c53689QWx, this, interfaceC56017RuN.getWidth(), interfaceC56017RuN.getHeight());
                return;
            }
            this.A0K = rotation;
            this.A0F = false;
            A00(this).AWK(InterfaceC56101Rvr.A0a);
            interfaceC56033Ruf.D3O(new C51795P3a(this, 21), this.A0K);
        }
    }

    public void A08(int i) {
        this.A0L = i;
        AbstractC54007Qlg.A01("CameraViewController", AbstractC10760Rg.A0V("Initial camera facing set to: ", i));
    }

    public void A09(QQJ qqj) {
        if (!A04(this)) {
            C53911QiT.A00().A04 = SystemClock.elapsedRealtime();
            this.A0O.DEQ(new P3T(qqj, this, 16));
            return;
        }
        C53974QkB c53974QkB = this.A0Q;
        C06D.A02(c53974QkB);
        P3T p3t = new P3T(qqj, this, 15);
        if (c53974QkB.A08 == null) {
            throw AnonymousClass001.A0P("Can't switch cameras, auxiliary camera controller not created");
        }
        AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Switching cameras");
        boolean zA1O = AnonymousClass001.A1O(c53974QkB.A00);
        View viewBNo = c53974QkB.A08.A0P.BNo();
        c53974QkB.A0E = true;
        C53974QkB.A01(new P3W(viewBNo, p3t, c53974QkB, zA1O ? 1 : 0), c53974QkB, "start");
    }

    public void A0A(InterfaceC55913RsF interfaceC55913RsF) {
        C54043Qmt c54043Qmt;
        this.A08 = interfaceC55913RsF;
        if (this.A0T || (c54043Qmt = this.A0C) == null) {
            return;
        }
        c54043Qmt.A0A(interfaceC55913RsF);
    }

    public void A0B(InterfaceC55914RsG interfaceC55914RsG, C53719QZa c53719QZa) {
        C52378PmG c52378PmG = C53719QZa.A08;
        InterfaceC56017RuN interfaceC56017RuN = this.A0P;
        c53719QZa.A01(c52378PmG, new Rect(0, 0, interfaceC56017RuN.getWidth(), interfaceC56017RuN.getHeight()));
        R89 r89 = new R89(interfaceC55914RsG, c53719QZa, this);
        if (!A04(this)) {
            this.A0O.DEf(r89, c53719QZa);
            return;
        }
        C53974QkB c53974QkB = this.A0Q;
        C06D.A02(c53974QkB);
        if (c53974QkB.A08 == null) {
            throw AnonymousClass001.A0P("Can't take a concurrent photo, not in concurrent front-back mode.");
        }
        R8A r8a = new R8A(r89, c53974QkB);
        c53974QkB.A09.A0O.DEf(r8a, c53719QZa);
        boolean zA02 = AbstractC58553TNs.A02(AbstractC58512TKh.A02);
        C54043Qmt c54043Qmt = c53974QkB.A08;
        if (!zA02) {
            c54043Qmt.A0B(r8a, c53719QZa);
            return;
        }
        Bitmap bitmapB71 = c54043Qmt.A0P.B71();
        if (bitmapB71 != null) {
            int width = bitmapB71.getWidth();
            int height = bitmapB71.getHeight();
            C53731QZu c53731QZu = new C53731QZu(new Rect(0, 0, width, height), new Rect(0, 0, width, height), 0, c53974QkB.A08.A0O.Ada());
            c53731QZu.A01(C53732QZv.A0h, c53719QZa.A00(c52378PmG));
            c53731QZu.A01(C53732QZv.A0Z, bitmapB71);
            C53732QZv c53732QZv = new C53732QZv(c53731QZu);
            r8a.CJu(c53732QZv);
            r8a.CaR(c53732QZv);
        }
    }

    public void A0C(boolean z) {
        C53974QkB c53974QkB;
        this.A0H = false;
        if (!z || (c53974QkB = this.A0Q) == null || !c53974QkB.A0E) {
            C53958Qju.A00(new Runnable() { // from class: X.RNC
                public static final String __redex_internal_original_name = "CameraViewController$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    C54043Qmt c54043Qmt = this.A00;
                    if (c54043Qmt.A0P.BVY()) {
                        c54043Qmt.A05();
                    }
                }
            });
            return;
        }
        if (c53974QkB.A08 != null) {
            InterfaceC56033Ruf interfaceC56033Ruf = c53974QkB.A09.A0O;
            interfaceC56033Ruf.A75(c53974QkB.A02);
            c53974QkB.A08.A0O.A75(c53974QkB.A01);
            QMc qMc = c53974QkB.A0A;
            interfaceC56033Ruf.A76(qMc);
            c53974QkB.A08.A0O.A76(qMc);
            AbstractC54007Qlg.A01("ConcurrentFrontBackController", "Resuming concurrent front-back camera");
            int i = c53974QkB.A00;
            View viewBNo = c53974QkB.A08.A0P.BNo();
            C51795P3a c51795P3a = new C51795P3a(c53974QkB, 24);
            c53974QkB.A0E = true;
            C53974QkB.A01(new P3W(viewBNo, c51795P3a, c53974QkB, i), c53974QkB, "start");
        }
    }

    public void A0D(boolean z) {
        InterfaceC55866RrK interfaceC55866RrK = this.A0A;
        if (interfaceC55866RrK != null) {
            this.A0B = null;
            this.A0A = null;
            this.A0O.DDS(new P3T(interfaceC55866RrK, this, 13), z);
        }
    }

    public boolean A0E(QQJ qqj, String str) {
        OrientationEventListener orientationEventListener = this.A01;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        InterfaceC55690Rmr interfaceC55690Rmr = this.A03;
        if (interfaceC55690Rmr != null) {
            this.A0O.Coe(interfaceC55690Rmr);
        }
        InterfaceC56033Ruf interfaceC56033Ruf = this.A0O;
        interfaceC56033Ruf.ClZ(this.A0P.BNo(), str);
        return interfaceC56033Ruf.AOd(new P3T(qqj, this, 14));
    }
}
