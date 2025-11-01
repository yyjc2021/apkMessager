package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jc3 */
/* loaded from: classes8.dex */
public final class C41094Jc3 {
    public static JXB A00(ViewGroup viewGroup, FbUserSession fbUserSession, JYU jyu) {
        C18P.A1I(fbUserSession, viewGroup);
        JXB jxb = new JXB();
        jxb.A02 = fbUserSession;
        jxb.A01 = viewGroup;
        jxb.A04 = jyu;
        jxb.A03 = TriState.UNSET;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jxb;
    }
}
