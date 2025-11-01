package com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.nuxsecondarydataloadinterface;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.C135426Wn;
import p000X.C180548eO;
import p000X.C18N;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C27791Ba;

/* loaded from: classes5.dex */
public final class GroupProtectionsNuxSecondaryDataLoad {
    public final ThreadKey A00;
    public final C180548eO A01;
    public final C135426Wn A02;
    public final FbSharedPreferences A03;
    public final Context A04;
    public final FbUserSession A05;

    public GroupProtectionsNuxSecondaryDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, fbUserSession, context, c180548eO, threadKey);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A01 = c180548eO;
        this.A00 = threadKey;
        this.A03 = C273418w.A0B(C18N.A0L());
        this.A02 = (C135426Wn) C273418w.A0D(C27791Ba.A00(context, 68369));
    }
}
