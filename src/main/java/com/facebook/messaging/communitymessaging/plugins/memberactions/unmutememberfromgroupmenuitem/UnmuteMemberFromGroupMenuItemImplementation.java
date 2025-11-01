package com.facebook.messaging.communitymessaging.plugins.memberactions.unmutememberfromgroupmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165617oR;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass271;
import p000X.C0X0;
import p000X.C1289065j;
import p000X.C26140CTq;
import p000X.C273418w;
import p000X.C27815D5q;
import p000X.C29969E3k;
import p000X.C41681s6;
import p000X.EBN;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class UnmuteMemberFromGroupMenuItemImplementation {
    public long A00;
    public long A01;
    public Context A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C41681s6 A05;
    public C26140CTq A06;
    public EBN A07;
    public MigColorScheme A08;
    public User A09;
    public Long A0A;

    public final AnonymousClass271 A00() {
        ThreadKey threadKey;
        Long lA0j;
        C273418w c273418wA02 = AbstractC29061Hl.A02(this.A04, 67866);
        AbstractC272018e.A05(83067);
        C26140CTq c26140CTq = this.A06;
        this.A00 = C27815D5q.A00(c26140CTq);
        long jA01 = C27815D5q.A01(c26140CTq);
        this.A01 = jA01;
        if (c26140CTq.A01 == EnumC28011By.A0E) {
            ThreadSummary threadSummary = c26140CTq.A02;
            if (threadSummary == null || (threadKey = threadSummary.A0i) == null || (lA0j = AbstractC165617oR.A0j(threadKey)) == null) {
                throw AnonymousClass001.A0O();
            }
            this.A0A = lA0j;
        }
        C41681s6 c41681s6 = this.A05;
        return AbstractC22364AkP.A0O(EnumC34131dQ.A51, c41681s6, this.A08, c41681s6.A0C.getString(C1289065j.A00.A03(jA01) ? 2132034962 : 2132034961), new C29969E3k(39, c273418wA02, this));
    }
}
