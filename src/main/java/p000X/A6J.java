package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.Matrix;
import android.os.Handler;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A6J {
    public int A00;
    public int A01;
    public Context A02;
    public Handler A03;
    public Handler A04;
    public InterfaceC22297AjK A05;
    public C53568QOk A06;
    public InterfaceC22263Aij A07;
    public C207249sY A08;
    public C207249sY A09;
    public InterfaceC22158Agm A0A;
    public EnumC174368Cd A0B;
    public C208129uN A0C;
    public C21277AFg A0D;
    public C200899g2 A0E;
    public C208499vR A0F;
    public C21672AVs A0G;
    public A9W A0H;
    public C174378Ce A0I;
    public C174378Ce A0J;
    public C174348Cb A0K;
    public InterfaceC21932Acr A0L;
    public InterfaceC22195AhT A0M;
    public InterfaceC22256Aic A0N;
    public C190628yJ A0O;
    public C21132A9o A0P;
    public InterfaceC55907Rs9 A0Q;
    public InterfaceC56158Rwx A0R;
    public R85 A0S;
    public InterfaceC56056Rv4 A0T;
    public Boolean A0U;
    public Integer A0V;
    public HashMap A0W;
    public CountDownLatch A0X;
    public AtomicBoolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public volatile SurfaceTexture A0c;
    public volatile QPw A0d;
    public volatile boolean A0e;
    public volatile boolean A0f;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.A6J) */
    public static synchronized void A00(SurfaceTexture surfaceTexture, A6J a6j, QPw qPw) {
        synchronized (a6j) {
            a6j.A0c = surfaceTexture;
            a6j.A0d = qPw;
            if (a6j.A07 != null && (a6j.A0d != null || a6j.A0c != null)) {
                if (a6j.A0f) {
                    Boolean bool = a6j.A0U;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    a6j.A0U = null;
                    A06(a6j, zBooleanValue);
                } else if (a6j.A0e) {
                    A05(a6j);
                }
            }
        }
    }

    public static void A01(A6J a6j) {
        InterfaceC22263Aij interfaceC22263Aij;
        if ((a6j.A0a || !A07(a6j)) && (interfaceC22263Aij = a6j.A07) != null) {
            interfaceC22263Aij.A61(a6j.A0H);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(A6J a6j) {
        InterfaceC22263Aij interfaceC22263Aij;
        InterfaceC21932Acr interfaceC21932Acr;
        float f;
        float f2;
        if (a6j.A0I == null || (interfaceC22263Aij = a6j.A07) == null || !interfaceC22263Aij.isOpen() || (interfaceC21932Acr = a6j.A0L) == null) {
            return;
        }
        boolean zA0B = a6j.A0B();
        C174378Ce c174378Ce = a6j.A0I;
        float f3 = zA0B ? c174378Ce.A01 : c174378Ce.A00;
        C53568QOk c53568QOk = a6j.A06;
        if (c53568QOk != null) {
            f = c53568QOk.A00;
            if (f <= 0.0f) {
                f = 1.0f;
            }
        }
        int i = (int) (f3 * f);
        boolean zA0B2 = a6j.A0B();
        C174378Ce c174378Ce2 = a6j.A0I;
        float f4 = zA0B2 ? c174378Ce2.A00 : c174378Ce2.A01;
        C53568QOk c53568QOk2 = a6j.A06;
        if (c53568QOk2 != null) {
            f2 = c53568QOk2.A00;
            if (f2 <= 0.0f) {
                f2 = 1.0f;
            }
        }
        interfaceC21932Acr.D3g(new QKB(i, (int) (f4 * f2), c174378Ce2.A01, c174378Ce2.A00));
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.A6J) */
    public static synchronized void A03(A6J a6j) {
        synchronized (a6j) {
            try {
                a6j.A0X.await(2500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
            InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
            if (interfaceC22263Aij != null && interfaceC22263Aij.BaF()) {
                a6j.A07.close();
            }
            InterfaceC22263Aij interfaceC22263Aij2 = a6j.A07;
            if (interfaceC22263Aij2 != null) {
                interfaceC22263Aij2.Coj(a6j.A0H);
            }
            a6j.A0c = null;
            a6j.A0d = null;
            a6j.A0f = false;
            a6j.A0e = false;
            a6j.A0Y.set(false);
            a6j.A0U = null;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.A6J) */
    public static synchronized void A04(A6J a6j) {
        synchronized (a6j) {
            a6j.A0U = null;
            a6j.A03.post(new APA(a6j));
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r7v0 X.A6J) */
    public static synchronized void A05(A6J a6j) {
        InterfaceC22263Aij interfaceC22263Aij;
        synchronized (a6j) {
            if ((a6j.A0d != null || a6j.A0c != null) && a6j.A0C != null && (interfaceC22263Aij = a6j.A07) != null && !interfaceC22263Aij.isOpen()) {
                AtomicBoolean atomicBoolean = a6j.A0Y;
                if (atomicBoolean.compareAndSet(false, true)) {
                    a6j.A0e = false;
                    a6j.A0X = new CountDownLatch(1);
                    try {
                        a6j.A0G.A00(a6j.A06);
                        C208129uN c208129uN = a6j.A0C;
                        if (c208129uN.A08 == null) {
                            SurfaceTexture surfaceTexture = a6j.A0c;
                            C174378Ce c174378Ce = a6j.A0J;
                            c208129uN.A08 = new C207269sa(surfaceTexture, c174378Ce.A01, c174378Ce.A00);
                        }
                        InterfaceC22263Aij interfaceC22263Aij2 = a6j.A07;
                        interfaceC22263Aij2.Cyq(new A9I(a6j));
                        interfaceC22263Aij2.CwZ(a6j.A05);
                        interfaceC22263Aij2.D3M(a6j.A0F);
                        interfaceC22263Aij2.CfK(a6j.A06, new C193649Bw(a6j), a6j.A0C);
                    } catch (Exception e) {
                        a6j.A0X.countDown();
                        atomicBoolean.set(false);
                        if (a6j.A0A != null) {
                            a6j.A04.post(new ARK(a6j, e));
                        }
                    }
                }
            }
        }
    }

    public static void A06(A6J a6j, boolean z) {
        a6j.A0U = null;
        InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            return;
        }
        if (a6j.A0I == null) {
            throw AnonymousClass001.A0P("Camera preview size not setup.");
        }
        if (a6j.A0C == null) {
            throw AnonymousClass001.A0P("Camera settings not setup.");
        }
        AtomicBoolean atomicBoolean = a6j.A0Y;
        if (atomicBoolean.compareAndSet(false, true)) {
            a6j.A0X = new CountDownLatch(1);
            try {
                if (a6j.A0C.A08 == null && a6j.A0d == null && a6j.A0c == null) {
                    a6j.A0X.countDown();
                    InterfaceC22158Agm interfaceC22158Agm = a6j.A0A;
                    if (interfaceC22158Agm != null) {
                        interfaceC22158Agm.C9y();
                        return;
                    }
                    return;
                }
                C208129uN c208129uN = a6j.A0C;
                if (c208129uN.A08 == null) {
                    SurfaceTexture surfaceTexture = a6j.A0c;
                    C174378Ce c174378Ce = a6j.A0I;
                    c208129uN.A08 = new C207269sa(surfaceTexture, c174378Ce.A01, c174378Ce.A00);
                }
                C208129uN c208129uN2 = a6j.A0C;
                a6j.A01 = c208129uN2.A05;
                a6j.A07.Cx7(c208129uN2);
                a6j.A0G.A00(a6j.A06);
                A02(a6j);
                A01(a6j);
                InterfaceC22256Aic interfaceC22256Aic = a6j.A0N;
                if (interfaceC22256Aic != null) {
                    C200899g2 c200899g2 = a6j.A0E;
                    boolean zCq8 = interfaceC22256Aic.Cq8();
                    AHG ahg = new AHG();
                    ahg.A00 = zCq8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c200899g2.A00(ahg);
                }
                InterfaceC22256Aic interfaceC22256Aic2 = a6j.A0N;
                if (interfaceC22256Aic2 != null) {
                    a6j.A0E.A00(new AHR(interfaceC22256Aic2.B7D(), a6j.A0N.B73()));
                }
                a6j.A0E.A00(new AHQ(a6j.A0B.ordinal() != 1 ? C0RG.A00 : C0RG.A01));
                AHS ahsA08 = a6j.A08();
                if (ahsA08 != null) {
                    a6j.A0E.A00(ahsA08);
                }
                a6j.A07.DCZ(a6j.A06, new C193649Bw(a6j), z);
            } catch (Exception e) {
                a6j.A0X.countDown();
                atomicBoolean.set(false);
                if (a6j.A0A != null) {
                    a6j.A04.post(new ARJ(a6j, e));
                }
            }
        }
    }

    public static boolean A07(A6J a6j) {
        return (a6j.A0V == C0RG.A01 && a6j.A0K.A01.BXU(90)) || a6j.A0K.A01.BXU(88);
    }

    public AHS A08() {
        try {
            InterfaceC22263Aij interfaceC22263Aij = this.A07;
            if (interfaceC22263Aij != null) {
                return new AHS(this.A01, interfaceC22263Aij.BD3());
            }
        } catch (NullPointerException e) {
            if (this.A07 == null) {
                C18960nH.A05(A6J.class, "Camera device is null", e);
            }
        }
        return null;
    }

    public void A09(C53568QOk c53568QOk) {
        InterfaceC22263Aij interfaceC22263Aij = this.A07;
        if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen()) {
            return;
        }
        if (c53568QOk.A0A != null) {
            this.A0G.A00(c53568QOk);
        }
        this.A07.BkQ(c53568QOk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.A9o] */
    public synchronized void A0A(InterfaceC22263Aij interfaceC22263Aij, C208129uN c208129uN, C174378Ce c174378Ce) {
        C190628yJ c190628yJ;
        C174378Ce c174378Ce2 = c174378Ce;
        synchronized (this) {
            this.A0f = false;
            this.A0e = false;
            this.A0Y.set(false);
            C208129uN c208129uN2 = null;
            this.A0A = null;
            this.A06 = null;
            this.A0U = null;
            if (c208129uN != null) {
                c208129uN2 = new C208129uN();
                c208129uN2.A01 = c208129uN.A01;
                c208129uN2.A00 = c208129uN.A00;
                c208129uN2.A07 = c208129uN.A07;
                c208129uN2.A06 = c208129uN.A06;
                c208129uN2.A05 = c208129uN.A05;
                c208129uN2.A04 = c208129uN.A04;
                c208129uN2.A03 = c208129uN.A03;
                c208129uN2.A02 = c208129uN.A02;
                c208129uN2.A08 = c208129uN.A08;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            this.A0C = c208129uN2;
            this.A07 = interfaceC22263Aij;
            this.A0B = interfaceC22263Aij.Adb();
            C208129uN c208129uN3 = this.A0C;
            if (c208129uN3 != null) {
                this.A07.Cx7(c208129uN3);
            }
            InterfaceC22263Aij interfaceC22263Aij2 = this.A07;
            if (interfaceC22263Aij2 != null && this.A0V != interfaceC22263Aij2.AdU() && this.A0Q != null) {
                Integer numAdU = this.A07.AdU();
                this.A0V = numAdU;
                if (numAdU == C0RG.A01) {
                    A70 a70 = new A70(this);
                    Context context = this.A02;
                    C51050OjC c51050OjC = C51050OjC.A00;
                    C9Y1 c9y1 = C9Y1.DISABLE;
                    EnumC52169Pdz enumC52169Pdz = EnumC52169Pdz.A02;
                    C174348Cb c174348Cb = this.A0K;
                    boolean zBXU = c174348Cb.A01.BXU(84);
                    InterfaceC56158Rwx interfaceC56158Rwx = this.A0R;
                    C21132A9o c21132A9o = new C21132A9o();
                    float[] fArr = new float[16];
                    c21132A9o.A0G = fArr;
                    c21132A9o.A03 = new C190648yL();
                    c21132A9o.A0B = new Object();
                    c21132A9o.A0L = new QKB(0, 0, 0, 0);
                    c21132A9o.A02 = new C190648yL();
                    c21132A9o.A0K = a70;
                    c21132A9o.A01 = c51050OjC;
                    c21132A9o.A00 = c9y1;
                    c21132A9o.A04 = enumC52169Pdz;
                    c21132A9o.A0F = true;
                    c21132A9o.A0D = true;
                    c21132A9o.A0E = zBXU;
                    c21132A9o.A0C = "TextureVideoInput";
                    c21132A9o.A09 = interfaceC56158Rwx;
                    c21132A9o.A07 = new C8D5(context.getResources());
                    Matrix.setIdentityM(fArr, 0);
                    Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
                    Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
                    Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0P = c21132A9o;
                    a70.A01 = c21132A9o;
                    A9W a9w = new A9W(this.A0E, null);
                    this.A0H = a9w;
                    if (this.A0Z) {
                        C200009cx c200009cx = a9w.A00;
                        c200009cx.A00.A00 = AbstractC93734aB.A1C(c200009cx);
                    }
                    InterfaceC56056Rv4 interfaceC56056Rv4A00 = AbstractC52933Pvv.A00(context, false);
                    this.A0T = interfaceC56056Rv4A00;
                    C21277AFg c21277AFg = this.A0D;
                    if (c21277AFg != null) {
                        c21277AFg.A00 = a70;
                        c21277AFg.A02 = interfaceC56056Rv4A00;
                        if (c174348Cb.A01.BXU(86)) {
                            R85 r85 = new R85();
                            this.A0S = r85;
                            this.A0D.A01 = r85;
                        }
                    }
                    c190628yJ = this.A0P;
                } else {
                    InterfaceC22195AhT interfaceC22195AhT = this.A0M;
                    C190628yJ c190628yJ2 = new C190628yJ(numAdU == C0RG.A00 ? new C9C2() : new C9C1(), C9Y1.DISABLE, C51050OjC.A00, interfaceC22195AhT, EnumC52169Pdz.A02, this.A0R, "CameraVideoInput");
                    this.A0O = c190628yJ2;
                    c190628yJ2.A05 = this.A0G;
                    A9W a9w2 = new A9W(this.A0E, c190628yJ2);
                    this.A0H = a9w2;
                    if (this.A0Z) {
                        C200009cx c200009cx2 = a9w2.A00;
                        c200009cx2.A00.A00 = AbstractC93734aB.A1C(c200009cx2);
                    }
                    c190628yJ = this.A0O;
                }
                this.A0N = c190628yJ;
                this.A0L = c190628yJ;
            }
            if (c174378Ce == null || c174378Ce2.A01 == 0 || c174378Ce2.A00 == 0) {
                c174378Ce2 = new C174378Ce(1280, 720);
            }
            C174378Ce c174378Ce3 = this.A0I;
            if (c174378Ce3 == null || !c174378Ce2.A00(c174378Ce3)) {
                this.A0I = c174378Ce2;
                A02(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0B() {
        int i;
        InterfaceC22263Aij interfaceC22263Aij = this.A07;
        if (interfaceC22263Aij == null) {
            throw AnonymousClass001.A0P("Camera is not ready.");
        }
        int iBD3 = (interfaceC22263Aij.BD3() % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90;
        int i2 = 3;
        if (iBD3 == 1 || iBD3 == 3) {
            i = this.A01;
            if (i != 1) {
                if (i == i2) {
                    return false;
                }
            }
        } else {
            i = this.A01;
            if (i != 0) {
                i2 = 2;
                if (i == i2) {
                }
            }
        }
        return true;
    }
}
