package com.facebook.messaging.tray.plugins.loader.memories;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.tray.model.metadata.memories.TrayListItemMemoriesMetadata;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;
import p000X.AbstractC272018e;
import p000X.AnonymousClass289;
import p000X.C1CP;
import p000X.C24750yX;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C36341hb;
import p000X.C36381hg;
import p000X.C36401hi;
import p000X.C36431hl;
import p000X.C56452fc;
import p000X.C56462fd;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class TrayMemoriesLoaderImpl {
    public boolean A00;
    public final FbUserSession A01;
    public final C36431hl A02;
    public final C36401hi A03;
    public final C36381hg A04;
    public final Context A05;
    public final C36341hb A06;

    public TrayMemoriesLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A05 = context;
        this.A01 = fbUserSession;
        AbstractC272018e.A05(67233);
        this.A04 = new C36381hg(fbUserSession, context);
        AbstractC272018e.A05(67232);
        this.A03 = new C36401hi(fbUserSession, context);
        AbstractC272018e.A05(67231);
        this.A02 = new C36431hl(fbUserSession, context);
        this.A06 = (C36341hb) AbstractC272018e.A05(67996);
    }

    public static final List A00(MemoriesTrayPogModel memoriesTrayPogModel, TrayMemoriesLoaderImpl trayMemoriesLoaderImpl) {
        C1CP c1cp = new C1CP();
        c1cp.A04(((FbUserSessionImpl) trayMemoriesLoaderImpl.A01).A02);
        User user = new User(c1cp);
        C56452fc c56452fc = new C56452fc();
        c56452fc.A00 = user;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        AnonymousClass289 anonymousClass289 = TrayListItemMemoriesMetadata.A01;
        TrayListItemMemoriesMetadata trayListItemMemoriesMetadata = new TrayListItemMemoriesMetadata();
        trayListItemMemoriesMetadata.A00 = memoriesTrayPogModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35821ggA00.A01(anonymousClass289, trayListItemMemoriesMetadata);
        c56452fc.A01(c35821ggA00.A00());
        return C24750yX.A07(new C56462fd(c56452fc));
    }
}
