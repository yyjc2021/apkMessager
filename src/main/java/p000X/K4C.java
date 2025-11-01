package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.File;

/* loaded from: classes8.dex */
public final class K4C implements L0I {
    public final /* synthetic */ J5A A00;

    public K4C(J5A j5a) {
        this.A00 = j5a;
    }

    @Override // p000X.InterfaceC55792Rpi
    public void C5a(Exception exc) {
        this.A00.A03.A01(exc);
    }

    @Override // p000X.InterfaceC55792Rpi
    public void C5b(File file) {
        Uri uriFromFile;
        JNE jne;
        C24750yX.A0G(file, 0);
        C41657JlG c41657JlG = this.A00.A03;
        C41793Jng c41793Jng = c41657JlG.A00;
        int i = c41793Jng.A0Z.A00;
        if (c41793Jng.A0U == null || i == 4 || (uriFromFile = Uri.fromFile(file)) == null || (jne = c41793Jng.A0U) == null) {
            return;
        }
        C40825JUc c40825JUcA00 = C41657JlG.A00(c41657JlG);
        JND jnd = jne.A00.A01;
        if (jnd != null) {
            IYw iYw = jnd.A00;
            C41976Jt4 c41976Jt4 = ((AbstractC37789HxV) iYw).A02;
            if (c41976Jt4 != null) {
                int i2 = 0;
                ((AbstractC37789HxV) iYw).A06 = false;
                if (!((AbstractC37789HxV) iYw).A08 && C273418w.A0D(iYw.A0C) != C02P.A0j) {
                    i2 = (c40825JUcA00.A01 * 90) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                }
                C5VV c5vv = c40825JUcA00.A03;
                C22891AtO c22891AtO = c40825JUcA00.A02;
                if (c5vv != null) {
                    C42349K4c c42349K4c = c41976Jt4.A00;
                    CallerContext callerContext = C42349K4c.A1j;
                    if (c42349K4c.A1R.A03(c42349K4c.A01, c42349K4c.A1D.A0A)) {
                        return;
                    }
                    C7ZC c7zc = c42349K4c.A1L.A09;
                    if (c7zc.A08.B5O() != 4) {
                        C40903JXg c40903JXg = c7zc.A06;
                        c7zc.A0B.D2p(uriFromFile, c22891AtO, c7zc.A07.Ahb(), c5vv, AbstractC165627oS.A00(c40903JXg.A00.A16.A01() ? 1 : 0), i2);
                        C273418w.A0G(c7zc.A04);
                        if (C81463qK.A04(c7zc.A01, c40903JXg.A01(), C0RG.A01)) {
                            C7ZC.A00(c7zc);
                        }
                    }
                }
            }
        }
    }
}
