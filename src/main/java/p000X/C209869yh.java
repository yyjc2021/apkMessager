package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9yh */
/* loaded from: classes5.dex */
public final class C209869yh {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ImmutableList immutableList, boolean z) {
        String strA01;
        A20 a20 = (A20) AbstractC272018e.A05(100203);
        boolean z2 = true;
        boolean zA00 = AbstractC31971Xk.A00(context);
        if (z) {
            if (!zA00 && !AbstractC40721qH.A00(context)) {
                z2 = false;
            }
            strA01 = a20.A02(fbUserSession, threadKey, z2, false);
        } else {
            if (!zA00 && !AbstractC40721qH.A00(context)) {
                z2 = false;
            }
            strA01 = a20.A01(fbUserSession, threadKey, z2, false);
        }
        String strA00 = AbstractC203149kH.A00(strA01);
        C271918d c271918dA00 = C271918d.A00(66084);
        if (!ThreadKey.A0W(threadKey) && !ThreadKey.A0q(threadKey)) {
            if (ThreadKey.A0V(threadKey) || threadKey.A1L()) {
                ((C125125um) c271918dA00.get()).A04(context, fbUserSession, threadKey, immutableList, strA00, false, z);
                return;
            }
            return;
        }
        Object objA0U = AbstractC12100Xa.A0U(immutableList);
        C24750yX.A0C(objA0U);
        Long lA0g = AbstractC18180ln.A0g((String) objA0U);
        if (lA0g != null) {
            ((C125125um) c271918dA00.get()).A05(context, fbUserSession, threadKey, strA00, lA0g.longValue(), z);
        }
    }
}
