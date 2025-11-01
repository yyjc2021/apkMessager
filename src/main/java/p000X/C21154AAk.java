package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.audiograph.AudioGraphClientProvider;
import com.facebook.scaledtextureview.ScaledTextureView;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.AAk */
/* loaded from: classes5.dex */
public final class C21154AAk implements InterfaceC22300AjN {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC22300AjN A02;

    @Override // p000X.InterfaceC22250AiV
    public void AEn() {
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public Integer Adc() {
        return this.A02.Adc();
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public InterfaceC22260Aig Al9() {
        return this.A02.Al9();
    }

    @Override // p000X.InterfaceC22250AiV
    public Object BKT(View view) {
        return null;
    }

    @Override // p000X.InterfaceC22250AiV
    public /* synthetic */ boolean Bch() {
        return false;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void CwQ(AudioGraphClientProvider audioGraphClientProvider) {
        this.A02.CwQ(audioGraphClientProvider);
    }

    @Override // p000X.InterfaceC22300AjN
    public void CxE(int i, Intent intent) {
        this.A02.CxE(i, intent);
    }

    @Override // p000X.InterfaceC22250AiV
    public void Cye(ScaledTextureView scaledTextureView) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void D0y(String str) {
        this.A02.D0y(str);
    }

    @Override // p000X.InterfaceC22300AjN
    public void D1C(InterfaceC22235AiE interfaceC22235AiE) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void D3U(C201209gf c201209gf) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void D4F(InterfaceC22092Afa interfaceC22092Afa) {
    }

    @Override // p000X.InterfaceC22300AjN
    public void DE5(int i) {
        this.A02.DE5(i);
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public ListenableFuture DEN(C4LW c4lw) {
        return this.A02.DEN(null);
    }

    @Override // p000X.InterfaceC22250AiV
    public void DHn(int i) {
    }

    @Override // p000X.InterfaceC22250AiV
    public void DIz(int i) {
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public void destroy() {
        this.A02.destroy();
    }

    @Override // p000X.InterfaceC22300AjN
    public void pause() {
        this.A02.pause();
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public void start() {
        this.A02.start();
    }

    @Override // p000X.InterfaceC22300AjN, p000X.InterfaceC22250AiV
    public void stop() {
        this.A02.stop();
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ void suggestTargetFps(FbUserSession fbUserSession, int i) {
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public /* synthetic */ int suggestVideoCaptureSettings(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator
    public void suggestVideoResolution(int i, int i2) {
    }
}
