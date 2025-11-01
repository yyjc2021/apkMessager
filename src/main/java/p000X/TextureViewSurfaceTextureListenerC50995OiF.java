package p000X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;

/* renamed from: X.OiF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class TextureViewSurfaceTextureListenerC50995OiF implements TextureView.SurfaceTextureListener {
    public SurfaceTexture A00;
    public Surface A01;
    public boolean A02;
    public final C50905Ogl A03;
    public final InterfaceC55869RrO A04;
    public final C50968Oho A05;
    public final InterfaceC55969RtS A06;
    public final Handler A07;
    public final TextureView A08;
    public final C50968Oho A09;
    public final InterfaceC56178RxI A0A;

    public TextureViewSurfaceTextureListenerC50995OiF(Handler handler, TextureView textureView, C50905Ogl c50905Ogl, InterfaceC55869RrO interfaceC55869RrO, C50968Oho c50968Oho, InterfaceC56178RxI interfaceC56178RxI) {
        this.A04 = interfaceC55869RrO;
        this.A05 = c50968Oho;
        this.A06 = interfaceC56178RxI;
        this.A03 = c50905Ogl;
        this.A09 = c50968Oho;
        this.A08 = textureView;
        this.A07 = handler;
        this.A0A = interfaceC56178RxI;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface;
        SurfaceTexture surfaceTexture2;
        C24750yX.A0G(surfaceTexture, 0);
        if (this.A09.A0Y && (surfaceTexture2 = this.A00) != null) {
            try {
                this.A08.setSurfaceTexture(surfaceTexture2);
                this.A0A.CYp();
                this.A00 = null;
                this.A07.post(new ROG(surfaceTexture));
                return;
            } catch (IllegalArgumentException e) {
                this.A0A.CYq(e);
            }
        }
        this.A00 = null;
        InterfaceC55871RrQ interfaceC55871RrQ = this.A05.A03;
        if (interfaceC55871RrQ != null) {
            interfaceC55871RrQ.CzZ(surfaceTexture, i, i2);
            surface = interfaceC55871RrQ.AKV();
        } else {
            surface = new Surface(surfaceTexture);
        }
        this.A01 = surface;
        this.A06.CYm(surfaceTexture, surface, i, i2);
        this.A04.D56(surface);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        if (r5.A00 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r2.A0Y == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C50968Oho c50968Oho;
        C24750yX.A0G(surfaceTexture, 0);
        C50968Oho c50968Oho2 = this.A09;
        boolean z = c50968Oho2.A0T;
        boolean z2 = c50968Oho2.A0W;
        if (!z) {
            if (z2 || c50968Oho2.A07) {
                if (c50968Oho2.A0V) {
                    c50968Oho2.A0W = false;
                }
            }
            this.A06.CYn(surfaceTexture, this.A01);
            c50968Oho = this.A05;
            c50968Oho.A03 = null;
            RunnableC54946RTz runnableC54946RTz = new RunnableC54946RTz(surfaceTexture, this.A01, this);
            if (c50968Oho.A0e) {
            }
            this.A01 = null;
            return false;
        }
        if (!z2) {
            if (c50968Oho2.A07) {
            }
            this.A06.CYn(surfaceTexture, this.A01);
            c50968Oho = this.A05;
            c50968Oho.A03 = null;
            RunnableC54946RTz runnableC54946RTz2 = new RunnableC54946RTz(surfaceTexture, this.A01, this);
            if (c50968Oho.A0e) {
                this.A04.Cn4(null);
                runnableC54946RTz2.run();
            } else {
                boolean z3 = c50968Oho.A0A;
                InterfaceC55869RrO interfaceC55869RrO = this.A04;
                if (z3) {
                    interfaceC55869RrO.Cn4(new ROF(runnableC54946RTz2));
                } else {
                    interfaceC55869RrO.Cn4(runnableC54946RTz2);
                }
            }
            this.A01 = null;
            return false;
        }
        this.A0A.CYr(this.A01);
        this.A00 = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C24750yX.A0G(surfaceTexture, 0);
        InterfaceC55871RrQ interfaceC55871RrQ = this.A05.A03;
        if (interfaceC55871RrQ != null) {
            interfaceC55871RrQ.CIu(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C50990OiA c50990OiA;
        C24750yX.A0G(surfaceTexture, 0);
        if (!this.A02) {
            this.A02 = true;
            this.A06.C9H(surfaceTexture, this.A01);
        }
        this.A06.onSurfaceTextureUpdated(surfaceTexture);
        C50905Ogl c50905Ogl = this.A03;
        if (!c50905Ogl.A0O.A06 || (c50990OiA = c50905Ogl.A07) == null) {
            return;
        }
        synchronized (c50990OiA) {
            if (c50990OiA.A02.enableBlackscreenDetector) {
                c50990OiA.A05 = SystemClock.elapsedRealtime();
            }
        }
    }
}
