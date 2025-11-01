package p000X;

import android.graphics.RectF;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import java.io.File;
import java.util.List;

/* loaded from: classes10.dex */
public final class R2F implements InterfaceC56116RwG {
    public SurfaceView A00;
    public TextureView A01;
    public C8D2 A02;
    public C174378Ce A03;
    public TGW A04;
    public InterfaceC56158Rwx A05;
    public InterfaceC55821RqH A06;
    public boolean A07;
    public volatile InterfaceC55624Rlm A08;
    public volatile boolean A09;

    public static void A00(View view, R2F r2f) {
        TGW tgwA0A = r2f.A02.A0A(view);
        r2f.A04 = tgwA0A;
        r2f.CvV(new AHK(tgwA0A));
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            view.post(new RQ8(view, r2f));
        } else {
            r2f.A03 = new C174378Ce(view.getWidth(), view.getHeight());
        }
    }

    public void A01(TextureView textureView) {
        TextureView textureView2 = this.A01;
        if (textureView2 == null || textureView == null || textureView2 != textureView) {
            return;
        }
        this.A02.A0K(textureView2);
        this.A01 = null;
        this.A00 = null;
        this.A04 = null;
        this.A03 = null;
    }

    @Override // p000X.InterfaceC56116RwG
    public void CvV(InterfaceC55820RqG interfaceC55820RqG) {
        this.A02.A0N(interfaceC55820RqG);
    }

    @Override // p000X.InterfaceC56116RwG
    public void CvW(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        this.A02.A0O(interfaceC55820RqG, interfaceC55821RqH);
    }

    @Override // p000X.InterfaceC55623Rll
    public void Cyg(List list) {
        this.A02.A0P(list);
    }

    @Override // p000X.InterfaceC56116RwG
    public void Cyj(View view, boolean z) {
        C8D2 c8d2 = this.A02;
        Object obj = c8d2.A0k.get(view);
        if (obj != null) {
            C8DP.A00(c8d2.A0b, obj, z ? 34 : 35);
        }
    }

    @Override // p000X.InterfaceC56116RwG
    public void Cz4(InterfaceC55624Rlm interfaceC55624Rlm) {
        this.A08 = interfaceC55624Rlm;
    }

    @Override // p000X.InterfaceC56116RwG
    public void D07(RectF rectF) {
        C8DP.A00(this.A02.A0b, rectF, 28);
    }

    @Override // p000X.InterfaceC56116RwG
    public void D4C(int i) {
        C8DP.A00(this.A02.A0b, Integer.valueOf(i), 29);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC56116RwG
    public void D6I(InterfaceC22256Aic interfaceC22256Aic) {
        C8D2 c8d2 = this.A02;
        c8d2.A0I = C0RG.A0N;
        c8d2.A0L(interfaceC22256Aic instanceof A6J ? (A6J) interfaceC22256Aic : null, interfaceC22256Aic);
    }

    @Override // p000X.InterfaceC56116RwG
    public void D6a(SurfaceView surfaceView) {
        SurfaceView surfaceView2 = this.A00;
        if (surfaceView2 != surfaceView) {
            if (surfaceView2 != null) {
                this.A02.A0K(surfaceView2);
                this.A01 = null;
                this.A00 = null;
                this.A04 = null;
                this.A03 = null;
            }
            A01(this.A01);
            C8D2.A01(surfaceView, this.A02);
            this.A00 = surfaceView;
            A00(surfaceView, this);
        }
    }

    @Override // p000X.InterfaceC56116RwG
    public void DEj(RectF rectF, InterfaceC22296AjJ interfaceC22296AjJ, C174378Ce c174378Ce, File file) {
        C174378Ce c174378Ce2 = c174378Ce;
        C8D2 c8d2 = this.A02;
        c8d2.A0E();
        if (c174378Ce == null) {
            c174378Ce2 = this.A03;
        }
        c8d2.A0I(rectF, interfaceC22296AjJ, c174378Ce2, file, true, true);
    }

    @Override // p000X.InterfaceC56116RwG
    public void DHA() {
        this.A08 = null;
    }

    @Override // p000X.InterfaceC56116RwG
    public void destroy() {
        this.A07 = false;
        this.A08 = null;
        this.A02.A0C();
    }

    @Override // p000X.InterfaceC56116RwG
    public void pause() {
        C8D2 c8d2 = this.A02;
        InterfaceC22205Ahf interfaceC22205Ahf = c8d2.A0g;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.DGv(this.A06, C8F8.A0D);
        }
        c8d2.A0D();
        if (this.A07) {
            this.A05.Bgc(23, 0);
        }
        this.A07 = false;
    }

    @Override // p000X.InterfaceC56116RwG
    public void resume() {
        if (!this.A07) {
            this.A05.Bgc(20, 0);
        }
        this.A07 = true;
        C8D2 c8d2 = this.A02;
        c8d2.A0E();
        this.A09 = false;
        InterfaceC22205Ahf interfaceC22205Ahf = c8d2.A0g;
        if (interfaceC22205Ahf != null) {
            interfaceC22205Ahf.CmM(this.A06, C8F8.A0D);
        }
    }
}
