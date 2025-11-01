package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class F54 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public volatile C33839Fwh A01;
    public volatile boolean A02;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        this.A02 = C18O.A1W(((H0Y) C32393FEv.A00((C32393FEv) c34199GCc.A02, 117)).pageHMPSState, FP8.ON);
        if (this.A01 != null) {
            C33839Fwh c33839Fwh = this.A01;
            c33839Fwh.A00.A03(this.A02, true);
        }
    }
}
