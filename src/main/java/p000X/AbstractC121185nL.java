package p000X;

import android.net.Uri;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.5nL */
/* loaded from: classes4.dex */
public abstract class AbstractC121185nL {
    public static final C28051Cd A00;
    public static final C28051Cd A01;
    public static final C28051Cd A02;
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public static final C28051Cd A0C;
    public static final C28051Cd A0D;
    public static final C28051Cd A0E;

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A06.A06("qp/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A0A = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("dev_mode");
        C24750yX.A0C(c4jcA062);
        A00 = (C28051Cd) c4jcA062;
        C4JC c4jcA063 = c28051Cd.A06("show_all_segues");
        C24750yX.A0C(c4jcA063);
        A0B = (C28051Cd) c4jcA063;
        C4JC c4jcA064 = AbstractC28041Cc.A04.A06("qp/");
        C24750yX.A0C(c4jcA064);
        C28051Cd c28051Cd2 = (C28051Cd) c4jcA064;
        A0E = c28051Cd2;
        C4JC c4jcA065 = c28051Cd2.A06("last_action/");
        C24750yX.A0C(c4jcA065);
        A04 = (C28051Cd) c4jcA065;
        C4JC c4jcA066 = c28051Cd2.A06("last_impression/");
        C24750yX.A0C(c4jcA066);
        A05 = (C28051Cd) c4jcA066;
        C4JC c4jcA067 = c28051Cd2.A06("force_mode/");
        C24750yX.A0C(c4jcA067);
        A03 = (C28051Cd) c4jcA067;
        C4JC c4jcA068 = c28051Cd2.A06("filter_mode/");
        C24750yX.A0C(c4jcA068);
        A02 = (C28051Cd) c4jcA068;
        C4JC c4jcA069 = c28051Cd2.A06("impression_per_context_id/");
        C24750yX.A0C(c4jcA069);
        A0D = (C28051Cd) c4jcA069;
        C4JC c4jcA0610 = c28051Cd2.A06("last_impression_time_per_context_id/");
        C24750yX.A0C(c4jcA0610);
        A06 = (C28051Cd) c4jcA0610;
        C4JC c4jcA0611 = c28051Cd2.A06("primary_action_per_context_id/");
        C24750yX.A0C(c4jcA0611);
        A08 = (C28051Cd) c4jcA0611;
        C4JC c4jcA0612 = c28051Cd2.A06("secondary_action_per_context_id/");
        C24750yX.A0C(c4jcA0612);
        A09 = (C28051Cd) c4jcA0612;
        C4JC c4jcA0613 = c28051Cd2.A06("dismiss_action_per_context_id/");
        C24750yX.A0C(c4jcA0613);
        A01 = (C28051Cd) c4jcA0613;
        C4JC c4jcA0614 = c28051Cd2.A06("login_interstitial_last_fetch/");
        C24750yX.A0C(c4jcA0614);
        A07 = (C28051Cd) c4jcA0614;
        C4JC c4jcA0615 = c28051Cd2.A06("user/");
        C24750yX.A0C(c4jcA0615);
        A0C = (C28051Cd) c4jcA0615;
    }

    public static final C28051Cd A00(QuickPromotionDefinition.ContextualFilter.Type type) {
        C4JC c4jcA06 = A02.A06(Uri.encode(type.name()));
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C28051Cd A01(String str) {
        return C18O.A0K(A0D, Uri.encode(str));
    }
}
