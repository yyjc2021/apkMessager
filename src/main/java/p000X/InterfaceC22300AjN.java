package p000X;

import android.content.Intent;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.AjN, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC22300AjN extends InterfaceC22250AiV, RtcCameraViewCoordinator {
    @Override // p000X.InterfaceC22250AiV
    Integer Adc();

    @Override // p000X.InterfaceC22250AiV
    InterfaceC22260Aig Al9();

    void CxE(int i, Intent intent);

    void D0y(String str);

    void D1C(InterfaceC22235AiE interfaceC22235AiE);

    void D4F(InterfaceC22092Afa interfaceC22092Afa);

    void DE5(int i);

    @Override // p000X.InterfaceC22250AiV
    ListenableFuture DEN(C4LW c4lw);

    @Override // p000X.InterfaceC22250AiV
    void destroy();

    void pause();

    @Override // p000X.InterfaceC22250AiV
    void start();

    @Override // p000X.InterfaceC22250AiV
    void stop();
}
