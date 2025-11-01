package p000X;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.SparseArray;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.Iterator;

/* renamed from: X.8yP */
/* loaded from: classes5.dex */
public final class C190688yP {
    public int A00;
    public int A02;
    public A17 A05;
    public InterfaceC22222Ahz A06;
    public InterfaceC22256Aic A08;
    public C8DF A09;
    public boolean A0A;
    public boolean A0B;
    public final C174348Cb A0C;
    public final InterfaceC22160Ago A0D;
    public final A17 A0E;
    public final C8DV A0G;
    public final C174588Dc A0I;
    public final C174598Dd A0J;
    public final C8DU A0K;
    public final float[] A0H = new float[16];
    public int A03 = 0;
    public int A01 = 0;
    public RectF A04 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public C9Y1 A07 = C9Y1.DISABLE;
    public final C9xR A0F = new C9xR();

    public C190688yP(C174348Cb c174348Cb, C174588Dc c174588Dc, C174598Dd c174598Dd, C8DU c8du, C8DV c8dv, InterfaceC22256Aic interfaceC22256Aic) {
        this.A0C = c174348Cb;
        this.A08 = interfaceC22256Aic;
        this.A0I = c174588Dc;
        this.A0J = c174598Dd;
        this.A0K = c8du;
        this.A0G = c8dv;
        this.A02 = interfaceC22256Aic.AtR();
        this.A00 = interfaceC22256Aic.AtG();
        this.A0B = c174348Cb.A01.BXU(77);
        C21129A9l c21129A9l = new C21129A9l(this);
        this.A0D = c21129A9l;
        this.A0E = new A17(c21129A9l);
    }

