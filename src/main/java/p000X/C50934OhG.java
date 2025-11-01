package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import redex.C$StoreFenceHelper;

/* renamed from: X.OhG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50934OhG implements InterfaceC56095Rvk {
    public C51016Oia A00;
    public TextureViewSurfaceTextureListenerC50995OiF A01;
    public TextureView A02;
    public final Handler A03;
    public final InterfaceC162837jT A04;
    public final C50968Oho A05;
    public final C50918Oh0 A06;
    public final InterfaceC56176RxG A07;

    public C50934OhG(Handler handler, InterfaceC162837jT interfaceC162837jT, C50968Oho c50968Oho, C50918Oh0 c50918Oh0, InterfaceC56176RxG interfaceC56176RxG) {
        this.A05 = c50968Oho;
        this.A07 = interfaceC56176RxG;
        this.A04 = interfaceC162837jT;
        this.A03 = handler;
        this.A06 = c50918Oh0;
    }

    @Override // p000X.InterfaceC56095Rvk
    public void A9M(C133586Pj c133586Pj) {
        this.A00 = c133586Pj.A06;
    }

    @Override // p000X.InterfaceC56095Rvk
    public View ALO(Context context, ViewGroup viewGroup, C50905Ogl c50905Ogl, InterfaceC55869RrO interfaceC55869RrO) {
        InterfaceC56176RxG interfaceC56176RxG = this.A07;
        interfaceC56176RxG.Ce9();
        C50968Oho c50968Oho = this.A05;
        if (!c50968Oho.A0Y || this.A04 != null) {
            this.A02 = null;
        }
        TextureView textureViewBlN = this.A02;
        if (textureViewBlN == null) {
            InterfaceC162837jT interfaceC162837jT = this.A04;
            textureViewBlN = interfaceC162837jT != null ? interfaceC162837jT.BlN(false) : new TextureView(context);
        }
        if (this.A02 != null) {
            C51016Oia c51016Oia = this.A00;
            if (c51016Oia != null) {
                c51016Oia.release();
            }
            c50905Ogl.A06();
            return textureViewBlN;
        }
        this.A02 = textureViewBlN;
        TextureViewSurfaceTextureListenerC50995OiF textureViewSurfaceTextureListenerC50995OiF = new TextureViewSurfaceTextureListenerC50995OiF(this.A03, textureViewBlN, c50905Ogl, interfaceC55869RrO, c50968Oho, interfaceC56176RxG);
        this.A01 = textureViewSurfaceTextureListenerC50995OiF;
        textureViewBlN.setSurfaceTextureListener(textureViewSurfaceTextureListenerC50995OiF);
        C51016Oia c51016Oia2 = this.A00;
        if (c51016Oia2 != null) {
            textureViewBlN.setSurfaceTexture(c51016Oia2);
            Surface surface = c51016Oia2.A00;
            C24750yX.A0C(surface);
            textureViewSurfaceTextureListenerC50995OiF.A01 = surface;
            textureViewSurfaceTextureListenerC50995OiF.A06.Cee(surface);
            this.A00 = null;
        }
        return textureViewBlN;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50968Oho Afk() {
        return this.A05;
    }

    @Override // p000X.InterfaceC56095Rvk
    public Surface Aqd() {
        TextureViewSurfaceTextureListenerC50995OiF textureViewSurfaceTextureListenerC50995OiF = this.A01;
        if (textureViewSurfaceTextureListenerC50995OiF != null) {
            return textureViewSurfaceTextureListenerC50995OiF.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C50918Oh0 Aqe() {
        return this.A06;
    }

    @Override // p000X.InterfaceC56095Rvk
    public C53680QWn B6K() {
        return new C53680QWn(this.A05);
    }

    @Override // p000X.InterfaceC56095Rvk
    public /* bridge */ /* synthetic */ InterfaceC55543RkC BHI() {
        TextureViewSurfaceTextureListenerC50995OiF textureViewSurfaceTextureListenerC50995OiF = this.A01;
        if (textureViewSurfaceTextureListenerC50995OiF == null) {
            return null;
        }
        SurfaceTexture surfaceTexture = textureViewSurfaceTextureListenerC50995OiF.A00;
        Surface surface = textureViewSurfaceTextureListenerC50995OiF.A01;
        if (surfaceTexture == null || surface == null) {
            return null;
        }
        R9I r9i = new R9I();
        r9i.A00 = surfaceTexture;
        r9i.A01 = surface;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r9i;
    }

    @Override // p000X.InterfaceC56095Rvk
    public boolean BXk() {
        return true;
    }

    @Override // p000X.InterfaceC56095Rvk
    public void C0E() {
        this.A07.CeG();
    }

    @Override // p000X.InterfaceC56095Rvk
    public void COs() {
        if (this.A05.A0R) {
            TextureView textureView = this.A02;
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
            }
            this.A01 = null;
        }
    }

    @Override // p000X.InterfaceC56095Rvk
    public /* synthetic */ void Cdp(int i, int i2) {
    }
}
