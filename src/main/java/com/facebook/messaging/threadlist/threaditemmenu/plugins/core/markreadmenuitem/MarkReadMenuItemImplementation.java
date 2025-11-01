package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.markreadmenuitem;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C117575fp;
import p000X.C142136ks;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C29931Lm;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C34421dv;
import p000X.C51462Po;
import p000X.ECG;
import p000X.ECI;
import p000X.EnumC28011By;
import p000X.HQM;

/* loaded from: classes7.dex */
public abstract class MarkReadMenuItemImplementation {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 0);
        C18Q.A0W(fbUserSession, threadSummary, c0x0);
        C51462Po c51462Po = (C51462Po) AbstractC272018e.A05(67697);
        C271918d c271918dA00 = C271918d.A00(98353);
        C117575fp c117575fp = (C117575fp) C1C7.A02(context, fbUserSession, 49297);
        if (C18N.A1X(AbstractC93744aC.A0L(c51462Po.A00), 2342157984202499344L)) {
            ((HQM) c271918dA00.get()).BiH(fbUserSession, AbstractC22352AkD.A0b(threadSummary));
        }
        ThreadKey threadKey = threadSummary.A0i;
        if ((!ThreadKey.A0q(threadKey) || !threadSummary.A2U) && (!ThreadKey.A0k(threadKey) || !C2P5.A0H(threadSummary))) {
            c117575fp.A03.get();
            C117575fp.A01(threadSummary, c117575fp, true, true);
            return;
        }
        ConfirmReadDialog confirmReadDialog = new ConfirmReadDialog();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_summary", threadSummary);
        confirmReadDialog.setArguments(bundleA0G);
        confirmReadDialog.A0x(c0x0, null);
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Capabilities capabilities;
        boolean zA1a = AbstractC22361AkM.A1a(context, fbUserSession, threadSummary);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(context, fbUserSession, 49551);
        C271918d c271918dA00 = C271918d.A00(68673);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        C34421dv c34421dvA0E = ECI.A0E();
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null) {
            throw AnonymousClass001.A0O();
        }
        if (c34421dvA0E.A01() || C2TH.A09(threadSummary) || threadKeyA0b.A1K() || ((C2TH.A07(threadSummary) && ((capabilities = threadSummary.A13) == null || capabilities.A00(89) != zA1a)) || ThreadKey.A0s(threadKeyA0b) || ThreadKey.A0f(threadKeyA0b) || (enumC28011By == EnumC28011By.A09 && !C18N.A1X(ECG.A0e(c271918dA00), 36320704471253735L)))) {
            return false;
        }
        return ((C142136ks) c29931Lm.get()).A00(threadSummary);
    }
}
