package com.facebook.messaging.threadlist.plugins.core.clickhandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import p000X.AbstractC10740Re;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0X0;
import p000X.C142126kr;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29B;
import p000X.C77763jN;
import p000X.C77783jP;
import p000X.InterfaceC88804Cb;

/* loaded from: classes4.dex */
public final class DefaultThreadListClickHandler {
    public final Context A00;
    public final AbstractC10740Re A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final InterfaceC88804Cb A09;
    public final C29B A0A;
    public final C0K4 A0B;

    public DefaultThreadListClickHandler(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC88804Cb interfaceC88804Cb, C29B c29b, C77783jP c77783jP, String str) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c77783jP, 2);
        C24750yX.A0G(callerContext, 3);
        C24750yX.A0G(str, 4);
        C24750yX.A0G(c0x0, 5);
        C24750yX.A0G(c29b, 6);
        C24750yX.A0G(interfaceC88804Cb, 7);
        C24750yX.A0G(fbUserSession, 8);
        this.A00 = context;
        this.A0A = c29b;
        this.A09 = interfaceC88804Cb;
        this.A02 = fbUserSession;
        this.A01 = abstractC10740Re;
        this.A08 = C273318u.A00(32961);
        this.A0B = AnonymousClass016.A01(new C142126kr(c0x0, callerContext, this, str));
        this.A05 = C273518x.A00(65663);
        this.A04 = C273518x.A00(32951);
        this.A03 = C273518x.A00(68126);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 69567);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67941);
        Object value = this.A0B.getValue();
        C24750yX.A0C(value);
        c77783jP.A00((C77763jN) value);
    }
}
