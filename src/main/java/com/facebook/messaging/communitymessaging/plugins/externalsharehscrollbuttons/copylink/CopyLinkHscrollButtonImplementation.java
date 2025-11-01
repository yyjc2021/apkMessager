package com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.copylink;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.C273418w;
import p000X.C29969E3k;
import p000X.C41681s6;
import p000X.C41731sB;
import p000X.C79053lt;
import p000X.C79063lu;
import p000X.EnumC34141dR;

/* loaded from: classes6.dex */
public final class CopyLinkHscrollButtonImplementation {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadSummary A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C79053lt A00(C41681s6 c41681s6) {
        int i;
        int i2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C79063lu c79063luA05 = C79053lt.A05(c41681s6);
        c79063luA05.A2R(this.A00);
        c79063luA05.A2S(EnumC34141dR.A22);
        c79063luA05.A2P();
        c79063luA05.A2Y(this.A03);
        C41731sB c41731sB = c41681s6.A0E;
        ThreadSummary threadSummary = this.A02;
        if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null) {
            i = 2132021059;
        } else {
            boolean zA1J = threadKey2.A1J();
            i = 2132031185;
            if (!zA1J) {
            }
        }
        AbstractC22364AkP.A16(c79063luA05, AbstractC22363AkO.A0n(c41731sB, i));
        ThreadSummary threadSummary2 = this.A02;
        if (threadSummary2 == null || (threadKey = threadSummary2.A0i) == null) {
            i2 = 2132021058;
        } else {
            boolean zA1J2 = threadKey.A1J();
            i2 = 2132031184;
            if (!zA1J2) {
            }
        }
        AbstractC22354AkF.A1T(c79063luA05, c41731sB, i2);
        C29969E3k.A00(c79063luA05, c41681s6, this, 19);
        c79063luA05.A27("copy_link_button");
        c79063luA05.A2A("hscroll_copy_link_button");
        return c79063luA05.A2O();
    }
}
