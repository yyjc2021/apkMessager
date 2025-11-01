package com.facebook.messaging.editmessage.plugins.editmessage.sendercontext;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C181488gO;
import p000X.C18O;
import p000X.C273318u;
import p000X.C273418w;
import p000X.InterfaceC165037nE;

/* loaded from: classes5.dex */
public final class EditMessageDecorationImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC165037nE A05;
    public final C181488gO A06;

    public EditMessageDecorationImplementation(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO) {
        C18O.A1M(context, 1, fbUserSession);
        this.A00 = context;
        this.A06 = c181488gO;
        this.A05 = interfaceC165037nE;
        this.A01 = fbUserSession;
        this.A03 = C273318u.A00(68352);
        this.A04 = C273318u.A00(67537);
        this.A02 = C273318u.A00(69154);
    }
}
