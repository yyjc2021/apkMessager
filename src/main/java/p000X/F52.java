package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class F52 extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        H19 h19 = (H19) C32393FEv.A00((C32393FEv) c34199GCc.A02, 93);
        if (h19 == null || h19.audience == null || h19.delivery_option == null) {
            return;
        }
        C1OF.A02(AnonymousClass001.A08("com.facebook.orca.ACTION_REACHABILITY_SETTINGS_UPDATED"), ECF.A0e(this.A01));
    }
}
