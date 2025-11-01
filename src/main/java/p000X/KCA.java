package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.FileNotFoundException;

/* loaded from: classes8.dex */
public final class KCA implements InterfaceC44440Kwi {

    /* renamed from: $t */
    public final int f2389$t;
    public final Object A00;

    public KCA(Object obj, int i) {
        this.f2389$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44440Kwi
    public void CY2(EFY efy) throws FileNotFoundException {
        if (this.f2389$t != 0) {
            C41976Jt4.A02((C41976Jt4) this.A00, String.valueOf(efy.A0D));
            return;
        }
        long j = efy.A0D;
        C41975Jt3 c41975Jt3 = (C41975Jt3) this.A00;
        if (j <= 1000) {
            C42349K4c.A0H(c41975Jt3.A00, 2132027348);
            return;
        }
        C42349K4c c42349K4c = c41975Jt3.A00;
        CallerContext callerContext = C42349K4c.A1j;
        C42041JuR c42041JuR = c42349K4c.A11;
        KD9 kd9 = c42349K4c.A1L.A0Q;
        c42041JuR.A0m(kd9.BNj(), efy, ((InterfaceC44442Kwk) c42349K4c.A0T.get()).Bj5(c42349K4c.A06, c42349K4c.A1D.A0A), kd9.A0Y);
    }

    @Override // p000X.InterfaceC44440Kwi
    public void onFailure(Throwable th) {
        if (this.f2389$t != 0) {
            C41976Jt4.A02((C41976Jt4) this.A00, ConstantsKt.CAMERA_ID_FRONT);
        }
    }
}
