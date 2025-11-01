package p000X;

import android.graphics.SurfaceTexture;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes5.dex */
public final class A9B implements InterfaceC22297AjK {
    public final /* synthetic */ FbCameraPhysicalDeviceLifecycleWrapperV2 A00;
    public final /* synthetic */ C53568QOk A01;
    public final /* synthetic */ InterfaceC22158Agm A02;
    public final /* synthetic */ boolean A03;

    public A9B(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        this.A00 = fbCameraPhysicalDeviceLifecycleWrapperV2;
        this.A02 = interfaceC22158Agm;
        this.A01 = c53568QOk;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
        this.A02.C9y();
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A02.onError(th);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008e  */
    @Override // p000X.InterfaceC22158Agm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess() {
        C207269sa c207269sa;
        InterfaceC22253AiZ interfaceC22253AiZAdV;
        C174378Ce c174378Ce;
        FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2 = this.A00;
        C208129uN c208129uN = fbCameraPhysicalDeviceLifecycleWrapperV2.A03;
        if (c208129uN == null || (c207269sa = c208129uN.A08) == null || (interfaceC22253AiZAdV = fbCameraPhysicalDeviceLifecycleWrapperV2.AdV()) == null) {
            FbCameraPhysicalDeviceLifecycleWrapperV2.A08(new AP4(this));
            return;
        }
        C174378Ce c174378Ce2 = new C174378Ce(c207269sa.A01, c207269sa.A00);
        List listB78 = interfaceC22253AiZAdV.B78();
        List listB5a = interfaceC22253AiZAdV.B5a();
        List listBNY = interfaceC22253AiZAdV.BNY();
        C208129uN c208129uN2 = fbCameraPhysicalDeviceLifecycleWrapperV2.A03;
        C174378Ce c174378Ce3 = new C174378Ce(c208129uN2.A04, c208129uN2.A03);
        C174378Ce c174378Ce4 = new C174378Ce(c208129uN2.A01, c208129uN2.A00);
        C174378Ce c174378Ce5 = new C174378Ce(c208129uN2.A07, c208129uN2.A06);
        int i = c208129uN2.A02;
        C174348Cb c174348Cb = fbCameraPhysicalDeviceLifecycleWrapperV2.A08;
        InterfaceC22331Ajs interfaceC22331Ajs = c174348Cb.A01;
        boolean zBXU = interfaceC22331Ajs.BXU(97);
        C174378Ce c174378Ce6 = c174348Cb.A00;
        if (c174378Ce6 == null) {
            c174378Ce6 = new C174378Ce((int) interfaceC22331Ajs.AoS(6), (int) interfaceC22331Ajs.AoS(7));
            c174348Cb.A00 = c174378Ce6;
        }
        C207249sY c207249sYA01 = A5C.A01(c174378Ce2, c174378Ce3, c174378Ce4, c174378Ce5, c174378Ce6, listB78, listB5a, listBNY, i, zBXU);
        C174378Ce c174378Ce7 = c207249sYA01.A02;
        List listBNY2 = interfaceC22253AiZAdV.BNY();
        int iAgb = interfaceC22331Ajs.Agb(1010);
        int iAgb2 = interfaceC22331Ajs.Agb(1011);
        if (iAgb <= 0 || iAgb2 <= 0) {
            c174378Ce = c174378Ce7;
        } else {
            c174378Ce = new C174378Ce(iAgb, iAgb2);
            if (!listBNY2.contains(c174378Ce)) {
            }
        }
        C208499vR c208499vR = fbCameraPhysicalDeviceLifecycleWrapperV2.A04;
        if (c208499vR != null) {
            c208499vR.A00(c207249sYA01.A01, c207249sYA01.A00, c174378Ce);
        }
        C174378Ce c174378Ce8 = c207249sYA01.A00;
        Preconditions.checkNotNull(c174378Ce8);
        int i2 = c174378Ce8.A01;
        int i3 = c174378Ce8.A00;
        Preconditions.checkNotNull(c174378Ce7);
        int i4 = c174378Ce7.A01;
        int i5 = c174378Ce7.A00;
        int i6 = fbCameraPhysicalDeviceLifecycleWrapperV2.A03.A05;
        SurfaceTexture surfaceTexture = c207269sa.A02;
        C174378Ce c174378Ce9 = c207249sYA01.A01;
        Preconditions.checkNotNull(c174378Ce9);
        fbCameraPhysicalDeviceLifecycleWrapperV2.Cx7(new C208129uN(new C207269sa(surfaceTexture, c174378Ce9.A01, c174378Ce9.A00), i2, i3, i4, i5, i6));
        FbCameraPhysicalDeviceLifecycleWrapperV2.A02(fbCameraPhysicalDeviceLifecycleWrapperV2, this.A01, new A9P(fbCameraPhysicalDeviceLifecycleWrapperV2, this.A02, 0), this.A03);
    }
}
