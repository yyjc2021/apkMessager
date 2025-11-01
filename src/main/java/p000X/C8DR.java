package p000X;

import android.graphics.RectF;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.tigon.tigonhuc.HucClient;
import java.lang.ref.Reference;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.8DR */
/* loaded from: classes5.dex */
public final class C8DR {
    public int A01;
    public int A02;
    public RectF A03;
    public C9C7 A04;
    public InterfaceC22222Ahz A05;
    public C8DZ A06;
    public C190688yP A07;
    public InterfaceC22252AiY A08;
    public boolean A0A;
    public int A0E;
    public long A0F;

    @Deprecated
    public boolean A0G;
    public final C174348Cb A0H;
    public final C8D7 A0I;
    public final C8DD A0J;
    public final C174588Dc A0K;
    public final C174598Dd A0L;
    public final C8DX A0M;
    public final C8DP A0N;
    public final C8DP A0O;
    public final C174578Db A0P;
    public final C8DY A0S;
    public final C8D3 A0T;
    public final InterfaceC22161Agp A0U;
    public final InterfaceC22088AfV A0V;
    public final InterfaceC55638Rm1 A0W;
    public final InterfaceC56158Rwx A0X;
    public final C8D8 A0Z;
    public final ArrayList A0a;
    public final ArrayList A0b;
    public final ArrayList A0d;
    public final Map A0e;
    public final float[] A0i;
    public boolean A0D = false;
    public boolean A09 = true;
    public boolean A0C = true;
    public final C8DS A0g = new C8DS();
    public final Map A0h = new HashMap();
    public final C8DF A0Y = new C8DF();
    public final C8DU A0Q = new C8DU(this);
    public boolean A0B = true;
    public float A00 = 1.0f;
    public final ArrayList A0c = new ArrayList();
    public final C8DV A0R = new C8DV(this);
    public final Set A0f = Collections.newSetFromMap(new ConcurrentHashMap());

    public C8DR(C174348Cb c174348Cb, C8D7 c8d7, C8DD c8dd, C8DP c8dp, C8DP c8dp2, C8D3 c8d3, InterfaceC22161Agp interfaceC22161Agp, InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1, C8DN c8dn, InterfaceC56158Rwx interfaceC56158Rwx, C8D8 c8d8, List list, int i) {
        float[] fArr = new float[16];
        this.A0i = fArr;
        this.A0J = c8dd;
        this.A0V = interfaceC22088AfV;
        this.A0U = interfaceC22161Agp;
        this.A0W = interfaceC55638Rm1;
        this.A0N = c8dp;
        this.A0H = c174348Cb;
        this.A0T = c8d3;
        this.A0O = c8dp2;
        this.A0M = new C8DX(c8dn, c174348Cb.A01.BXU(75) ? 3 : 2);
        this.A0Z = c8d8;
        this.A0S = new C8DY();
        this.A06 = new C8DZ();
        this.A01 = i;
        Matrix.setIdentityM(fArr, 0);
        this.A0X = interfaceC56158Rwx;
        this.A0I = c8d7;
        this.A0E = 0;
        this.A05 = new C174568Da();
        C174578Db c174578Db = new C174578Db();
        this.A0P = c174578Db;
        ArrayList arrayList = new ArrayList();
        this.A0b = arrayList;
        arrayList.add(c174578Db);
        this.A0a = new ArrayList();
        this.A0K = new C174588Dc(c174348Cb, list);
        this.A0L = new C174598Dd();
        this.A0e = new HashMap();
        this.A0A = false;
        this.A0d = new ArrayList();
        this.A0F = 0L;
        c8d7.A05 = true;
        interfaceC56158Rwx.Bg6("media_pipeline_start", "RenderThreadManager", null, hashCode());
    }

