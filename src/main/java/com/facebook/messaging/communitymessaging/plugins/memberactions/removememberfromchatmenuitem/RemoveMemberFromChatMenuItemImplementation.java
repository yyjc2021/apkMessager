package com.facebook.messaging.communitymessaging.plugins.memberactions.removememberfromchatmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import p000X.AbstractC165627oS;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass271;
import p000X.C0X0;
import p000X.C18O;
import p000X.C22724AqU;
import p000X.C26140CTq;
import p000X.C29964E3f;
import p000X.C41681s6;
import p000X.EBN;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class RemoveMemberFromChatMenuItemImplementation {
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
        String strA0g;
        Long lValueOf;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        ThreadSummary threadSummary = this.A06.A02;
        String strA0g2 = null;
        if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
            strA0g = null;
            if (threadSummary == null) {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                strA0g2 = C18O.A0g(threadKey);
            }
            c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, null, null, "profile_bottom_sheet", "remove_member_from_chat_rendered", "thread_view", null, null));
            C41681s6 c41681s6 = this.A05;
            return AbstractC22364AkP.A0O(EnumC34131dQ.A2K, c41681s6, this.A08, c41681s6.A0C.getString(2132031562), C29964E3f.A00(this, 43));
        }
        strA0g = C18O.A0g(threadKey2);
        lValueOf = Long.valueOf(threadSummary.A06);
        String strValueOf2 = String.valueOf(lValueOf);
        if (threadSummary != null) {
            strA0g2 = C18O.A0g(threadKey);
        }
        c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf2, strA0g2, null, null, "profile_bottom_sheet", "remove_member_from_chat_rendered", "thread_view", null, null));
        C41681s6 c41681s62 = this.A05;
        return AbstractC22364AkP.A0O(EnumC34131dQ.A2K, c41681s62, this.A08, c41681s62.A0C.getString(2132031562), C29964E3f.A00(this, 43));
    }
}
