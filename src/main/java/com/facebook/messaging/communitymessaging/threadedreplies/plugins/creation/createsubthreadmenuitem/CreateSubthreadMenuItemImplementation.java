package com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.createsubthreadmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC165627oS;
import p000X.C125865w9;
import p000X.GD1;
import p000X.GRP;

/* loaded from: classes7.dex */
public final class CreateSubthreadMenuItemImplementation {
    public Context A00;
    public FbUserSession A01;
    public Message A02;
    public Capabilities A03;

    public static final void A00(CreateSubthreadMenuItemImplementation createSubthreadMenuItemImplementation) {
        Context context = createSubthreadMenuItemImplementation.A00;
        C125865w9 c125865w9 = (C125865w9) AbstractC165627oS.A12(context, 49309);
        GD1 gd1A00 = GRP.A00(context);
        gd1A00.A05 = context.getString(2132023193);
        gd1A00.A04 = context.getString(2132023187);
        c125865w9.A01(context, new GRP(gd1A00));
    }
}
