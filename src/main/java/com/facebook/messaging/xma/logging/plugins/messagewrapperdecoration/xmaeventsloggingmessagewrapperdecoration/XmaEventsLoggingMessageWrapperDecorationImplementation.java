package com.facebook.messaging.xma.logging.plugins.messagewrapperdecoration.xmaeventsloggingmessagewrapperdecoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.InterfaceC165037nE;

/* loaded from: classes5.dex */
public final class XmaEventsLoggingMessageWrapperDecorationImplementation {
    public final Context A00;
    public final InterfaceC165037nE A01;
    public final C181488gO A02;
    public final FbUserSession A03;

    public XmaEventsLoggingMessageWrapperDecorationImplementation(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC165037nE, 4);
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A02 = c181488gO;
        this.A01 = interfaceC165037nE;
    }
}
