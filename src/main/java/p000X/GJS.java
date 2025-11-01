package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GJS {
    public static final Intent A00(Context context, ThreadKey threadKey, ArrayList arrayList) {
        if (ThreadKey.A0Q(AbstractC93734aB.A14(threadKey), false) == null) {
            throw AnonymousClass001.A0P("ThreadKey as string parsed resulted in null");
        }
        Intent intentA0A = ECI.A0A(context, threadKey, MsysThreadViewActivity.class);
        intentA0A.putExtra("matched_range", arrayList);
        intentA0A.setExtrasClassLoader(MsysThreadViewActivity.class.getClassLoader());
        return intentA0A;
    }

    public final Intent A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(threadKey, fbUserSession, heterogeneousMap);
        if (ThreadKey.A0Q(AbstractC93734aB.A14(threadKey), false) == null) {
            throw AnonymousClass001.A0P("ThreadKey as string parsed resulted in null");
        }
        Intent intentA0A = ECI.A0A(context, threadKey, MsysThreadViewActivity.class);
        intentA0A.putExtra("thread_int_params_metadata", heterogeneousMap);
        if (C18N.A1X(C1CO.A08(), 36320678701777624L)) {
            C7UI.A00(context, fbUserSession, threadKey);
            return intentA0A;
        }
        AbstractC29461Jl.A01().execute(new HE1(context, fbUserSession, threadKey));
        return intentA0A;
    }
}
