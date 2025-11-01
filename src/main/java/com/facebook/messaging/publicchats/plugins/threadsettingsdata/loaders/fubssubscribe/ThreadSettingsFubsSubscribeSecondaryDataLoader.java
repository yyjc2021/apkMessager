package com.facebook.messaging.publicchats.plugins.threadsettingsdata.loaders.fubssubscribe;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29061Hl;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34131G8i;
import p000X.C95214d3;

/* loaded from: classes9.dex */
public final class ThreadSettingsFubsSubscribeSecondaryDataLoader {
    public final FbUserSession A00;
    public final C95214d3 A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final C34131G8i A05;
    public final String A06;
    public final Context A07;

    public ThreadSettingsFubsSubscribeSecondaryDataLoader(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        C24750yX.A0G(c34131G8i, 3);
        this.A07 = context;
        this.A04 = threadKey;
        this.A05 = c34131G8i;
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68620);
        C95214d3 c95214d3 = (C95214d3) C1O9.A03(context).get();
        C24750yX.A0C(c95214d3);
        this.A01 = c95214d3;
        this.A03 = AbstractC165607oQ.A0K();
        this.A06 = AbstractC10760Rg.A0W("ThreadSettingsFubsSubscribeSecondaryDataLoader/", threadKey.A04);
    }
}
