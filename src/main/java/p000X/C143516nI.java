package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.Either;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6nI */
/* loaded from: classes4.dex */
public final class C143516nI {
    public static final C34251de A00(Either either, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, HeterogeneousMap heterogeneousMap, Long l, String str, List list, int i, boolean z) {
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(heterogeneousMap, 3);
        C34251de c34251de = new C34251de();
        Bundle bundle = new Bundle();
        bundle.putParcelable("thread_key", threadKey);
        bundle.putInt("root_view_id", i);
        bundle.putSerializable("extra_thread_view_source", enumC28021Bz);
        bundle.putParcelable("thread_int_params_metadata", heterogeneousMap);
        bundle.putParcelable("anchored_message_id_or_pk", either);
        if (l != null) {
            bundle.putLong(C18M.A00(156), l.longValue());
        }
        bundle.putSerializable("match_message_ranges", list instanceof ArrayList ? (ArrayList) list : null);
        bundle.putBoolean("should_show_search_survey", z);
        bundle.putString("search_session_id", str);
        bundle.putParcelable("surface_key", C5NS.A00(threadKey));
        c34251de.setArguments(bundle);
        return c34251de;
    }

    private final void A01(final Context context, final FbUserSession fbUserSession, final C17340kF c17340kF, final ThreadKey threadKey, final InterfaceC162417ih interfaceC162417ih, final C4N1 c4n1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320678701777624L)) {
            A02(context, c17340kF, interfaceC162417ih, c4n1);
        } else {
            AbstractC29461Jl.A01().execute(new Runnable() { // from class: X.87j
                public static final String __redex_internal_original_name = "MsysThreadViewFragment$Companion$startParallelFetch$1";

                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                    C143516nI.A02(context, c17340kF, interfaceC162417ih, c4n1);
                }
            });
        }
    }

    public static final void A02(Context context, C17340kF c17340kF, InterfaceC162417ih interfaceC162417ih, C4N1 c4n1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        synchronized (c17340kF) {
            z = c17340kF.A07.get(c4n1) != null;
        }
        if (!z) {
            c17340kF.A05(c4n1, true);
        }
        AbstractC145366qZ.A02(context, null, c4n1);
        interfaceC162417ih.C5C();
    }

    public final void A03(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC162417ih interfaceC162417ih) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(context, 0);
        C17340kF c1733387i = C34251de.A00;
        if (c1733387i == null) {
            c1733387i = new C1733387i();
            C34251de.A00 = c1733387i;
        }
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        HeterogeneousMap heterogeneousMapA02 = C35811gf.A02();
        C24750yX.A0G(heterogeneousMapA02, 3);
        A01(context, fbUserSession, c1733387i, threadKey, interfaceC162417ih, AnonymousClass733.A00(context, fbUserSession, heterogeneousMapA02, new MailboxThreadSourceKey(threadKey, C5NS.A01(threadKey))));
    }

    public final void A04(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC162417ih interfaceC162417ih) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 2);
        C17340kF c1733387i = C34251de.A01;
        if (c1733387i == null) {
            c1733387i = new C1733387i();
            C34251de.A01 = c1733387i;
        }
        A01(context, fbUserSession, c1733387i, threadKey, interfaceC162417ih, C120185lX.A00.A01(context, C1CL.A02(fbUserSession), threadKey));
    }

    public final void A05(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC162417ih interfaceC162417ih) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 2);
        C17340kF c1733387i = C34251de.A02;
        if (c1733387i == null) {
            c1733387i = new C1733387i();
            C34251de.A02 = c1733387i;
        }
        A01(context, fbUserSession, c1733387i, threadKey, interfaceC162417ih, AbstractC145226qF.A00(context, fbUserSession, new MailboxThreadSourceKey(threadKey, C5NS.A01(threadKey))));
    }
}
