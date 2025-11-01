package com.facebook.messaging.linkhandling.plugins.facebookvideolinkhandler.implementation;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC93754aD;
import p000X.C18M;
import p000X.C18O;
import p000X.C273418w;
import p000X.C62112rg;

/* loaded from: classes4.dex */
public final class FacebookVideosLinkHandler {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public static final void A00(String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(2227));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_type", str);
            c62112rgA0A.Beo();
        }
    }
}
