package com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromgroupmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165617oR;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass271;
import p000X.C0K8;
import p000X.C0R7;
import p000X.C0X0;
import p000X.C1289065j;
import p000X.C26140CTq;
import p000X.C27815D5q;
import p000X.C29964E3f;
import p000X.C41681s6;
import p000X.EBN;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.InterfaceC23460v8;

/* loaded from: classes6.dex */
public final class RemoveMemberFromGroupMenuItemImplementation {
    public static final /* synthetic */ C0K8[] A0B = {new C0R7(RemoveMemberFromGroupMenuItemImplementation.class, "communityId", "getCommunityId()J", 0)};
    public long A00;
    public Context A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C41681s6 A04;
    public C26140CTq A05;
    public EBN A06;
    public MigColorScheme A07;
    public User A08;
    public Long A09;
    public InterfaceC23460v8 A0A;

    public final AnonymousClass271 A00() {
        ThreadKey threadKey;
        Long lA0j;
        AbstractC272018e.A05(83067);
        C26140CTq c26140CTq = this.A05;
        AbstractC22357AkI.A1U(this.A0A, A0B, 0, C27815D5q.A00(c26140CTq));
        long jA01 = C27815D5q.A01(c26140CTq);
        this.A00 = jA01;
        if (c26140CTq.A01 == EnumC28011By.A0E) {
            ThreadSummary threadSummary = c26140CTq.A02;
            if (threadSummary == null || (threadKey = threadSummary.A0i) == null || (lA0j = AbstractC165617oR.A0j(threadKey)) == null) {
                throw AnonymousClass001.A0O();
            }
            this.A09 = lA0j;
        }
        C41681s6 c41681s6 = this.A04;
        return AbstractC22364AkP.A0O(EnumC34131dQ.A2K, c41681s6, this.A07, c41681s6.A0C.getString(C1289065j.A00.A03(jA01) ? 2132031572 : 2132031563), C29964E3f.A00(this, 44));
    }
}
