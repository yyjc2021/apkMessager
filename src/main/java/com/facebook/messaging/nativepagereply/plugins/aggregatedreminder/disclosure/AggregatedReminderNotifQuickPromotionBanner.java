package com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.disclosure;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C4JC;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class AggregatedReminderNotifQuickPromotionBanner {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC88964Cw A03;

    static {
        C28051Cd c28051Cd = C1DM.A2T;
        C4JC c4jcA06 = c28051Cd.A06("should_show_aggregated_reminder_notifi_qp");
        C24750yX.A0C(c4jcA06);
        A05 = (C28051Cd) c4jcA06;
        C4JC c4jcA062 = c28051Cd.A06("already_showed_aggregated_reminder_notifi_qp");
        C24750yX.A0C(c4jcA062);
        A04 = (C28051Cd) c4jcA062;
    }
}
