package com.facebook.messaging.notify.plugins.mute.mutemenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C05A;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C22369AkV;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C2PZ;
import p000X.C2TH;
import p000X.C35039GjW;
import p000X.C40321pS;
import p000X.CO7;
import p000X.ECI;
import p000X.FL9;
import p000X.GBQ;
import p000X.GEZ;

/* loaded from: classes7.dex */
public abstract class MuteMenuItemImplementation {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary) {
        C24750yX.A0G(c0x0, 0);
        AbstractC93764aE.A0k(1, threadSummary, context, fbUserSession);
        GBQ gbq = (GBQ) AbstractC272018e.A07(context, 100642);
        ThreadKey threadKey = threadSummary.A0g;
        FL9 fl9 = ECI.A0t(threadSummary.A0h) == ThreadKey.A0A ? FL9.A0A : FL9.A09;
        long j = threadSummary.A06;
        if (threadKey != null) {
            ThreadKey threadKey2 = threadSummary.A0i;
            if (threadKey2.A17()) {
                long jA0w = threadKey.A0w();
                GEZ.A01(context, fbUserSession, new C35039GjW(context, c0x0, fbUserSession, inboxTrackableItem, threadSummary, fl9, gbq, String.valueOf(jA0w), j), threadKey2, jA0w);
                return;
            } else if (threadKey2.A1I()) {
                String strA0g = C18O.A0g(threadKey);
                GBQ.A00(context, c0x0, fbUserSession, inboxTrackableItem, threadSummary, fl9, gbq, ((C40321pS) AbstractC272018e.A07(context, 16689)).A02(C2PZ.A00(threadKey)).A02() ^ true ? C18N.A0t(context, 2132033630) : null, strA0g, String.valueOf(j));
                return;
            }
        }
        boolean zA07 = C2TH.A07(threadSummary);
        FL9 fl92 = FL9.A09;
        if (!zA07) {
            GBQ.A00(context, c0x0, fbUserSession, inboxTrackableItem, threadSummary, fl92, gbq, null, null, null);
            return;
        }
        GBQ.A00(context, c0x0, fbUserSession, inboxTrackableItem, threadSummary, fl92, gbq, null, null, null);
        C273418w.A0G(gbq.A02);
        C22369AkV.A05(CO7.A0M, null, C05A.A0E(), 14, 3, 3);
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary, Capabilities capabilities) {
        AbstractC93764aE.A13(threadSummary, capabilities, fbUserSession);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(C18N.A0D(), 100642);
        return threadSummary.A0i.A1O() ? capabilities.A00(19) && ((GBQ) c271918dA0J.get()).A01(fbUserSession, threadSummary) : ((GBQ) c271918dA0J.get()).A01(fbUserSession, threadSummary);
    }
}
