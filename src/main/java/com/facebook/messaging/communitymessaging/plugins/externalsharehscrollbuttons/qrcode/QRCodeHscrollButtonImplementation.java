package com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.qrcode;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.C0X0;
import p000X.C29969E3k;
import p000X.C41681s6;
import p000X.C79053lt;
import p000X.C79063lu;
import p000X.EnumC34141dR;

/* loaded from: classes6.dex */
public final class QRCodeHscrollButtonImplementation {
    public C0X0 A00;
    public FbUserSession A01;
    public ThreadSummary A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    public final C79053lt A00(C41681s6 c41681s6) {
        String strA0n = AbstractC22363AkO.A0n(c41681s6.A0E, 2132031245);
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        c79063luA05.A2R(this.A01);
        c79063luA05.A2S(EnumC34141dR.A35);
        c79063luA05.A2P();
        c79063luA05.A2Y(this.A03);
        AbstractC22364AkP.A16(c79063luA05, strA0n);
        c79063luA05.A2L(strA0n);
        C29969E3k.A00(c79063luA05, c41681s6, this, 22);
        return c79063luA05.A2O();
    }
}
