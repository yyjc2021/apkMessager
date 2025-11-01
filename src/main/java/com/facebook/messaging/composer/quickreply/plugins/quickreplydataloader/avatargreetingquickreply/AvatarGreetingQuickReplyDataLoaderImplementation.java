package com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C137476cL;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.InterfaceC880948m;

/* loaded from: classes5.dex */
public final class AvatarGreetingQuickReplyDataLoaderImplementation {
    public ThreadKey A00;
    public InterfaceC880948m A01;
    public final FbUserSession A02;
    public final AvatarConfigRepository A03;
    public final C137476cL A04;
    public final Context A05;

    public AvatarGreetingQuickReplyDataLoaderImplementation(Context context, FbUserSession fbUserSession, C137476cL c137476cL) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(c137476cL, 3);
        this.A02 = fbUserSession;
        this.A05 = context;
        this.A04 = c137476cL;
        this.A03 = (AvatarConfigRepository) C1C7.A02(null, fbUserSession, 67685);
    }
}
