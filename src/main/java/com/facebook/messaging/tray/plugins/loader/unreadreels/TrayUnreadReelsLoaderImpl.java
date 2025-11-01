package com.facebook.messaging.tray.plugins.loader.unreadreels;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;

/* loaded from: classes3.dex */
public final class TrayUnreadReelsLoaderImpl {
    public boolean A00;
    public final FbUserSession A01;
    public final MsysUnreadReelsLoader A02;
    public final Context A03;

    public TrayUnreadReelsLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A01 = fbUserSession;
        AbstractC272018e.A05(69520);
        this.A02 = new MsysUnreadReelsLoader(fbUserSession, context);
        AbstractC29061Hl.A02(fbUserSession, 67461);
    }
}
