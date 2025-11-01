package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.itemviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import p000X.AbstractC066106z;
import p000X.AbstractC10740Re;
import p000X.AbstractC29061Hl;
import p000X.AbstractC90674Kz;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C4M7;
import p000X.C77763jN;
import p000X.C77773jO;
import p000X.InterfaceC88804Cb;

/* loaded from: classes3.dex */
public final class MessageRequestInboxFolderItemViewBinderImpl {
    public final FbUserSession A00;
    public final AbstractC90674Kz A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C41681s6 A08;
    public final InterfaceC88804Cb A09;
    public final C77763jN A0A;
    public final String A0B;
    public final AbstractC10740Re A0C;
    public final C0X0 A0D;
    public final CallerContext A0E;

    public MessageRequestInboxFolderItemViewBinderImpl(AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, InterfaceC88804Cb interfaceC88804Cb, String str) {
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(interfaceC88804Cb, 3);
        C24750yX.A0G(callerContext, 4);
        C24750yX.A0G(str, 5);
        C24750yX.A0G(fbUserSession, 6);
        C24750yX.A0G(abstractC90674Kz, 8);
        this.A08 = c41681s6;
        this.A0D = c0x0;
        this.A09 = interfaceC88804Cb;
        this.A0E = callerContext;
        this.A00 = fbUserSession;
        this.A0C = abstractC10740Re;
        this.A01 = abstractC90674Kz;
        this.A02 = C273318u.A00(68826);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68377);
        this.A03 = C273318u.A00(32961);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        this.A04 = C273318u.A01(context, 82766);
        this.A06 = C273318u.A00(100081);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68254);
        C77763jN c77763jNA02 = ((C4M7) this.A03.A00.get()).A02(context, abstractC10740Re, c0x0, fbUserSession, callerContext, str);
        this.A0A = c77763jNA02;
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A0B = string;
        ((C77773jO) this.A02.A00.get()).A00.A00(c77763jNA02);
    }
}
