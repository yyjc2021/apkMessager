package com.facebook.messaging.notify.plugins.mute.unmutemenuitem;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.HashMap;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC33059FjG;
import p000X.AbstractC33111FkA;
import p000X.AbstractC49542Gf;
import p000X.AbstractC68873Dk;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C07L;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2TH;
import p000X.C32705FZf;
import p000X.C4HN;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC28011By;
import p000X.FL9;
import p000X.G2T;

/* loaded from: classes7.dex */
public abstract class UnmuteMenuItemImplementation {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary) throws NumberFormatException {
        C18Q.A0J(0, threadSummary, context, c0x0, fbUserSession);
        C32705FZf c32705FZf = (C32705FZf) AbstractC272018e.A07(context, 100643);
        if (inboxTrackableItem != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("at", AbstractC33111FkA.A00(C0RG.A0N));
            AbstractC68873Dk.A00(fbUserSession).A04(inboxTrackableItem, "longpressinbox:unmute", mapA0w);
        }
        ThreadKey threadKey = threadSummary.A0g;
        String strA0g = threadKey != null ? C18O.A0g(threadKey) : null;
        long j = threadSummary.A06;
        String strValueOf = j > 0 ? String.valueOf(j) : null;
        C4HN c4hn = (C4HN) C273418w.A0D(c32705FZf.A02);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        c4hn.DGi(fbUserSession, threadSummary.A0c, threadKeyA0b, FL9.A09, strA0g, strValueOf);
        C07L c07l = c0x0.A0U;
        if (AbstractC165607oQ.A1a(c07l.A0B())) {
            return;
        }
        List listA0B = c07l.A0B();
        C24750yX.A0C(listA0B);
        FragmentActivity activity = ((Fragment) AbstractC12100Xa.A0W(listA0B)).getActivity();
        if (activity != null) {
            View viewA0B = ECF.A0B(activity);
            C24750yX.A0C(viewA0B);
            AbstractC49542Gf.A07(viewA0B, context.getString(threadKeyA0b.A18() ? 2132034889 : 2132034891));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean z;
        Capabilities capabilities;
        boolean zA0Q = C24750yX.A0Q(0, threadSummary, fbUserSession);
        C32705FZf c32705FZf = (C32705FZf) AbstractC93754aD.A0l(100643);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!ThreadKey.A0s(threadKeyA0b) && (!ThreadKey.A0f(threadKeyA0b) || !AbstractC33059FjG.A00(threadSummary))) {
            ThreadKey threadKey = threadSummary.A0g;
            EnumC28011By enumC28011By = threadSummary.A0c;
            if (enumC28011By != EnumC28011By.A0E || threadKey == null) {
                z = false;
                if (threadSummary.A2W && ((enumC28011By == null || enumC28011By != EnumC28011By.A09 || C18N.A1X(C273418w.A09(c32705FZf.A01), 36320704471253735L)) && !z)) {
                    G2T g2t = (G2T) C273418w.A0D(c32705FZf.A03);
                    C273418w.A0G(g2t.A01);
                    capabilities = threadSummary.A13;
                    if (((capabilities == null && capabilities.A00(19) == zA0Q) || (ECJ.A1P(g2t.A00, 98344) && C2TH.A04(threadSummary))) && G2T.A00(fbUserSession, threadSummary, g2t)) {
                        if (C2TH.A07(threadSummary) || ECJ.A1P(g2t.A00, 98344) || capabilities == null || capabilities.A00(19)) {
                            return zA0Q;
                        }
                        return false;
                    }
                }
            } else {
                C24750yX.A0D(ThreadKey.A09);
                boolean zEquals = threadKey.equals(ThreadKey.A09(-14L));
                z = true;
                if (!zEquals) {
                }
                if (threadSummary.A2W) {
                    G2T g2t2 = (G2T) C273418w.A0D(c32705FZf.A03);
                    C273418w.A0G(g2t2.A01);
                    capabilities = threadSummary.A13;
                    if (capabilities == null) {
                        if (C2TH.A07(threadSummary)) {
                        }
                        return zA0Q;
                    }
                    if (C2TH.A07(threadSummary)) {
                    }
                    return zA0Q;
                }
            }
        }
        return false;
    }
}
