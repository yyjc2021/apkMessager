package p000X;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;

/* renamed from: X.9CB */
/* loaded from: classes5.dex */
public final class C9CB extends AbstractC190668yN implements InterfaceC22299AjM, InterfaceC22298AjL {
    public int A00;
    public int A01;
    public SurfaceTexture A03;
    public QPw A04;
    public Surface A05;
    public InterfaceC55907Rs9 A06;
    public final InterfaceC22211Aho A07;
    public final boolean A0A;
    public final float[] A0B = new float[16];
    public final C8DF A08 = new C8DF();
    public long A02 = 0;
    public final C8D8 A09 = new C8D8(false);

    public C9CB(InterfaceC22211Aho interfaceC22211Aho, InterfaceC55907Rs9 interfaceC55907Rs9, int i, int i2, boolean z) {
        this.A01 = i;
        this.A00 = i2;
        this.A07 = interfaceC22211Aho;
        this.A06 = interfaceC55907Rs9;
        this.A0A = z;
    }

    @Override // p000X.InterfaceC22299AjM
    public Integer ApZ() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC22252AiY
    public EnumC52169Pdz AtI() {
        return null;
    }

    @Override // p000X.InterfaceC22252AiY
    public String Ax5() {
        return "BurstFramesOutput";
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9j() {
        return new AHI();
    }

    @Override // p000X.InterfaceC22298AjL
    public InterfaceC55820RqG B9k() {
        return new AHJ();
    }

    @Override // p000X.InterfaceC22299AjM
    public int BBr() {
        return 1;
    }

    @Override // p000X.InterfaceC22252AiY
    public C8DT BNO() {
        return C8DT.A02;
    }

    @Override // p000X.InterfaceC22252AiY
    public void BTL(InterfaceC22088AfV interfaceC22088AfV, InterfaceC55638Rm1 interfaceC55638Rm1) {
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A03 = 36197;
        QPw qPw = new QPw(c53901QiH);
        this.A04 = qPw;
        SurfaceTexture surfaceTexture = new SurfaceTexture(qPw.A00);
        this.A03 = surfaceTexture;
        int i = this.A01;
        int i2 = this.A00;
        surfaceTexture.setDefaultBufferSize(i, i2);
        this.A05 = new Surface(this.A03);
        C8D8 c8d8 = this.A09;
        InterfaceC55907Rs9 interfaceC55907Rs9 = this.A06;
        c8d8.CYc(interfaceC55907Rs9);
        this.A07.BTT(interfaceC55638Rm1, interfaceC55907Rs9, i, i2);
        interfaceC22088AfV.DEL(this.A05, this);
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC21931Acq
    public void D3L(long j) {
        this.A02 = j;
    }

    @Override // p000X.InterfaceC22252AiY
    public void destroy() {
        release();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getHeight() {
        return this.A00;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public int getWidth() {
        return this.A01;
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void release() {
        Surface surface = this.A05;
        if (surface != null) {
            surface.release();
            this.A05 = null;
        }
        SurfaceTexture surfaceTexture = this.A03;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.A03 = null;
        }
        QPw qPw = this.A04;
        if (qPw != null) {
            qPw.A01();
            this.A04 = null;
        }
        this.A07.release();
        super.release();
        this.A09.CYe();
    }

    @Override // p000X.AbstractC190668yN, p000X.InterfaceC22252AiY
    public void swapBuffers() {
        super.swapBuffers();
        this.A03.updateTexImage();
        SurfaceTexture surfaceTexture = this.A03;
        float[] fArr = this.A0B;
        surfaceTexture.getTransformMatrix(fArr);
        InterfaceC22211Aho interfaceC22211Aho = this.A07;
        if (interfaceC22211Aho.D7U(this.A02)) {
            if (this.A0A) {
                interfaceC22211Aho.CZU(this.A04, fArr, this.A02);
                return;
            }
            QZg qZg = new QZg(this.A01, this.A00);
            GLES20.glBindFramebuffer(36160, qZg.A00);
            GLES20.glViewport(0, 0, qZg.A02, qZg.A01);
            C8D8 c8d8 = this.A09;
            C8DF c8df = this.A08;
            c8df.A01(this.A04, fArr, null, null, this.A02);
            c8d8.C24(c8df, 0L);
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glBindTexture(3553, 0);
            interfaceC22211Aho.C6t(qZg, this.A02);
        }
    }
}
