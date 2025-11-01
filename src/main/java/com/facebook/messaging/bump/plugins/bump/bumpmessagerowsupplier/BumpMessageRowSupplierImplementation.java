package com.facebook.messaging.bump.plugins.bump.bumpmessagerowsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.AbstractC93764aE;
import p000X.C181248fy;

/* loaded from: classes5.dex */
public final class BumpMessageRowSupplierImplementation {
    public final FbUserSession A00;
    public final Message A01;
    public final C181248fy A02;
    public final Context A03;

    public BumpMessageRowSupplierImplementation(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy) {
        AbstractC93764aE.A0k(2, c181248fy, fbUserSession, context);
        this.A01 = message;
        this.A02 = c181248fy;
        this.A00 = fbUserSession;
        this.A03 = context;
    }
}
