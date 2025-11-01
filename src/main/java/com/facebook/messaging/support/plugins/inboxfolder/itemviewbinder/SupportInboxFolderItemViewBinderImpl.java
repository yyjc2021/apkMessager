package com.facebook.messaging.support.plugins.inboxfolder.itemviewbinder;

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

/* loaded from: classes4.dex */
public final class SupportInboxFolderItemViewBinderImpl {
    public final FbUserSession A00;
    public final AbstractC90674Kz A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C41681s6 A07;
    public final InterfaceC88804Cb A08;
    public final String A09;
    public final AbstractC10740Re A0A;
    public final C0X0 A0B;
    public final CallerContext A0C;
    public final C77763jN A0D;

    public SupportInboxFolderItemViewBinderImpl(AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, InterfaceC88804Cb interfaceC88804Cb, String str) {
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(interfaceC88804Cb, 3);
        C24750yX.A0G(callerContext, 4);
        C24750yX.A0G(str, 5);
        C24750yX.A0G(fbUserSession, 6);
        C24750yX.A0G(abstractC90674Kz, 8);
        this.A07 = c41681s6;
        this.A0B = c0x0;
        this.A08 = interfaceC88804Cb;
        this.A0C = callerContext;
        this.A00 = fbUserSession;
        this.A0A = abstractC10740Re;
        this.A01 = abstractC90674Kz;
        this.A02 = C273318u.A00(68826);
        this.A04 = C273318u.A00(115629);
        this.A05 = C273318u.A00(82102);
        this.A03 = C273318u.A00(32961);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68254);
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        this.A09 = string;
        C77763jN c77763jNA02 = ((C4M7) this.A03.A00.get()).A02(c41681s6.A0C, abstractC10740Re, c0x0, fbUserSession, callerContext, str);
        this.A0D = c77763jNA02;
        ((C77773jO) this.A02.A00.get()).A00.A00(c77763jNA02);
    }
}
