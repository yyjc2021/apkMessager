package com.facebook.messaging.publicchats.plugins.sharetostory.sharetostorybutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C181488gO;
import p000X.C18P;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class ShareToStoryButtonDecoration {
    public final FbUserSession A00;
    public final InterfaceC187048r6 A01;
    public final C181488gO A02;
    public final Context A03;

    @NeverInline
    public ShareToStoryButtonDecoration(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C18P.A1J(context, interfaceC187048r6);
        this.A03 = context;
        this.A02 = c181488gO;
        this.A01 = interfaceC187048r6;
        this.A00 = fbUserSession;
    }
}
