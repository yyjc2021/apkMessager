package p000X;

import android.app.Activity;
import android.view.KeyEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;

/* renamed from: X.8Fz */
/* loaded from: classes5.dex */
public final class C8Fz extends AbstractC36456HTr {
    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public Boolean CAm(Activity activity, KeyEvent keyEvent, int i) {
        int iA04 = AbstractC93754aD.A04(activity, keyEvent, 0);
        FbUserSession fbUserSessionA00 = AbstractC175878It.A00(activity, "InCallMuteOnVolumeKey");
        CallModel callModelA01 = AbstractC186988qx.A01(AbstractC165627oS.A0t(fbUserSessionA00));
        if ((i != 25 && i != 24) || callModelA01 == null || callModelA01.inCallState != iA04) {
            return null;
        }
        ((C8BY) AbstractC29061Hl.A06(fbUserSessionA00, 66419)).A0d();
        return AnonymousClass001.A0K();
    }
}
