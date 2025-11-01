package com.facebook.messaging.inbox.fragment.plugins.core.markfolderseen;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.EnumC28011By;

/* loaded from: classes2.dex */
public final class InboxMarkFolderSeenImplementation {
    public EnumC28011By A00;
    public final C273418w A01;
    public final Context A02;

    public InboxMarkFolderSeenImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 131317);
    }
}
