package com.facebook.rsys.litecamera;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import com.facebook.rsys.camera.gen.CameraApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C51666OxJ;
import p000X.C51678OxX;
import p000X.C53471QIv;
import p000X.C53777Qau;
import p000X.C55039RYc;
import p000X.C55153RbJ;
import p000X.C9U6;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC55901Rs3;
import p000X.InterfaceC56145Rwk;
import p000X.InterfaceC56146Rwl;
import p000X.P3F;
import p000X.QK6;
import p000X.QPU;
import p000X.QZ1;
import p000X.R7L;
import p000X.RP4;
import p000X.RP5;
import p000X.RY0;
import p000X.RunnableC54902RSb;

/* loaded from: classes10.dex */
public class LiteCameraProxy extends C9U6 {
    public int A00;
    public int A01;
    public int A02;
    public QPU A03;
    public CameraApi A04;
    public String A05;
    public List A06;
    public InterfaceC12750aj A07;
    public InterfaceC12750aj A08;
    public QZ1 A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public volatile boolean A0E;

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public ArrayList createAvailableCameras() {
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras > 0) {
            arrayListA0u.add(com.facebook.rsys.camera.gen.Camera.FRONT_FACING_CAMERA);
            if (numberOfCameras > 1) {
                arrayListA0u.add(com.facebook.rsys.camera.gen.Camera.BACK_FACING_CAMERA);
            }
        }
        return arrayListA0u;
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void release() {
        if (this.A0E) {
            return;
        }
        C53471QIv.A00(this).destroy();
        this.A0E = true;
        this.A07 = new C55039RYc(this);
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setApi(CameraApi cameraApi) {
        AnonymousClass066.A00(cameraApi);
        this.A04 = cameraApi;
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setCamera(com.facebook.rsys.camera.gen.Camera camera) {
        if (camera == null || camera.identifier.equals(this.A05)) {
            return;
        }
        C53471QIv.A00(this).A06();
        this.A05 = camera.identifier;
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setCameraMode(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setCameraOn(boolean z, int i) throws InterruptedException {
        C53471QIv c53471QIv = (C53471QIv) this.A07.get();
        if (!z) {
            c53471QIv.A00.pause();
            R7L r7lA00 = C53471QIv.A00(this);
            Iterator it = this.A06.iterator();
            while (it.hasNext()) {
                r7lA00.A0B((InterfaceC55901Rs3) it.next());
            }
            QZ1 qz1 = this.A09;
            if (qz1 != null) {
                Logging.m493d("SurfaceTextureHelper", "stopListening()");
                Handler handler = qz1.A05;
                handler.removeCallbacks(qz1.A06);
                ThreadUtils.invokeAtFrontUninterruptibly(handler, new RP4(qz1));
                ((C53471QIv) this.A07.get()).A01.CpJ(this.A09.A04);
                QZ1 qz12 = this.A09;
                Logging.m493d("SurfaceTextureHelper", "dispose()");
                ThreadUtils.invokeAtFrontUninterruptibly(qz12.A05, new RP5(qz12));
                this.A09 = null;
            } else {
                R7L.A00(C53471QIv.A00(this));
            }
            CameraApi cameraApi = this.A04;
            if (cameraApi != null) {
                cameraApi.setCameraState(0);
                return;
            }
            return;
        }
        R7L r7l = c53471QIv.A00;
        C51678OxX c51678OxX = (C51678OxX) R7L.A00(r7l);
        if (!c51678OxX.A0T && c51678OxX.A0S) {
            C18960nH.A0F("LiteCameraProxy", "enableCamera called with an already enabled camera");
            return;
        }
        CameraApi cameraApi2 = this.A04;
        if (cameraApi2 != null) {
            cameraApi2.setCameraState(1);
        }
        R7L r7lA002 = C53471QIv.A00(this);
        Iterator it2 = this.A06.iterator();
        while (it2.hasNext()) {
            r7lA002.A0A((InterfaceC55901Rs3) it2.next());
        }
        r7l.A07(this.A00 != -1 ? 0 : this.A05.equals(com.facebook.rsys.camera.gen.Camera.FRONT_FACING_CAMERA.identifier));
        r7l.resume();
        R7L.A00(C53471QIv.A00(this));
        if (this.A09 == null) {
            QK6 qk6 = new QK6();
            Handler handlerA0A = AnonymousClass001.A0A(AbstractC50864Ofz.A0V("rsys_litecamera_capture"));
            QZ1 qz13 = (QZ1) ThreadUtils.invokeAtFrontUninterruptibly(handlerA0A, new RY0(qk6, handlerA0A, null, "rsys_litecamera_capture", 1));
            this.A09 = qz13;
            qz13.A02(this.A02, this.A01);
            QZ1 qz14 = this.A09;
            C55153RbJ c55153RbJ = new C55153RbJ(this);
            if (qz14.A09 != null || qz14.A0A != null) {
                throw AnonymousClass001.A0P("SurfaceTextureHelper listener has already been set.");
            }
            qz14.A0A = c55153RbJ;
            qz14.A05.post(qz14.A06);
            QZ1 qz15 = this.A09;
            qz15.A05.post(new RunnableC54902RSb(qz15, 0));
            ((C53471QIv) this.A07.get()).A01.A7F(this.A09.A04);
            InterfaceC56146Rwl interfaceC56146Rwl = ((C53471QIv) this.A07.get()).A01;
            SurfaceTexture surfaceTexture = this.A09.A04;
            boolean z2 = !this.A0A;
            C24750yX.A0G(surfaceTexture, 0);
            C53777Qau c53777Qau = (C53777Qau) ((C51666OxJ) interfaceC56146Rwl).A04.get(surfaceTexture);
            if (c53777Qau != null) {
                c53777Qau.A0E = z2;
            }
        }
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setTargetCaptureResolution(int i, int i2) {
        this.A03.A01(Math.max(i, i2));
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public int setTargetCaptureSettings(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.facebook.rsys.camera.gen.CameraProxy
    public void setTargetFps(int i) {
        if (this.A0D) {
            R7L r7lA00 = C53471QIv.A00(this);
            P3F p3f = InterfaceC56145Rwk.A00;
            if (r7lA00.A00.BVx(p3f)) {
                ((InterfaceC56145Rwk) R7L.A02(C53471QIv.A00(this), p3f)).D5E(i);
            }
        }
    }
}
