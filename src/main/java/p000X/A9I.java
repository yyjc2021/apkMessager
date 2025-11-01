package p000X;

import com.facebook.cameracore.camerasdk.common.CameraStateException;

/* loaded from: classes5.dex */
public final class A9I implements InterfaceC21927Acl {
    public final /* synthetic */ A6J A00;

    public A9I(A6J a6j) {
        this.A00 = a6j;
    }

    @Override // p000X.InterfaceC21927Acl
    public void Bsk(CameraStateException cameraStateException) {
        InterfaceC22158Agm interfaceC22158Agm = this.A00.A0A;
        if (interfaceC22158Agm != null) {
            interfaceC22158Agm.onError(cameraStateException);
        }
    }
}