    public static void A00(C190688yP c190688yP) {
        int i;
        float[] fArr = c190688yP.A0H;
        int iBBH = c190688yP.A08.BBH(c190688yP.A03);
        int i2 = c190688yP.A01;
        if (i2 == 1) {
            i = 90;
        } else if (i2 != 2) {
            i = 270;
            if (i2 != 3) {
                i = 0;
            }
        } else {
            i = 180;
        }
        Matrix.setIdentityM(fArr, 0);
        AbstractC53948Qjf.A03(fArr, (360 - (iBBH + i)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
        AbstractC53948Qjf.A02(fArr);
        AbstractC53948Qjf.A00(c190688yP.A04, fArr);
        AbstractC53948Qjf.A02(fArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C190688yP c190688yP, int i, int i2) {
        boolean z;
        C9xR c9xR = c190688yP.A0F;
        synchronized (c9xR) {
            if (i > 0) {
                z = i2 > 0;
            }
            AnonymousClass066.A06(z, "Non zero width and height required");
            if (i == c9xR.A02 && i2 == c9xR.A00) {
                return;
            }
            c9xR.A00();
            c9xR.A02 = i;
            c9xR.A00 = i2;
            c9xR.A01 = 0;
            C8DR c8dr = c190688yP.A0K.A00;
            if (c190688yP == c8dr.A07) {
                c8dr.A0J.A03(i, i2);
                C8DR.A08(c8dr, c8dr.A07);
            }
        }
    }

    public static final void A02(float[] fArr, int i, int i2, int i3, int i4) {
        float f;
        if (i == 0 || i2 == 0) {
            throw AnonymousClass001.A0L("Input Widths and Heights cannot be 0 for calculating crop rect");
        }
        if (i3 == 0 || i4 == 0) {
            throw AnonymousClass001.A0L("Output Widths and Heights cannot be 0 for calculating crop rect");
        }
        float f2 = i3;
        float f3 = i4;
        float f4 = f2 / f3;
        float f5 = i / i2;
        float f6 = 0.0f;
        if (f4 < f5) {
            float f7 = f5 * 1.0f;
            f6 = (((f7 - (f4 * 1.0f)) / 2.0f) / f7) * f2;
            f = 0.0f;
        } else {
            float f8 = 1.0f / f5;
            f = (((f8 - (1.0f / f4)) / 2.0f) / f8) * f3;
        }
        RectF rectF = new RectF(f6, f, f2 - f6, f3 - f);
        AbstractC53948Qjf.A00(new RectF(rectF.left / f2, rectF.top / f3, rectF.right / f2, rectF.bottom / f3), fArr);
    }

    public void A03() {
        InterfaceC22256Aic interfaceC22256Aic = this.A08;
        if (interfaceC22256Aic != null) {
            interfaceC22256Aic.destroy();
            this.A08 = null;
        }
        this.A0F.A00();
        this.A0A = false;
    }

    public void A04() {
        int i;
        if (this.A0C.A01.BXU(77)) {
            C174378Ce c174378CeA04 = this.A0G.A04(this.A08.BAg(), this.A02, this.A00);
            int i2 = c174378CeA04.A01;
            if (i2 == 0 || (i = c174378CeA04.A00) == 0) {
                return;
            }
            A01(this, i2, i);
        }
    }

    public void A05(C8DP c8dp, InterfaceC22161Agp interfaceC22161Agp, int i) {
        if (this.A0A) {
            return;
        }
        this.A08.BTK(interfaceC22161Agp);
        if (!this.A0C.A01.BXU(77) && this.A08.AtR() > 0 && this.A08.AtG() > 0) {
            A01(this, this.A08.AtR(), this.A08.AtG());
        }
        Matrix.setIdentityM(this.A0H, 0);
        this.A03 = i;
        A00(this);
        InterfaceC22222Ahz interfaceC22222Ahz = this.A06;
        if (interfaceC22222Ahz != null) {
            interfaceC22222Ahz.DBc(c8dp);
        }
        this.A0A = true;
        AbstractC56314S0i.A02("RenderManager::initInput", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(C190688yP c190688yP) {
        C9Y1 c9y1;
        C174588Dc c174588Dc;
        boolean z;
        C174588Dc c174588Dc2;
        if (this.A09 == null || (c9y1 = this.A07) == C9Y1.DISABLE) {
            return;
        }
        if (c9y1 != C9Y1.CAPTURE) {
            if (c9y1 == C9Y1.ENABLE) {
                c174588Dc = this.A0I;
                int iAtR = this.A08.AtR();
                int iAtG = this.A08.AtG();
                for (InterfaceC22239AiJ interfaceC22239AiJ : c174588Dc.A02) {
                    interfaceC22239AiJ.Czu(false);
                    interfaceC22239AiJ.D4j(iAtR, iAtG);
                }
                float[] fArr = c174588Dc.A04;
                Matrix.setIdentityM(fArr, 0);
                Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
                z = true;
            }
            c174588Dc2 = this.A0I;
            C8DF c8df = this.A09;
            QPw qPwA00 = c8df.A00();
            float[] fArr2 = c8df.A04;
            InterfaceC22256Aic interfaceC22256Aic = this.A08;
            boolean zCq8 = interfaceC22256Aic.Cq8();
            long jB6v = interfaceC22256Aic.B6v();
            if (c174588Dc2.A00) {
                return;
            }
            for (InterfaceC22239AiJ interfaceC22239AiJ2 : c174588Dc2.A02) {
                if (interfaceC22239AiJ2.BRn()) {
                    C8DF c8df2 = c174588Dc2.A01;
                    c8df2.A01(qPwA00, fArr2, c174588Dc2.A05, c174588Dc2.A04, jB6v);
                    if (interfaceC22239AiJ2.CjD(c8df2, zCq8)) {
                        boolean z2 = interfaceC22239AiJ2.BRn();
                        AbstractC56314S0i.A02(AbstractC10760Rg.A0Z("FrameProcessorHelper::processFrames - ", interfaceC22239AiJ2.ApW().name()), new Object[0]);
                        if (z2) {
                            interfaceC22239AiJ2.Cv1();
                        }
                    }
                }
            }
            return;
        }
        float[] fArr3 = new float[16];
        c190688yP.A08.BKs(fArr3);
        c174588Dc = this.A0I;
        int iB7D = c190688yP.A08.B7D();
        int iB73 = c190688yP.A08.B73();
        Iterator it = c174588Dc.A02.iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC22239AiJ interfaceC22239AiJ3 = (InterfaceC22239AiJ) it.next();
            interfaceC22239AiJ3.Czu(true);
            interfaceC22239AiJ3.D4j(iB7D, iB73);
        }
        Matrix.invertM(c174588Dc.A05, 0, fArr3, 0);
        Matrix.setIdentityM(c174588Dc.A04, 0);
        c174588Dc.A00 = z;
        c174588Dc2 = this.A0I;
        C8DF c8df3 = this.A09;
        QPw qPwA002 = c8df3.A00();
        float[] fArr22 = c8df3.A04;
        InterfaceC22256Aic interfaceC22256Aic2 = this.A08;
        boolean zCq82 = interfaceC22256Aic2.Cq8();
        long jB6v2 = interfaceC22256Aic2.B6v();
        if (c174588Dc2.A00) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0049 A[PHI: r10
      0x0049: PHI (r10v1 X.Pdz) = (r10v0 X.Pdz), (r10v3 X.Pdz) binds: [B:53:0x002a, B:55:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float[] A07(EnumC52169Pdz enumC52169Pdz, int i, int i2, int i3, boolean z) {
        A17 a17;
        int iHashCode;
        if (AbstractC190708yR.A00(this.A0G.A02) && z) {
            a17 = this.A05;
            if (a17 == null) {
                a17 = new A17(new C21130A9m(this));
                this.A05 = a17;
            }
        } else {
            a17 = this.A0E;
        }
        A17.A00(a17);
        if (a17.A01 != z) {
            a17.A04.clear();
            a17.A01 = z;
        }
        if (enumC52169Pdz == null) {
            enumC52169Pdz = a17.A00.AjI();
            iHashCode = enumC52169Pdz != null ? enumC52169Pdz.hashCode() + 31 : 1;
        }
        int i4 = (((((iHashCode * 31) + i) * 31) + i2) * 31) + i3;
        SparseArray sparseArray = a17.A04;
        float[] fArr = (float[]) sparseArray.get(i4);
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        boolean z2 = false;
        Matrix.setIdentityM(fArr2, 0);
        if ((i3 & 4) == 4) {
            AbstractC53948Qjf.A03(fArr2, 90.0f);
            z2 = true;
        }
        if ((i3 & 8) == 8) {
            AbstractC53948Qjf.A03(fArr2, 180.0f);
        }
        if ((i3 & 16) == 16) {
            AbstractC53948Qjf.A03(fArr2, 270.0f);
            z2 = true;
        }
        if ((i3 & 1) == 1) {
            AbstractC53948Qjf.A02(fArr2);
        }
        if ((i3 & 2) == 2) {
            AbstractC53948Qjf.A01(fArr2);
        }
        if (enumC52169Pdz == EnumC52169Pdz.A02) {
            InterfaceC22160Ago interfaceC22160Ago = a17.A00;
            int iAh3 = interfaceC22160Ago.Ah3();
            int iAh1 = interfaceC22160Ago.Ah1();
            if (z2) {
                A02(fArr2, i2, i, iAh3, iAh1);
            } else {
                A02(fArr2, iAh3, iAh1, i, i2);
            }
        }
        sparseArray.put(i4, fArr2);
        return fArr2;
    }
}
