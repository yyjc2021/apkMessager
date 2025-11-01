package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DAt */
/* loaded from: classes6.dex */
public abstract class AbstractC27860DAt {
    public static final CommunityMessagingLoggerModel A00(ThreadSummary threadSummary, String str, List list) {
        String strA0g;
        String strA0r;
        ThreadKey threadKey;
        String strA0g2 = null;
        String str2 = list.size() > 1 ? "multi_events_thread_banner" : null;
        Map mapA0x = C18O.A0x(list.size() == 1 ? "event_id" : "event_id_list", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, C29845DzQ.A00));
        if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
            strA0g = null;
            if (threadSummary == null) {
                strA0r = null;
            }
            return new CommunityMessagingLoggerModel(null, null, strA0g, strA0r, strA0g2, null, str2, "thread_view", str, null, null, mapA0x);
        }
        strA0g = C18O.A0g(threadKey);
        strA0r = AbstractC165617oR.A0r(threadSummary.A06);
        ThreadKey threadKey2 = threadSummary.A0i;
        if (threadKey2 != null) {
            strA0g2 = C18O.A0g(threadKey2);
        }
        return new CommunityMessagingLoggerModel(null, null, strA0g, strA0r, strA0g2, null, str2, "thread_view", str, null, null, mapA0x);
    }

    public static final void A01(Context context, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, E8G e8g, LC1 lc1, String str, String str2, List list) {
        String quantityString;
        C24750yX.A0G(context, 0);
        String strA0y = AbstractC22362AkN.A0y(context.getResources(), list, R.plurals._name_removed__res_0x7f12005c);
        C24750yX.A0C(strA0y);
        if (list.size() == 1) {
            BQZ bqz = (BQZ) AbstractC12100Xa.A0U(list);
            StringBuilder sb = new StringBuilder(bqz.A07);
            Long l = bqz.A06;
            if (l != null) {
                sb.append(" \u00b7 ");
                sb.append(AbstractC22357AkI.A12(DateFormat.getDateTimeInstance(0, 3), l.longValue()));
            }
            String str3 = bqz.A09;
            if (str3 != null) {
                sb.append(" \u00b7 ");
                sb.append(str3);
            }
            quantityString = sb.toString();
        } else {
            int iA05 = AbstractC22353AkE.A05(list, 1);
            Resources resources = context.getResources();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (!C18P.A0W().Ac7(C18O.A0K(C1DM.A0c, String.valueOf(((BQZ) obj).A00)), false)) {
                    arrayListA0t.add(obj);
                }
            }
            if (arrayListA0t.size() > 1) {
                C0VB.A02(arrayListA0t, new C22559Ane(6));
            }
            quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f12005b, iA05, AnonymousClass001.A1a(((BQZ) AbstractC12100Xa.A0U(arrayListA0t)).A07, iA05));
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC93724aA.A00(294));
        sbA0k.append(context.getPackageName());
        sbA0k.append('/');
        sbA0k.append(C01892.messenger_qps_messenger_calendar);
        String string = sbA0k.toString();
        C27294Cs9 c27294Cs9 = (str2 == null || onClickListener2 == null) ? null : new C27294Cs9(onClickListener2, MFO.SECONDARY, str2);
        C2N6.A07(lc1, "updateHandler");
        lc1.A01(new C6Y8(e8g, lc1, new C27294Cs9(onClickListener, MFO.SECONDARY, str), c27294Cs9, null, null, quantityString, string, strA0y));
    }

    public static final void A02(Context context, View view, FbUserSession fbUserSession, List list, Function0 function0, Function1 function1) {
        C24750yX.A0G(view, 0);
        C18O.A1N(context, 2, fbUserSession);
        if (list.size() == 1) {
            AbstractC22359AkK.A0d().A0M(context, (Uri) function1.invoke(Long.valueOf(((BQZ) AbstractC12100Xa.A0U(list)).A00)), fbUserSession, "EventsBannerUtil.onBannerCTAClicked");
        } else {
            AbstractC1072652a.A01(view);
            function0.invoke();
        }
    }

    public static final void A03(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, List list) {
        C24750yX.A0J(context, fbUserSession);
        AbstractC165627oS.A0a().A02(A00(threadSummary, "events_qp_view", list));
    }

    public static final void A04(Context context, ThreadSummary threadSummary, List list) {
        C24750yX.A0G(context, 2);
        AbstractC165627oS.A0a().A03(A00(threadSummary, "events_qp_dismiss_click", list));
    }

    public static final void A05(List list) {
        C24750yX.A0G(list, 0);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BQZ bqz = (BQZ) it.next();
            AbstractC22359AkK.A1Q(fbSharedPreferencesA0W.edit(), C18O.A0K(C1DM.A0c, String.valueOf(bqz.A00)));
        }
    }

    public static final boolean A06(List list) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BQZ bqz = (BQZ) it.next();
                if (!C18P.A0W().Ac7(C18O.A0K(C1DM.A0c, String.valueOf(bqz.A00)), false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
