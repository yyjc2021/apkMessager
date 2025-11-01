package com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.viewsubthreadmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import p000X.AnonymousClass001;
import p000X.C1289265n;
import p000X.C18O;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.EnumC28021Bz;

/* loaded from: classes7.dex */
public final class ViewSubthreadMenuItemImplementation {
    public Context A00;
    public FbUserSession A01;
    public Message A02;

    public static final void A00(ViewSubthreadMenuItemImplementation viewSubthreadMenuItemImplementation, ThreadKey threadKey) {
        Context context = viewSubthreadMenuItemImplementation.A00;
        C27791Ba.A02(context, 99092);
        FbUserSession fbUserSession = viewSubthreadMenuItemImplementation.A01;
        Message message = viewSubthreadMenuItemImplementation.A02;
        ThreadKey threadKey2 = message.A0V;
        if (threadKey2 == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadAndMaybeMessage threadAndMaybeMessage = new ThreadAndMaybeMessage(threadKey2, message.A1f);
        C18O.A1K(fbUserSession, 0, context);
        ((C1289265n) C28231Dh.A01(context, 68269)).A07(fbUserSession, threadKey, null, threadAndMaybeMessage, EnumC28021Bz.A0f, "ThreadedRepliesOpenHelper.openThreadedRepliesSubthread", false);
    }
}
