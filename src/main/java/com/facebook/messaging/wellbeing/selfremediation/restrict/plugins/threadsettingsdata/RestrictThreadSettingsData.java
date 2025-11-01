package com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import p000X.AbstractC18180ln;
import p000X.C273418w;
import p000X.C34131G8i;
import p000X.C46083Lpk;
import p000X.C4EB;
import p000X.C5S5;
import p000X.GLK;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RestrictThreadSettingsData {
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C273418w A03;
    public C34131G8i A04;
    public User A05;
    public boolean A06;

    public static final C46083Lpk A00(RestrictThreadSettingsData restrictThreadSettingsData) {
        String str;
        User user = restrictThreadSettingsData.A05;
        Long lA0g = (user == null || (str = user.A17) == null) ? null : AbstractC18180ln.A0g(str);
        boolean zA00 = C5S5.A00(restrictThreadSettingsData.A05);
        boolean zA04 = lA0g != null ? ((GLK) C273418w.A0D(restrictThreadSettingsData.A03)).A04(lA0g.longValue()) : false;
        C46083Lpk c46083Lpk = new C46083Lpk();
        c46083Lpk.A01 = zA00;
        c46083Lpk.A00 = zA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46083Lpk;
    }
}
