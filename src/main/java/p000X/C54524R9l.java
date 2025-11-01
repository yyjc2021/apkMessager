package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.R9l */
/* loaded from: classes10.dex */
public final class C54524R9l implements InterfaceC56095Rvk {
    public Handler A00;
    public SurfaceControl A01;
    public SurfaceView A02;
    public C50968Oho A03;
    public C50918Oh0 A04;
    public InterfaceC56175RxF A05;
    public InterfaceC55712RnD A06;
    public P5u A07;
    public Surface A08;
    public SurfaceControl A09;

    public static final /* synthetic */ Surface A01(C54524R9l c54524R9l) {
        C02M.A05("GrootControlSurfaceViewControllerImpl.resetSurfaceControl", 943133924);
        try {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName(AbstractC165617oR.A0v(c54524R9l)).setBufferSize(0, 0).build();
            C24750yX.A0C(surfaceControlBuild);
            P5u p5u = c54524R9l.A07;
            if (p5u != null) {
                p5u.A05(surfaceControlBuild);
            }
            c54524R9l.A01 = surfaceControlBuild;
            Surface surface = new Surface(surfaceControlBuild);
            C02M.A00(-537567321);
            return surface;
        } catch (Throwable th) {
            C02M.A00(448766684);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56095Rvk
    public void A9M(C133586Pj c133586Pj) {
        Surface surface;
        SurfaceControl surfaceControlA01;
        R9J r9j = c133586Pj.A07;
        if (r9j == null || (surface = r9j.A00) == null || !surface.isValid() || (surfaceControlA01 = r9j.A01()) == null || !surfaceControlA01.isValid()) {
            return;
        }
        this.A08 = surface;
        this.A09 = surfaceControlA01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x0093, code lost:
    
        r1 = (android.view.SurfaceView) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0099, code lost:
    
        p000X.C02M.A00(-1618032267);
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00c2 A[Catch: all -> 0x014c, TryCatch #2 {all -> 0x014c, blocks: (B:120:0x0068, B:122:0x006c, B:123:0x0074, B:125:0x007a, B:132:0x0099, B:135:0x00a9, B:137:0x00ad, B:138:0x00b2, B:133:0x00a0, B:140:0x00bb, B:141:0x00c1, B:142:0x00c2, B:144:0x00c8, B:145:0x00cd, B:146:0x00d4, B:126:0x0083, B:128:0x008b, B:130:0x0093, B:131:0x0096), top: B:181:0x0068, outer: #0, inners: #1 }] */
    @Override // p000X.InterfaceC56095Rvk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View ALO(Context context, ViewGroup viewGroup, C50905Ogl c50905Ogl, InterfaceC55869RrO interfaceC55869RrO) {
        C03R c03rA13;
        int i;
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        P5u p5u;
        Surface surface;
        SurfaceControl surfaceControl;
        int i2 = 0;
        C02M.A05("GrootControlSurfaceViewControllerImpl.createPlayerViewForAttach", -1037681619);
        try {
            InterfaceC56175RxF interfaceC56175RxF = this.A05;
            if (interfaceC56175RxF != null) {
                interfaceC56175RxF.Ce9();
            }
            C50968Oho c50968Oho = this.A03;
            if (!c50968Oho.A0Y || ((surfaceControl = this.A01) != null && !surfaceControl.isValid())) {
                this.A02 = null;
                this.A01 = null;
            }
            SurfaceControl surfaceControl2 = this.A09;
            if (surfaceControl2 == null || !surfaceControl2.isValid() || (surface = this.A08) == null || !surface.isValid()) {
                this.A08 = null;
                this.A09 = null;
            }
            SurfaceControl surfaceControlBuild = this.A01;
            if (surfaceControlBuild == null && (surfaceControlBuild = this.A09) == null) {
                surfaceControlBuild = new SurfaceControl.Builder().setName(AbstractC165617oR.A0v(this)).setBufferSize(0, 0).build();
                C24750yX.A0C(surfaceControlBuild);
            }
            C02M.A05("GrootControlSurfaceViewControllerImpl.obtainSurfaceView", -247794864);
            try {
                SurfaceView surfaceView3 = this.A02;
                if (surfaceView3 != null) {
                    c03rA13 = AbstractC22357AkI.A13(surfaceView3, true);
                    i = -1719204487;
                } else {
                    C50968Oho c50968Oho2 = this.A03;
                    if (c50968Oho2.A0Q) {
                        C02M.A05("GrootControlSurfaceViewControllerImpl.findExistingSurfaceViewFromParent", -93205086);
                        try {
                            int childCount = viewGroup.getChildCount();
                            while (true) {
                                if (i2 >= childCount) {
                                    C02M.A00(172628157);
                                    surfaceView = null;
                                    break;
                                }
                                View childAt = viewGroup.getChildAt(i2);
                                if (childAt instanceof SurfaceView) {
                                    break;
                                }
                                i2++;
                            }
                            if (surfaceView != null) {
                                if (surfaceView instanceof C46450M1y) {
                                    this.A06 = (InterfaceC55712RnD) surfaceView;
                                }
                                c03rA13 = AbstractC22357AkI.A13(surfaceView, true);
                                i = 1176230993;
                            } else {
                                InterfaceC55712RnD smw = c50968Oho2.A0J ? new SMW(context) : new C46450M1y(context);
                                this.A06 = smw;
                                c03rA13 = AbstractC22357AkI.A13(smw, true);
                                i = 862236913;
                            }
                        } catch (Throwable th) {
                            C02M.A00(39787684);
                            throw th;
                        }
                    }
                }
                C02M.A00(i);
                SurfaceView surfaceView4 = (SurfaceView) c03rA13.first;
                boolean zA1U = AnonymousClass001.A1U(c03rA13.second);
                if (this.A02 == null || c50968Oho.A09) {
                    this.A02 = surfaceView4;
                    P5u p5u2 = new P5u(this.A00, surfaceControlBuild, surfaceView4, interfaceC55869RrO, c50968Oho, this.A06, interfaceC56175RxF);
                    p5u2.A00 = this.A08;
                    if (zA1U) {
                        surfaceView4.getHolder().addCallback(p5u2);
                    }
                    if (Build.VERSION.SDK_INT >= 34 && (surfaceView2 = this.A02) != null) {
                        surfaceView2.setSurfaceLifecycle(c50968Oho.A01);
                    }
                    this.A07 = p5u2;
                } else {
                    Handler handler = this.A00;
                    if (handler != null) {
                        handler.post(new ROC(this));
                    }
                    c50905Ogl.A06();
                }
                this.A09 = null;
                this.A08 = null;
                this.A01 = surfaceControlBuild;
                if (c50968Oho.A0P && (p5u = this.A07) != null) {
                    p5u.A02 = new C50888OgQ(this, 40);
                }
                C02M.A00(-146537535);
                return surfaceView4;
            } catch (Throwable th2) {
                C02M.A00(1061781181);
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(933992274);
            throw th3;
        }
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50968Oho Afk() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56095Rvk
    public Surface Aqd() {
        P5u p5u = this.A07;
        if (p5u != null) {
            return ((SurfaceHolderCallbackC54152QxE) p5u).A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50918Oh0 Aqe() {
        return this.A04;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C53680QWn B6K() {
        return new C53680QWn(this.A03);
    }

    @Override // p000X.InterfaceC56095Rvk
    public InterfaceC55543RkC BHI() {
        Surface surface;
        SurfaceControl surfaceControl = this.A01;
        P5u p5u = this.A07;
        if (p5u == null || (surface = ((SurfaceHolderCallbackC54152QxE) p5u).A00) == null) {
            return null;
        }
        return new R9J(surface, surfaceControl);
    }

    @Override // p000X.InterfaceC56095Rvk
    public boolean BXk() {
        return false;
    }

    @Override // p000X.InterfaceC56095Rvk
    public void C0E() {
        P5u p5u;
        C50968Oho c50968Oho = this.A03;
        if (c50968Oho.A0C && (p5u = this.A07) != null) {
            p5u.A04();
        }
        InterfaceC56175RxF interfaceC56175RxF = this.A05;
        if (interfaceC56175RxF != null) {
            interfaceC56175RxF.CeG();
        }
        if (c50968Oho.A0W || c50968Oho.A07) {
            return;
        }
        this.A07 = null;
        this.A01 = null;
    }

    @Override // p000X.InterfaceC56095Rvk
    public void COs() {
        if (this.A03.A0D) {
            P5u p5u = this.A07;
            if (p5u != null) {
                p5u.A04();
            }
            this.A07 = null;
            this.A01 = null;
        }
    }

    @Override // p000X.InterfaceC56095Rvk
    public void Cdp(int i, int i2) {
        P5u p5u = this.A07;
        if (p5u != null) {
            P5u.A02(p5u, Double.valueOf(i / i2), ((SurfaceHolderCallbackC54152QxE) p5u).A02.A05);
        }
    }
}
