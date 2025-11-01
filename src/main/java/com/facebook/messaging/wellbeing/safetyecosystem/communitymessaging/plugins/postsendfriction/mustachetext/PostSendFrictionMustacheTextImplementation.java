package com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.mustachetext;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC93744aC;
import p000X.C0X0;
import p000X.C181488gO;
import p000X.C18O;
import p000X.C1GB;
import p000X.C22430AlU;
import p000X.C24554Bhf;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C9h9;
import p000X.InterfaceC187048r6;

/* loaded from: classes6.dex */
public final class PostSendFrictionMustacheTextImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC187048r6 A03;
    public C181488gO A04;

    public final C26T A00(C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 1);
        boolean zA01 = ((C9h9) AbstractC93744aC.A0c(this.A00, 1, 66931)).A01();
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        FbUserSession fbUserSession = this.A02;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        boolean z = this.A04.A0a;
        C22430AlU c22430AlU = new C22430AlU(18, this, zA01);
        C18O.A1L(fbUserSession, 1, interfaceC187048r6);
        C24554Bhf c24554Bhf = new C24554Bhf();
        c24554Bhf.A00 = fbUserSession;
        c24554Bhf.A04 = zA01;
        c24554Bhf.A01 = interfaceC187048r6;
        c24554Bhf.A03 = z;
        c24554Bhf.A02 = c22430AlU;
        return AbstractC165617oR.A0G(c26uA0V, c24554Bhf);
    }
}
