package p000X;

import android.hardware.Camera;
import android.util.Log;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Fg */
/* loaded from: classes5.dex */
public final class C175098Fg implements Camera.ErrorCallback {
    public final /* synthetic */ C175088Ff A00;

    public C175098Fg(C175088Ff c175088Ff) {
        this.A00 = c175088Ff;
    }

    @Override // android.hardware.Camera.ErrorCallback
    public void onError(int i, Camera camera) {
        String strA00;
        if (AbstractC09080Ik.A03()) {
            AbstractC09080Ik.A01(camera);
        }
        boolean z = false;
        if (i != 1) {
            if (i == 2) {
                strA00 = "Camera evicted. Camera service was likely given to another customer. Camera resources will be released.";
            } else if (i != 100) {
                strA00 = AbstractC10760Rg.A0V("Unknown error code: ", i);
            } else {
                strA00 = "Camera server died. Camera resources will be released.";
            }
            z = true;
        } else {
            strA00 = AnonymousClass000.A00(37);
        }
        Log.e("CameraDevice", strA00);
        Iterator it = this.A00.A0G.iterator();
        while (it.hasNext()) {
            InterfaceC55690Rmr interfaceC55690Rmr = (InterfaceC55690Rmr) it.next();
            C55177Rbq c55177Rbq = new C55177Rbq(strA00);
            c55177Rbq.mCameraError = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC55690Rmr.C3I(c55177Rbq);
        }
        if (z) {
            C8L6.A01.post(new APR(this));
        }
    }
}