    private QZg A00(C174578Db c174578Db, C190688yP c190688yP, InterfaceC22252AiY interfaceC22252AiY, QZg qZg, C8DF c8df, boolean z, boolean z2) throws Exception {
        float[] fArr;
        C21058A0l c21058A0l;
        QZg qZg2 = qZg;
        C8D7 c8d7 = this.A0I;
        if (c8d7.A04 && c8d7.A05 && (c21058A0l = c8d7.A00) != null) {
            c21058A0l.A01++;
        }
        if (z && qZg == null) {
            try {
                C8DD c8dd = this.A0J;
                InterfaceC55637Rm0 interfaceC55637Rm0Aey = c190688yP.A08.Aey();
                C9xR c9xR = c190688yP.A0F;
                ArrayList arrayList = c174578Db.A01;
                C8DS c8ds = this.A0g;
                C8DE c8de = c8dd.A0A;
                AnonymousClass066.A05(AnonymousClass001.A1T(c8de.A02));
                c8de.A00 = c9xR;
                c8de.A01 = interfaceC55637Rm0Aey;
                c8de.A03 = c8ds;
                C8DF c8df2 = c8de.A04;
                c8df2.A03(c8df);
                try {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        C8DG c8dg = (C8DG) arrayList.get(i);
                        if (c8dg.A00()) {
                            interfaceC55637Rm0Aey.AMT();
                            C8DW c8dw = c190688yP.A0G.A02;
                            if (AbstractC190708yR.A00(c8dw)) {
                                if (c8de.A02 == null) {
                                    C8DD.A00(c8dd, c9xR, c190688yP, c8dg.A04);
                                } else if (c8dg.A04.AtQ() == C0RG.A01) {
                                    float[] fArr2 = c8dd.A02;
                                    if (fArr2 != null) {
                                        if (c8dd.A01 == null || c8dd.A03 != fArr2) {
                                            c8dd.A03 = fArr2;
                                            float[] fArr3 = new float[16];
                                            c8dd.A01 = fArr3;
                                            if (!Matrix.invertM(fArr3, 0, fArr2, 0)) {
                                                throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("could not invert the matrix ", Arrays.toString(c8dd.A02)));
                                            }
                                        }
                                        fArr = c8dd.A01;
                                        AnonymousClass066.A00(fArr);
                                        C24750yX.A0G(fArr, 0);
                                        c8df2.A03 = fArr;
                                    }
                                } else {
                                    fArr = c8dd.A04;
                                    if (fArr != null) {
                                        C24750yX.A0G(fArr, 0);
                                        c8df2.A03 = fArr;
                                    }
                                }
                            }
                            if (c8dg.A06) {
                                c8de.A01(c8dg, c8dw, "effectmanager::onDrawFrame - rendering chainable");
                            } else {
                                if (c8de.A02 == null) {
                                    c8de.A01(c8dd.A09, c8dw, "effectmanager::onDrawFrame - preparing fbt");
                                }
                                AnonymousClass066.A00(c8de.A02);
                                C8DE.A00(c8dg, c8de, c8dw, c8de.A02, c8df);
                                AbstractC56314S0i.A02("effectmanager::onDrawFrame - rendering non chainable", new Object[0]);
                            }
                        }
                    }
                    if (c8de.A02 == null) {
                        C8DW c8dw2 = c190688yP.A0G.A02;
                        if (AbstractC190708yR.A00(c8dw2)) {
                            C8DD.A00(c8dd, c9xR, c190688yP, c8dd.A09.A04);
                        }
                        c8de.A01(c8dd.A09, c8dw2, "effectmanager::onDrawFrame - preparing fbt");
                    }
                    if (AbstractC190708yR.A00(c190688yP.A0G.A02)) {
                        c8dd.A04 = null;
                        c8dd.A02 = null;
                    }
                    qZg2 = c8de.A02;
                    c8de.A02 = null;
                    AnonymousClass066.A00(c8de.A00);
                    QZg qZg3 = c8de.A02;
                    if (qZg3 != null) {
                        c8de.A00.A01(qZg3);
                        c8de.A02 = null;
                    }
                    c8de.A05.set(false);
                    if (qZg2 == null) {
                        return null;
                    }
                    if (z2) {
                        try {
                            this.A0h.put(c8ds.A00, qZg2);
                        } catch (Exception e) {
                            if (qZg2 != null) {
                                c190688yP.A0F.A01(qZg2);
                            }
                            throw e;
                        }
                    }
                    AbstractC56314S0i.A02("RenderManager::renderTextureToOutput draw all effects", new Object[0]);
                } catch (Throwable th) {
                    AnonymousClass066.A00(c8de.A00);
                    QZg qZg4 = c8de.A02;
                    if (qZg4 != null) {
                        c8de.A00.A01(qZg4);
                        c8de.A02 = null;
                    }
                    c8de.A05.set(false);
                    throw th;
                }
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (this.A0G) {
            synchronized (interfaceC22252AiY) {
                InterfaceC22256Aic interfaceC22256Aic = c190688yP.A08;
                if (!A0G(interfaceC22252AiY, interfaceC22256Aic.BRr() ? c8df.A00 : interfaceC22256Aic.Aey().AMT())) {
                    A0C(c190688yP, interfaceC22252AiY, qZg2, z);
                }
            }
        } else {
            A0C(c190688yP, interfaceC22252AiY, qZg2, z);
        }
        this.A0E = 0;
        AbstractC56314S0i.A02("RenderManager::renderTextureToOutput", new Object[0]);
        return qZg2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01() {
        boolean z;
        C8DZ c8dz = this.A06;
        synchronized (c8dz) {
            if (c8dz.A00 != C0RG.A0N) {
                z = c8dz.A00 == C0RG.A0C;
            }
        }
        if (z) {
            return;
        }
        C8DX c8dx = this.A0M;
        C8DN c8dn = c8dx.A00;
        c8dn.A0B(EGL14.EGL_NO_CONTEXT, 1);
        Object obj = c8dx.A01;
        synchronized (obj) {
            c8dx.A03 = true;
            obj.notifyAll();
        }
        this.A0X.Adl().D2F(c8dn.A01);
    }

    @Deprecated
    private void A02() {
        C8DD c8dd = this.A0J;
        boolean z = true;
        if (!c8dd.A08.A01.BXU(80)) {
            Iterator it = c8dd.A0C.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                } else if (((C8DG) it.next()).A04.D8y()) {
                    break;
                }
            }
        }
        this.A0G = z;
    }

    public static void A03(Surface surface, C8DR c8dr, InterfaceC22252AiY interfaceC22252AiY) {
        C190688yP c190688yP;
        if (c8dr.A0c.contains(interfaceC22252AiY)) {
            C8DZ c8dz = c8dr.A06;
            boolean zA00 = c8dz.A00();
            if (!zA00) {
                c8dr.A01();
            }
            C8DN c8dn = c8dr.A0M.A00;
            interfaceC22252AiY.BTf(surface, c8dn);
            interfaceC22252AiY.Bi3();
            if (c8dz.A00() && (c190688yP = c8dr.A07) != null && c190688yP.A0A) {
                c190688yP.A08.Apq();
            }
            if (!zA00) {
                synchronized (c8dz) {
                    AnonymousClass066.A07(AbstractC93744aC.A1X(c8dz.A00, C0RG.A00), "Initialized from paused state");
                    c8dz.A00 = C0RG.A0N;
                }
                C8DD c8dd = c8dr.A0J;
                c8dd.A00 = true;
                Iterator itA0v = C18O.A0v(c8dd.A0C);
                while (itA0v.hasNext()) {
                    C8DG c8dg = (C8DG) itA0v.next();
                    c8dg.A04.CYc(c8dd.A0B);
                    c8dg.A03 = true;
                }
                c8dr.A0Z.CYc(c8dd.A0B);
                Iterator itA0u = C18O.A0u(c8dr.A0e);
                while (itA0u.hasNext()) {
                    ((C190688yP) itA0u.next()).A05(c8dr.A0N, c8dr.A0U, c8dr.A01);
                    A07(c8dr);
                }
                A04(c8dr);
                AbstractC56314S0i.A02("RenderManager::completeInitialization", C18N.A1Z());
                if (c8dr.A0H.A01.BXU(93)) {
                    C9C7 c9c7 = new C9C7();
                    c9c7.BTf(c9c7.A00(), c8dn);
                    c8dr.A04 = c9c7;
                }
            }
            InterfaceC22252AiY interfaceC22252AiY2 = c8dr.A08;
            if (interfaceC22252AiY2 != null && interfaceC22252AiY2 != interfaceC22252AiY) {
                ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                arrayListA0u.add(interfaceC22252AiY2);
                c8dr.A0L(arrayListA0u);
                c8dr.A08 = null;
            }
            C9C7 c9c72 = c8dr.A04;
            if (c9c72 != null) {
                c9c72.Bi3();
            }
            AbstractC56314S0i.A02("RenderManager::handleOutputSurfaceCreated", C18N.A1Z());
        }
    }

    public static void A04(C8DR c8dr) {
        C190688yP c190688yP = c8dr.A07;
        if (c190688yP != null) {
            int iAtR = c190688yP.A08.AtR();
            int iAtG = c8dr.A07.A08.AtG();
            if (c8dr.A07 != null) {
                c8dr.A0J.A03(iAtR, iAtG);
            }
            A08(c8dr, c8dr.A07);
        }
    }

    public static void A05(C8DR c8dr) {
        long j;
        InterfaceC56158Rwx interfaceC56158Rwx = c8dr.A0X;
        InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx.Adl();
        C8DX c8dx = c8dr.A0M;
        interfaceC22238AiIAdl.D2F(c8dx.A00.A01);
        long jA06 = AbstractC165607oQ.A06(c8dr);
        C8D7 c8d7 = c8dr.A0I;
        HashMap mapA0w = AnonymousClass001.A0w();
        C21058A0l c21058A0l = c8d7.A00;
        if (c21058A0l != null) {
            C18960nH.A0N("AnomalyDetector", "Number of black screens: %d", C18N.A1a(c21058A0l.A02));
            j = c21058A0l.A02;
        } else {
            j = 0;
        }
        if (j > 0) {
            mapA0w.put("number_of_black_screen", String.valueOf(j));
        }
        C205219oR c205219oR = c8d7.A02;
        if (c205219oR != null) {
            long j2 = c205219oR.A00;
            if (j2 > 0) {
                mapA0w.put("aspect_ratio_mismatch_frame_count", String.valueOf(j2));
            }
        }
        C21068A0z c21068A0z = c8d7.A01;
        if (c21068A0z != null) {
            C18960nH.A0N("AnomalyDetector", "Number of freezes: %d", C18N.A1a(c21068A0z.A01));
            long j3 = c21068A0z.A01;
            if (j3 > 0) {
                mapA0w.put("number_of_freezes", String.valueOf(j3));
            }
        }
        interfaceC56158Rwx.Bg6("media_pipeline_pause", "RenderThreadManager", mapA0w, jA06);
        c8d7.A05 = false;
        C21068A0z c21068A0z2 = c8d7.A01;
        if (c21068A0z2 != null) {
            C21068A0z.A00(c21068A0z2);
        }
        C8DZ c8dz = c8dr.A06;
        synchronized (c8dz) {
            c8dz.A00 = C0RG.A00;
        }
        c8dr.A05.stop();
        C190688yP c190688yP = c8dr.A07;
        if (c190688yP != null) {
            InterfaceC22256Aic interfaceC22256Aic = c190688yP.A08;
            if (interfaceC22256Aic != null) {
                interfaceC22256Aic.release();
            }
            c190688yP.A09 = null;
            c190688yP.A0F.A00();
            c190688yP.A0A = false;
        }
        c8dr.A0Z.CYe();
        c8dr.A0J.A02();
        c8dr.A0K.A00();
        Iterator it = c8dr.A0c.iterator();
        while (it.hasNext()) {
            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) it.next();
            interfaceC22252AiY.release();
            synchronized (c8dr) {
                c8dr.A0f.remove(interfaceC22252AiY);
            }
        }
        C9C7 c9c7 = c8dr.A04;
        if (c9c7 != null) {
            c9c7.release();
            c8dr.A04 = null;
        }
        c8dx.A00();
        c8dr.A0F = 0L;
    }

    public static void A06(C8DR c8dr) {
        c8dr.A0C = true;
        C8DZ c8dz = c8dr.A06;
        if (c8dz.A01()) {
            synchronized (c8dz) {
                AnonymousClass066.A07(C18O.A1W(c8dz.A00, C0RG.A00), "Resuming from a non paused state");
                c8dz.A00 = C0RG.A01;
            }
            Iterator it = c8dr.A0c.iterator();
            while (it.hasNext()) {
                ((InterfaceC22252AiY) it.next()).BTL(c8dr.A0V, c8dr.A0W);
            }
            InterfaceC56158Rwx interfaceC56158Rwx = c8dr.A0X;
            interfaceC56158Rwx.Adl().D2F(c8dr.A0M.A00.A01);
            c8dr.A0I.A05 = true;
            interfaceC56158Rwx.Bg6("media_pipeline_resume", "RenderThreadManager", null, AbstractC165607oQ.A06(c8dr));
        }
    }

    public static void A07(C8DR c8dr) {
        Iterator itA0u = C18O.A0u(c8dr.A0e);
        while (itA0u.hasNext()) {
            if (((C190688yP) itA0u.next()).A07 != C9Y1.DISABLE) {
                C174588Dc c174588Dc = c8dr.A0K;
                InterfaceC55907Rs9 interfaceC55907Rs9 = c8dr.A0J.A0B;
                Iterator it = c174588Dc.A02.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22239AiJ) it.next()).BTV(interfaceC55907Rs9);
                }
                return;
            }
        }
        c8dr.A0K.A00();
    }

    public static void A08(C8DR c8dr, C190688yP c190688yP) {
        C190688yP c190688yP2 = c8dr.A07;
        if (c190688yP != c190688yP2 || c190688yP2 == null) {
            return;
        }
        C8DD c8dd = c8dr.A0J;
        RectF rectF = c190688yP2.A04;
        c8dd.A07.set(rectF);
        Iterator itA0v = C18O.A0v(c8dd.A0C);
        while (itA0v.hasNext()) {
            ((C8DG) itA0v.next()).A04.CYd(rectF);
        }
    }

    public static void A09(C8DR c8dr, AbstractC52316PkX abstractC52316PkX, String str, Map map) {
        if (c8dr.A0A) {
            return;
        }
        c8dr.A0X.Bg5(abstractC52316PkX, "RenderThreadManager", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, str, map, AbstractC165607oQ.A06(c8dr));
    }

    public static void A0A(C8DR c8dr, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) it.next();
            if (interfaceC22252AiY != null) {
                ArrayList arrayList = c8dr.A0c;
                if (arrayList.contains(interfaceC22252AiY)) {
                    interfaceC22252AiY.destroy();
                    if (interfaceC22252AiY instanceof InterfaceC22298AjL) {
                        c8dr.A0d.add(((InterfaceC22298AjL) interfaceC22252AiY).B9k());
                    }
                    arrayList.remove(interfaceC22252AiY);
                }
            }
        }
    }

    public static void A0B(C8DR c8dr, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) it.next();
            AnonymousClass066.A06(AnonymousClass001.A1S(interfaceC22252AiY), "videoOutput cannot be null.");
            ArrayList arrayList = c8dr.A0c;
            if (!arrayList.contains(interfaceC22252AiY)) {
                if (!c8dr.A06.A01()) {
                    interfaceC22252AiY.BTL(c8dr.A0V, c8dr.A0W);
                }
                arrayList.add(interfaceC22252AiY);
                if (interfaceC22252AiY instanceof InterfaceC22298AjL) {
                    c8dr.A0d.add(((InterfaceC22298AjL) interfaceC22252AiY).B9j());
                }
                if (interfaceC22252AiY instanceof C9C8) {
                    ((C9C8) interfaceC22252AiY).A00(c8dr.A01);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x01c5 A[PHI: r13
      0x01c5: PHI (r13v1 X.Pdz) = (r13v0 X.Pdz), (r13v13 X.Pdz) binds: [B:89:0x005b, B:91:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0C(C190688yP c190688yP, InterfaceC22252AiY interfaceC22252AiY, QZg qZg, boolean z) {
        A17 a17;
        int iHashCode;
        int iBBr;
        float[] fArr;
        C21058A0l c21058A0l;
        RectF rectF;
        if (interfaceC22252AiY.Bi3()) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16640);
            AbstractC56314S0i.A02("RenderManager::renderTextureToOutput makeCurrent and glClear", new Object[0]);
            GLES20.glViewport(0, 0, interfaceC22252AiY.getWidth(), interfaceC22252AiY.getHeight());
            C8D8 c8d8 = this.A0Z;
            int width = interfaceC22252AiY.getWidth();
            int height = interfaceC22252AiY.getHeight();
            EnumC52169Pdz enumC52169PdzAtI = interfaceC22252AiY.AtI();
            boolean zA1S = AnonymousClass001.A1S(qZg);
            if (AbstractC190708yR.A00(c190688yP.A0G.A02) && zA1S) {
                a17 = c190688yP.A05;
                if (a17 == null) {
                    a17 = new A17(new C21130A9m(c190688yP));
                    c190688yP.A05 = a17;
                }
            } else {
                a17 = c190688yP.A0E;
            }
            A17.A00(a17);
            if (enumC52169PdzAtI == null) {
                enumC52169PdzAtI = a17.A00.AjI();
                iHashCode = enumC52169PdzAtI != null ? enumC52169PdzAtI.hashCode() + 31 : 1;
            }
            int i = (((iHashCode * 31) + width) * 31) + height;
            SparseArray sparseArray = a17.A05;
            float[] fArr2 = (float[]) sparseArray.get(i);
            if (fArr2 == null) {
                fArr2 = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
                if (enumC52169PdzAtI == EnumC52169Pdz.A03) {
                    InterfaceC22160Ago interfaceC22160Ago = a17.A00;
                    int iAh3 = interfaceC22160Ago.Ah3();
                    int iAh1 = interfaceC22160Ago.Ah1();
                    if (iAh3 == 0 || iAh1 == 0) {
                        throw AnonymousClass001.A0L("Input Widths and Heights cannot be 0 for calculating fit rect");
                    }
                    if (width == 0 || height == 0) {
                        throw AnonymousClass001.A0L("Output Widths and Heights cannot be 0 for calculating fit rect");
                    }
                    float f = iAh3 / iAh1;
                    float f2 = width;
                    float f3 = height;
                    float f4 = f2 / f3;
                    if (f4 > f) {
                        float fAbs = (float) (Math.abs(f2 - r13) / 2.0d);
                        rectF = new RectF(fAbs, 0.0f, (f * f3) + fAbs, f3);
                    } else if (f4 < f) {
                        float fAbs2 = (float) (Math.abs(f3 - r13) / 2.0d);
                        rectF = new RectF(0.0f, fAbs2, f2, (f2 / f) + fAbs2);
                    } else {
                        rectF = new RectF(0.0f, 0.0f, f2, f3);
                    }
                    float f5 = (f2 - (rectF.right - rectF.left)) / f2;
                    float f6 = (f3 - (rectF.bottom - rectF.top)) / f3;
                    float f7 = f5 - 1.0f;
                    float f8 = 1.0f - f5;
                    float f9 = (-1.0f) + f6;
                    float f10 = 1.0f - f6;
                    fArr2[0] = f7;
                    fArr2[1] = f9;
                    fArr2[2] = f8;
                    fArr2[3] = f9;
                    fArr2[4] = f7;
                    fArr2[5] = f10;
                    fArr2[6] = f8;
                    fArr2[7] = f10;
                }
                sparseArray.put(i, fArr2);
            }
            if (fArr2.length != 8) {
                throw AnonymousClass001.A0P("Positional data must contain 8 elements");
            }
            FloatBuffer floatBuffer = c8d8.A04.A01;
            floatBuffer.put(fArr2);
            floatBuffer.position(0);
            Integer numApZ = C0RG.A00;
            if (interfaceC22252AiY instanceof InterfaceC22299AjM) {
                InterfaceC22299AjM interfaceC22299AjM = (InterfaceC22299AjM) interfaceC22252AiY;
                iBBr = interfaceC22299AjM.BBr();
                numApZ = interfaceC22299AjM.ApZ();
            } else {
                iBBr = 0;
            }
            C8DF c8df = c190688yP.A09;
            if (c8df != null) {
                C24750yX.A0G(numApZ, 0);
                C8D9 c8d9 = c8d8.A05;
                c8d9.A00 = numApZ;
                C8DF c8df2 = this.A0Y;
                QPw qPwA00 = (!z || qZg == null) ? c8df.A00() : qZg.A03;
                float[] fArr3 = null;
                if (z) {
                    fArr = null;
                } else {
                    fArr = c8df.A04;
                    fArr3 = c8df.A05;
                }
                c8df2.A01(qPwA00, fArr, fArr3, c190688yP.A07(interfaceC22252AiY.AtI(), interfaceC22252AiY.getWidth(), interfaceC22252AiY.getHeight(), iBBr, z), c8df.A00);
                c8d8.C24(c8df2, 0L);
                AbstractC56314S0i.A02("RenderManager::copyToOutput onDrawFrame", new Object[0]);
                interfaceC22252AiY.CYg();
                C8DF c8df3 = c190688yP.A09;
                AnonymousClass066.A00(c8df3);
                InterfaceC22256Aic interfaceC22256Aic = c190688yP.A08;
                long jAMT = interfaceC22256Aic.BRr() ? c8df3.A00 : interfaceC22256Aic.Aey().AMT();
                if (interfaceC22252AiY instanceof InterfaceC21931Acq) {
                    ((InterfaceC21931Acq) interfaceC22252AiY).D3L(jAMT);
                } else if (interfaceC22252AiY instanceof C9CB) {
                    ((C9CB) interfaceC22252AiY).A02 = jAMT;
                }
                interfaceC22252AiY.swapBuffers();
                C8D7 c8d7 = this.A0I;
                if (c8d7.A04 && c8d7.A05 && (c21058A0l = c8d7.A00) != null) {
                    c21058A0l.A00++;
                }
                C24750yX.A0G(numApZ, 0);
                c8d9.A00 = numApZ;
            }
        }
    }

    public static void A0D(InterfaceC56158Rwx interfaceC56158Rwx, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC22245AiP interfaceC22245AiP = ((C8DG) it.next()).A04;
            if (interfaceC22245AiP instanceof C8DJ) {
                ((C8DJ) interfaceC22245AiP).D10(interfaceC56158Rwx);
            }
        }
    }

    private void A0E(String str) {
        ArrayList arrayList = this.A0P.A02;
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) it.next();
            map.put(interfaceC22252AiY.Ax5(), AbstractC10760Rg.A0B(interfaceC22252AiY.getWidth(), interfaceC22252AiY.getHeight(), "x"));
        }
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0X;
        interfaceC56158Rwx.Adl().Cxy(map);
        interfaceC56158Rwx.Bg6(str, "RenderThreadManager", null, AbstractC165607oQ.A06(this));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:171|(2:173|(4:175|(2:178|176)|299|179))|180|(2:181|(2:183|(2:303|189)(2:301|187))(1:300))|188|(15:192|290|193|(1:195)(1:196)|297|197|(1:199)(1:203)|200|(5:202|(4:205|(2:304|215)|292|217)|216|292|217)(4:cc|220|221|224)|265|(1:267)|268|269|289|190)|295|227|(8:229|(2:232|230)|307|264|265|(0)|268|269)|(1:263)|265|(0)|268|269) */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0113, code lost:
    
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0114, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0132, code lost:
    
        r0 = r0.Ax5();
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x013d, code lost:
    
        r0 = r5.Ax5();
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0150, code lost:
    
        r0 = "<null>";
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0153, code lost:
    
        r0 = "<null>";
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x015a, code lost:
    
        A09(r18, new p000X.C9TT("RenderManager::renderTextureToOutputs exceeded retryable errors", r4, com.facebook.tigon.tigonhuc.HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS), "RenderThreadManager::renderTextureToOutputs", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0167, code lost:
    
        if ((r4 instanceof java.lang.RuntimeException) != false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x016b, code lost:
    
        throw ((java.lang.RuntimeException) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0171, code lost:
    
        throw new java.lang.RuntimeException(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0172, code lost:
    
        if (r17 != false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0174, code lost:
    
        r4 = r18.A0h;
        r3 = p000X.C18O.A0u(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0180, code lost:
    
        r12.A0F.A01((p000X.QZg) r3.next());
     */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0132 A[Catch: all -> 0x01a6, TryCatch #2 {all -> 0x01a6, blocks: (B:190:0x007c, B:192:0x0082, B:193:0x0088, B:195:0x009c, B:224:0x00eb, B:240:0x011b, B:242:0x0132, B:243:0x0136, B:245:0x013d, B:246:0x0141, B:251:0x015a, B:253:0x0169, B:254:0x016b, B:255:0x016c, B:256:0x0171, B:227:0x00f0), top: B:289:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x013d A[Catch: all -> 0x01a6, TryCatch #2 {all -> 0x01a6, blocks: (B:190:0x007c, B:192:0x0082, B:193:0x0088, B:195:0x009c, B:224:0x00eb, B:240:0x011b, B:242:0x0132, B:243:0x0136, B:245:0x013d, B:246:0x0141, B:251:0x015a, B:253:0x0169, B:254:0x016b, B:255:0x016c, B:256:0x0171, B:227:0x00f0), top: B:289:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x015a A[Catch: all -> 0x01a6, TryCatch #2 {all -> 0x01a6, blocks: (B:190:0x007c, B:192:0x0082, B:193:0x0088, B:195:0x009c, B:224:0x00eb, B:240:0x011b, B:242:0x0132, B:243:0x0136, B:245:0x013d, B:246:0x0141, B:251:0x015a, B:253:0x0169, B:254:0x016b, B:255:0x016c, B:256:0x0171, B:227:0x00f0), top: B:289:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x019b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:293:? -> B:222:0x00e9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F(C174578Db c174578Db) throws Throwable {
        C190688yP c190688yP;
        C8DF c8df;
        C9C7 c9c7;
        String strAx5;
        String strAx52;
        ArrayList arrayList = c174578Db.A02;
        if ((arrayList.isEmpty() ? false : true) && (c190688yP = this.A07) != null && !this.A0D) {
            InterfaceC22256Aic interfaceC22256Aic = c174578Db.A00;
            if (interfaceC22256Aic != null) {
                c190688yP = (C190688yP) this.A0e.get(interfaceC22256Aic);
            }
            if (c190688yP != null && (c8df = c190688yP.A09) != null) {
                boolean zA00 = c174578Db.A00();
                if (zA00) {
                    ArrayList arrayList2 = this.A0d;
                    if (!arrayList2.isEmpty()) {
                        for (int i = 0; i < arrayList2.size(); i++) {
                            this.A0T.A01(this.A0O, (InterfaceC55820RqG) arrayList2.get(i));
                        }
                        arrayList2.clear();
                    }
                }
                ArrayList arrayList3 = c174578Db.A01;
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList3.size()) {
                        break;
                    }
                    InterfaceC22245AiP interfaceC22245AiP = ((C8DG) arrayList3.get(i2)).A04;
                    if ((interfaceC22245AiP instanceof InterfaceC22340Ak1) && ((InterfaceC22340Ak1) interfaceC22245AiP).BZQ()) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                boolean z2 = true;
                QZg qZgA00 = null;
                InterfaceC22252AiY interfaceC22252AiY = null;
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    try {
                        try {
                            InterfaceC22252AiY interfaceC22252AiY2 = (InterfaceC22252AiY) arrayList.get(i3);
                            try {
                                C8DS c8ds = this.A0g;
                                c8ds.A00 = interfaceC22252AiY2.BNO();
                                c8ds.A01 = AbstractC190678yO.A00(interfaceC22252AiY2.BNO());
                                QZg qZg = z ? (QZg) this.A0h.get(c8ds.A00) : qZgA00;
                                try {
                                    InterfaceC22256Aic interfaceC22256Aic2 = c190688yP.A08;
                                    long jAMT = interfaceC22256Aic2.BRr() ? c8df.A00 : interfaceC22256Aic2.Aey().AMT();
                                    if (!this.A0G) {
                                        synchronized (interfaceC22252AiY2) {
                                            try {
                                                if (!A0G(interfaceC22252AiY2, jAMT)) {
                                                    interfaceC22252AiY = interfaceC22252AiY2;
                                                    qZgA00 = A00(c174578Db, c190688yP, interfaceC22252AiY2, qZg, c8df, zA00, z);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                qZgA00 = qZg;
                                            }
                                        }
                                        throw th;
                                    }
                                    try {
                                        if (!A0G(interfaceC22252AiY2, jAMT)) {
                                            interfaceC22252AiY = interfaceC22252AiY2;
                                            qZgA00 = A00(c174578Db, c190688yP, interfaceC22252AiY2, qZg, c8df, zA00, z);
                                            if (zA00 && qZgA00 == null) {
                                                break;
                                            }
                                            i3++;
                                            interfaceC22252AiY = interfaceC22252AiY2;
                                        }
                                        i3++;
                                        interfaceC22252AiY = interfaceC22252AiY2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    qZgA00 = qZg;
                                } catch (Exception e) {
                                    e = e;
                                    interfaceC22252AiY = interfaceC22252AiY2;
                                    qZgA00 = qZg;
                                    z2 = false;
                                    C9TT c9tt = new C9TT(e.getMessage(), e, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                                    HashMap map = new HashMap(2);
                                    InterfaceC22256Aic interfaceC22256Aic3 = c190688yP.A08;
                                    if (interfaceC22256Aic3 == null) {
                                    }
                                    map.put("input", strAx5);
                                    if (interfaceC22252AiY == null) {
                                    }
                                    map.put("output", strAx52);
                                    A09(this, c9tt, "RenderThreadManager::renderTextureToOutputs", map);
                                    int i4 = this.A0E + 1;
                                    this.A0E = i4;
                                    if (i4 < 10) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    qZgA00 = qZg;
                                    if (z) {
                                        Map map2 = this.A0h;
                                        Iterator itA0u = C18O.A0u(map2);
                                        while (itA0u.hasNext()) {
                                            c190688yP.A0F.A01((QZg) itA0u.next());
                                        }
                                        map2.clear();
                                    } else if (qZgA00 != null) {
                                        c190688yP.A0F.A01(qZgA00);
                                    }
                                    C9C7 c9c72 = this.A04;
                                    if (c9c72 != null) {
                                        c9c72.Bi3();
                                    }
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                interfaceC22252AiY = interfaceC22252AiY2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                        c9c7 = this.A04;
                        if (c9c7 != null) {
                            c9c7.Bi3();
                        }
                        AbstractC56314S0i.A02("RenderManager::renderTextureToOutputs", new Object[0]);
                        return z2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                this.A0T.A01(this.A0O, C190618yI.A00);
                if (z) {
                    Map map3 = this.A0h;
                    Iterator itA0u2 = C18O.A0u(map3);
                    while (itA0u2.hasNext()) {
                        c190688yP.A0F.A01((QZg) itA0u2.next());
                    }
                    map3.clear();
                    c9c7 = this.A04;
                    if (c9c7 != null) {
                    }
                    AbstractC56314S0i.A02("RenderManager::renderTextureToOutputs", new Object[0]);
                    return z2;
                }
                if (qZgA00 != null) {
                    c190688yP.A0F.A01(qZgA00);
                }
                c9c7 = this.A04;
                if (c9c7 != null) {
                }
                AbstractC56314S0i.A02("RenderManager::renderTextureToOutputs", new Object[0]);
                return z2;
            }
        }
        return false;
    }

    private boolean A0G(InterfaceC22252AiY interfaceC22252AiY, long j) {
        return !interfaceC22252AiY.ADS(j, j) || interfaceC22252AiY.getWidth() <= 0 || interfaceC22252AiY.getHeight() <= 0 || this.A0f.contains(interfaceC22252AiY);
    }

    public C8DN A0H() {
        C8DX c8dx = this.A0M;
        Object obj = c8dx.A01;
        synchronized (obj) {
            while (!c8dx.A03) {
                try {
                    obj.wait(2500L);
                } catch (InterruptedException unused) {
                    throw AnonymousClass001.A0T("Difficulties waiting for the context to be set up");
                }
            }
        }
        return c8dx.A00;
    }

    public void A0I(InterfaceC22222Ahz interfaceC22222Ahz) {
        C8D6 c8d6;
        C8D6 c8d62;
        InterfaceC22256Aic interfaceC22256Aic;
        C21068A0z c21068A0z;
        C8D7 c8d7 = this.A0I;
        if (c8d7.A04 && c8d7.A05 && (c21068A0z = c8d7.A01) != null) {
            c21068A0z.A00 = SystemClock.uptimeMillis();
        }
        this.A0T.A01(this.A0O, C190638yK.A00);
        this.A0B = true;
        if (interfaceC22222Ahz == null) {
            interfaceC22222Ahz = this.A05;
        }
        C190688yP c190688yPBNK = interfaceC22222Ahz.BNK();
        if (this.A06.A00() && c190688yPBNK != null && c190688yPBNK.A08 != null && this.A0C) {
            C190688yP c190688yP = this.A07;
            if (c190688yP != null && (interfaceC22256Aic = c190688yP.A08) != null && interfaceC22256Aic.Cq8()) {
                c190688yPBNK.A06(c190688yP);
            }
            C190688yP c190688yP2 = this.A07;
            if (c190688yP2 != null && interfaceC22222Ahz == c190688yP2.A06) {
                this.A0X.ClR(System.nanoTime());
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            int i2 = 0;
            boolean zA0F = false;
            while (true) {
                ArrayList arrayList = this.A0b;
                if (i2 >= arrayList.size()) {
                    break;
                }
                C174578Db c174578Db = (C174578Db) arrayList.get(i2);
                if (this.A0e.get(c174578Db.A00) == c190688yPBNK) {
                    if (c174578Db.A00()) {
                        c190688yPBNK.A04();
                    }
                    zA0F |= A0F(c174578Db);
                }
                i2++;
            }
            int i3 = 0;
            while (true) {
                ArrayList arrayList2 = this.A0a;
                if (i >= arrayList2.size()) {
                    break;
                }
                C174578Db c174578Db2 = (C174578Db) arrayList2.get(i3);
                if (i == 0 || System.currentTimeMillis() - jCurrentTimeMillis < Long.MAX_VALUE) {
                    if (c174578Db2.A00()) {
                        c190688yPBNK.A04();
                    }
                    zA0F |= A0F(c174578Db2);
                    arrayList2.remove(i3);
                    arrayList2.add(c174578Db2);
                } else {
                    i3++;
                }
                i++;
            }
            C190688yP c190688yP3 = this.A07;
            if (c190688yP3 != null && interfaceC22222Ahz == c190688yP3.A06) {
                this.A0X.ClQ(System.nanoTime(), zA0F);
            }
            if (this.A0F == 0 && (c8d62 = (C8D6) this.A0N.A06.get()) != null) {
                c8d62.A00.A0R.post(new AP8(c8d62));
            }
            if (this.A0F == 10 && (c8d6 = (C8D6) this.A0N.A06.get()) != null) {
                C8D2 c8d2 = c8d6.A00;
                if (c8d2.A03 != null) {
                    c8d2.A0R.post(new AP9(c8d6));
                }
            }
            this.A0F++;
            if (c8d7.A04 && c8d7.A05) {
                if (c8d7.A03) {
                    c8d7.A03 = false;
                    C21068A0z c21068A0z2 = c8d7.A01;
                    if (c21068A0z2 != null) {
                        synchronized (c21068A0z2) {
                            Handler handler = c21068A0z2.A02;
                            if (handler == null) {
                                c21068A0z2.A02 = C8E9.A00(null, C8E9.A02, "FreezeDetector", 0);
                            } else {
                                handler.removeCallbacksAndMessages(null);
                            }
                            c21068A0z2.A02.postDelayed(c21068A0z2.A04, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            c21068A0z2.A00 = 0L;
                            c21068A0z2.A01 = 0L;
                        }
                    }
                } else {
                    C21058A0l c21058A0l = c8d7.A00;
                    if (c21058A0l != null) {
                        C21058A0l.A00(c21058A0l);
                    }
                }
            }
        }
        interfaceC22222Ahz.C6u();
    }

    public void A0J(C1921093p c1921093p) {
        InterfaceC55820RqG interfaceC55820RqG = c1921093p.A00;
        if (interfaceC55820RqG != null) {
            boolean z = interfaceC55820RqG.BLR().isSystemEvent;
            InterfaceC55821RqH interfaceC55821RqH = c1921093p.A01;
            if (interfaceC55821RqH != null) {
                interfaceC55821RqH.CPH(interfaceC55820RqG);
                if (c1921093p.A00.BLR() == C8F8.A0W) {
                    A02();
                }
            } else if (c1921093p.A02 != null) {
                for (int i = 0; i < c1921093p.A02.size(); i++) {
                    InterfaceC55821RqH interfaceC55821RqH2 = (InterfaceC55821RqH) ((Reference) c1921093p.A02.get(i)).get();
                    if (interfaceC55821RqH2 != null) {
                        interfaceC55821RqH2.CPH(c1921093p.A00);
                    }
                }
            }
            if (!z) {
                C8FF.A01(this.A0X, "RenderThreadManager", this.A0J.A01(), AbstractC165607oQ.A06(this));
            }
            C8DY c8dy = this.A0S;
            c1921093p.A00 = null;
            c1921093p.A02 = null;
            c1921093p.A01 = null;
            synchronized (c8dy) {
                c8dy.A00.add(c1921093p);
            }
        }
    }

    public void A0K(List list) {
        boolean zA1W;
        if (this.A0H.A01.BXU(99)) {
            C8DZ c8dz = this.A06;
            synchronized (c8dz) {
                zA1W = C18O.A1W(c8dz.A00, C0RG.A01);
            }
            if (zA1W) {
                A01();
                synchronized (c8dz) {
                    AnonymousClass066.A07(AbstractC93744aC.A1X(c8dz.A00, C0RG.A00), "Waiting for output from paused state");
                    c8dz.A00 = C0RG.A0C;
                }
                C9C7 c9c7 = new C9C7();
                c9c7.A01 = 1;
                c9c7.A00 = 1;
                this.A08 = c9c7;
                ArrayList arrayListA0u = AnonymousClass001.A0u(1);
                arrayListA0u.add(c9c7);
                A0K(arrayListA0u);
            }
        }
        A0B(this, list);
        C174578Db c174578Db = this.A0P;
        AnonymousClass066.A06(AnonymousClass001.A1S(list), "Passed null outputs to renderpass add");
        for (Object obj : list) {
            ArrayList arrayList = c174578Db.A02;
            if (!arrayList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        Collections.sort(c174578Db.A02, new C187428rm(c174578Db, 4));
        A0E("media_pipeline_add_output");
    }

    public void A0L(List list) {
        A0E("media_pipeline_remove_output");
        A0A(this, list);
        C174578Db c174578Db = this.A0P;
        AnonymousClass066.A06(AnonymousClass001.A1S(list), "Passed null outputs to renderpass remove");
        c174578Db.A02.removeAll(list);
        for (Object obj : list) {
            if (obj != null) {
                this.A0f.remove(obj);
            }
        }
    }

    public void A0M(List list) {
        ArrayList arrayList = this.A0P.A01;
        A0D(null, arrayList);
        C8DD c8dd = this.A0J;
        c8dd.A04(list);
        c8dd.A05(arrayList);
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        for (InterfaceC22239AiJ interfaceC22239AiJ : this.A0K.A02) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C8DG c8dg = (C8DG) it.next();
                C8F7 c8f7ApW = interfaceC22239AiJ.ApW();
                C8DH c8dh = c8dg.A05;
                if (c8dh != null && c8dh.BXm(c8f7ApW)) {
                    arrayList2.add(c8dh);
                }
            }
            interfaceC22239AiJ.D3r(arrayList2);
        }
        InterfaceC56158Rwx interfaceC56158Rwx = this.A0X;
        A0D(interfaceC56158Rwx, arrayList);
        A02();
        C8FF.A01(interfaceC56158Rwx, "RenderThreadManager", c8dd.A01(), hashCode());
    }
}
