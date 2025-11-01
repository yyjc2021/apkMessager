package com.facebook.messaging.newfriendbump.plugins.logging.onclickthread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C29B;
import p000X.InterfaceC88804Cb;

/* loaded from: classes2.dex */
public final class NewFriendBumpOnClickThreadImplementation {
    public final FbUserSession A00;
    public final InterfaceC88804Cb A01;
    public final C29B A02;
    public final Context A03;

    public NewFriendBumpOnClickThreadImplementation(Context context, FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb, C29B c29b) {
        C18P.A1J(context, interfaceC88804Cb);
        C24750yX.A0G(fbUserSession, 4);
        this.A03 = context;
        this.A02 = c29b;
        this.A01 = interfaceC88804Cb;
        this.A00 = fbUserSession;
    }
}
