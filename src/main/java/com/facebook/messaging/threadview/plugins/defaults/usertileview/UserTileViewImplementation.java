package com.facebook.messaging.threadview.plugins.defaults.usertileview;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class UserTileViewImplementation {
    public final Context A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final UserKey A03;
    public final String A04;
    public final String A05;

    public UserTileViewImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, UserKey userKey, String str, String str2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 7);
        this.A02 = threadKey;
        this.A05 = str;
        this.A04 = str2;
        this.A00 = context;
        this.A03 = userKey;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16785);
    }
}
