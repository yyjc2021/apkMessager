package com.facebook.wearable.common.comms.hera.host.camera.core;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C51793P2y;
import p000X.InterfaceC55685Rmm;
import p000X.R6C;
import p000X.R6Z;

/* loaded from: classes10.dex */
public final class HeraHostCameraSurfaceAdapter {
    public R6C glInput;
    public final int height;
    public final IHeraHost heraHost;
    public Surface surface;
    public final int width;

    public HeraHostCameraSurfaceAdapter(IHeraHost iHeraHost) {
        C24750yX.A0G(iHeraHost, 1);
        this.heraHost = iHeraHost;
        this.width = 720;
        this.height = 1280;
        initNewSurface();
    }

    public final R6C getGlInput() {
        R6C r6c = this.glInput;
        if (r6c != null) {
            return r6c;
        }
        C24750yX.A0O("glInput");
        throw C0RU.createAndThrow();
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void initNewSurface() {
        R6Z r6z = new R6Z();
        int i = this.width;
        int i2 = this.height;
        SurfaceTexture surfaceTextureA00 = r6z.A04;
        if (surfaceTextureA00 == null) {
            surfaceTextureA00 = R6Z.A00(r6z);
        }
        surfaceTextureA00.setDefaultBufferSize(i, i2);
        this.glInput = C51793P2y.A00(r6z);
        IHeraHost iHeraHost = this.heraHost;
        SurfaceTexture surfaceTextureA002 = r6z.A04;
        if (surfaceTextureA002 == null) {
            surfaceTextureA002 = R6Z.A00(r6z);
        }
        Surface surface = new Surface(surfaceTextureA002);
        this.surface = surface;
        iHeraHost.setCameraOutputSurface(surface, this.width, this.height);
    }

    public final void release() {
        this.heraHost.setCameraOutputSurface(null, 0, 0);
        getGlInput().D1y(new InterfaceC55685Rmm() { // from class: com.facebook.wearable.common.comms.hera.host.camera.core.HeraHostCameraSurfaceAdapter.release.1
            @Override // p000X.InterfaceC55685Rmm
            public final void onFrameAvailable() {
            }
        });
        getGlInput().AO1();
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
    }
}
