package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markunreadmenuitem;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C142136ks;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C29931Lm;
import p000X.C2TH;
import p000X.C34421dv;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC28011By;

/* loaded from: classes7.dex */
public abstract class MarkUnreadMenuItemImplementation {
    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Capabilities capabilities;
        C24750yX.A0H(fbUserSession, 1, threadSummary);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 49551);
        C271918d c271918dA00 = C271918d.A00(68673);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        C34421dv c34421dvA0E = ECI.A0E();
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By != null) {
            return (c34421dvA0E.A01() || C2TH.A09(threadSummary) || threadKeyA0b.A1K() || (C2TH.A07(threadSummary) && ((capabilities = threadSummary.A13) == null || !capabilities.A00(89))) || ThreadKey.A0s(threadKeyA0b) || ThreadKey.A0f(threadKeyA0b) || ((enumC28011By == EnumC28011By.A09 && !C18N.A1X(ECG.A0e(c271918dA00), 36320704471253735L)) || ((C142136ks) c29931LmA0L.get()).A00(threadSummary))) ? false : true;
        }
        throw AnonymousClass001.A0O();
    }
}
