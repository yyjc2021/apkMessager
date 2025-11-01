package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0p */
/* loaded from: classes6.dex */
public final class C27705D0p {
    public static C5K A00(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        AbstractC93764aE.A0j(1, context, fbUserSession, lifecycleOwner);
        C5K c5k = new C5K(fbUserSession, new BTJ(CLL.A02, (CharSequence) AbstractC93744aC.A0k((Resources) C272118f.A01(65574), 2132030306), true), false);
        c5k.A00 = context;
        c5k.A02 = fbUserSession;
        c5k.A01 = lifecycleOwner;
        c5k.A05 = C273518x.A00(65574);
        c5k.A04 = AbstractC29061Hl.A02(fbUserSession, 82997);
        c5k.A06 = C273518x.A00(66949);
        c5k.A03 = new C34631eO(200L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5k;
    }
}
