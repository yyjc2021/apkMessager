package com.facebook.messaging.xma.template.plugins.core.media.youtube;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165637oT;
import p000X.C181488gO;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22305AjS;

/* loaded from: classes5.dex */
public final class GenericXmaYoutubePlayer {
    public final FbUserSession A00;
    public final InterfaceC187048r6 A01;
    public final InterfaceC22305AjS A02;
    public final C181488gO A03;

    public GenericXmaYoutubePlayer(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO) {
        AbstractC165637oT.A1P(interfaceC22305AjS, c181488gO, fbUserSession);
        this.A02 = interfaceC22305AjS;
        this.A03 = c181488gO;
        this.A01 = interfaceC187048r6;
        this.A00 = fbUserSession;
    }
}
