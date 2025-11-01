package com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.messagedecoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class CommunityMessagingInThreadTranslationMessageDecoration {
    public final Context A00;
    public final FbUserSession A01;
    public final InterfaceC187048r6 A02;
    public final C181488gO A03;

    @NeverInline
    public CommunityMessagingInThreadTranslationMessageDecoration(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C24750yX.A0G(interfaceC187048r6, 3);
        this.A00 = context;
        this.A03 = c181488gO;
        this.A02 = interfaceC187048r6;
        this.A01 = fbUserSession;
    }
}
