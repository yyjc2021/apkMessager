package com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.message.mustachetext;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C181488gO;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C30379EKm;
import p000X.C41681s6;
import p000X.C9KW;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class MessageTakeDownMustacheTextImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C181488gO A02;
    public final C0K4 A03;
    public final InterfaceC187048r6 A04;

    @NeverInline
    public MessageTakeDownMustacheTextImplementation(Context context, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        AbstractC93764aE.A0k(1, fbUserSession, interfaceC187048r6, context);
        this.A01 = fbUserSession;
        this.A02 = c181488gO;
        this.A04 = interfaceC187048r6;
        this.A00 = context;
        this.A03 = AnonymousClass016.A00(C0RG.A0C, new C30379EKm(this, 25));
    }

    @NeverInline
    public final C26T A00(C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 1);
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        InterfaceC187048r6 interfaceC187048r6 = this.A04;
        boolean z = this.A02.A0a;
        C30379EKm c30379EKm = new C30379EKm(this, 26);
        C9KW c9kw = new C9KW();
        c9kw.A00 = interfaceC187048r6;
        c9kw.A02 = z;
        c9kw.A01 = c30379EKm;
        return AbstractC165617oR.A0G(c26uA0V, c9kw);
    }
}
