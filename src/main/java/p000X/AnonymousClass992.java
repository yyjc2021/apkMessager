package p000X;

import android.hardware.Camera;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.992, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class AnonymousClass992 implements InterfaceC22302AjP {
    private void A00() {
        if (!(this instanceof C8L4)) {
            C9C3 c9c3 = (C9C3) this;
            c9c3.A01.A02 = null;
            Throwable th = c9c3.A03;
            if (th != null) {
                c9c3.A02.BfI(new C51784P2p(th.getMessage() != null ? th.getMessage() : "Error when disconnecting camera.", th), "camera_disconnect_failed", "FbOpticDeviceController", "high", "", null, AbstractC165607oQ.A06(c9c3));
            }
            c9c3.A00.onSuccess();
            return;
        }
        C8L4 c8l4 = (C8L4) this;
        try {
            C8FU c8fu = c8l4.A00;
            InterfaceC55690Rmr interfaceC55690Rmr = c8l4.A02;
            C175088Ff c175088Ff = C175088Ff.A0N;
            C54057QnH c54057QnH = c175088Ff.A07;
            C8L2 c8l2 = c175088Ff.A05;
            C8L2.A00(c8l2);
            Camera.CameraInfo cameraInfo = c8l2.mCameraInfo;
            if (cameraInfo == null) {
                cameraInfo = C8L2.A00;
            }
            if (c54057QnH == null) {
                throw AnonymousClass001.A0T("Camera returned null camera features or info");
            }
            if (interfaceC55690Rmr == null) {
                throw AnonymousClass001.A0L(AbstractC50862Ofx.A00(250));
            }
            c175088Ff.A0G.add(interfaceC55690Rmr);
            R22 r22 = new R22();
            r22.A01 = c54057QnH;
            r22.A00 = cameraInfo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c8fu.A03 = r22;
            c8l4.A03.onSuccess();
        } catch (Exception e) {
            c8l4.A03.A00(e, true);
        }
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
    }

    @Override // p000X.InterfaceC22302AjP
    public void C3r(Exception exc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this instanceof C8L4) {
            ((C8L4) this).A03.onError(exc);
            return;
        }
        C9C3 c9c3 = (C9C3) this;
        c9c3.A01.A02 = null;
        c9c3.A00.onError(exc);
    }

    @Override // p000X.InterfaceC22302AjP
    public void CYP() {
        A00();
    }

    @Override // p000X.InterfaceC22097Aff
    public void DE3() {
    }
}
