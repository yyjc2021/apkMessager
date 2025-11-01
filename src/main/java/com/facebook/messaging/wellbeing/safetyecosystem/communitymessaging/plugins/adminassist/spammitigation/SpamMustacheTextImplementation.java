package com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.spammitigation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C181488gO;
import p000X.C18O;
import p000X.C1GB;
import p000X.C22430AlU;
import p000X.C24553Bhe;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C9z1;
import p000X.InterfaceC187048r6;

/* loaded from: classes6.dex */
public final class SpamMustacheTextImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC187048r6 A07;
    public C181488gO A08;
    public Capabilities A09;

    public final C26T A00(C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 1);
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A00;
        C181488gO c181488gO = this.A08;
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        ParticipantInfo participantInfo = c181488gO.A03.A0L;
        boolean zA00 = C9z1.A00(context, fbUserSession, threadSummary, participantInfo != null ? participantInfo.A0G : null, this.A09);
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        InterfaceC187048r6 interfaceC187048r6 = this.A07;
        C22430AlU c22430AlU = new C22430AlU(17, this, zA00);
        C18O.A1L(fbUserSession, 1, interfaceC187048r6);
        C24553Bhe c24553Bhe = new C24553Bhe();
        c24553Bhe.A00 = fbUserSession;
        c24553Bhe.A04 = zA00;
        c24553Bhe.A01 = interfaceC187048r6;
        c24553Bhe.A02 = c181488gO;
        c24553Bhe.A03 = c22430AlU;
        return AbstractC165617oR.A0G(c26uA0V, c24553Bhe);
    }
}
