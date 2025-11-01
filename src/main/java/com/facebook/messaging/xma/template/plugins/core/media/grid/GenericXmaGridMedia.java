package com.facebook.messaging.xma.template.plugins.core.media.grid;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AnonymousClass831;
import p000X.C09670Ly;
import p000X.C183058jS;
import p000X.C18P;
import p000X.C272118f;
import p000X.InterfaceC22305AjS;

/* loaded from: classes5.dex */
public final class GenericXmaGridMedia {
    public final FbUserSession A00;
    public final InterfaceC22305AjS A01;
    public final C183058jS A02;
    public final Float A03;
    public final AnonymousClass831 A04;
    public static final long A06 = AbstractC165617oR.A04();
    public static final int A05 = C09670Ly.A01(127.5f);

    public GenericXmaGridMedia(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Float f) {
        C18P.A1J(interfaceC22305AjS, fbUserSession);
        this.A01 = interfaceC22305AjS;
        this.A03 = f;
        this.A00 = fbUserSession;
        this.A04 = (AnonymousClass831) C272118f.A01(67539);
        this.A02 = (C183058jS) AbstractC272018e.A05(67540);
    }
}
