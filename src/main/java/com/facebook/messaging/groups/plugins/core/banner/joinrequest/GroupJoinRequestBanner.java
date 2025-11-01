package com.facebook.messaging.groups.plugins.core.banner.joinrequest;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.C0M4;
import p000X.C113355Tl;
import p000X.C18P;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27618Cyj;
import p000X.C2TH;
import p000X.C6YA;
import p000X.CY6;
import p000X.DAX;
import p000X.ECG;
import p000X.ECH;
import p000X.InterfaceC165037nE;
import p000X.ViewOnClickListenerC34483GaG;

/* loaded from: classes7.dex */
public final class GroupJoinRequestBanner {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public GroupJoinRequestBanner(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A05 = context;
        this.A01 = fbUserSession;
        this.A02 = ECG.A0N();
        this.A03 = C273318u.A00(147814);
        this.A04 = AbstractC165607oQ.A0K();
    }

    public static final C6YA A00(Context context, GroupJoinRequestBanner groupJoinRequestBanner, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, int i) {
        boolean zA08 = C2TH.A08(threadSummary);
        C273418w c273418wA00 = C273518x.A00(83060);
        if (threadSummary.A0i.A17() && !groupJoinRequestBanner.A00) {
            DAX.A00((DAX) C273418w.A0D(c273418wA00)).A02(DAX.A02(threadSummary));
            groupJoinRequestBanner.A00 = true;
        }
        return new C6YA(new ViewOnClickListenerC34483GaG(3, interfaceC165037nE, c273418wA00, groupJoinRequestBanner, threadSummary), null, null, null, null, null, null, AbstractC93724aA.A00(zA08 ? 1297 : 1298), AbstractC22360AkL.A0r(context.getResources(), i, R.plurals._name_removed__res_0x7f1200c3), ECH.A0u(context, zA08 ? 2132031212 : 2132023352), null, null, 0, false);
    }

    public static final boolean A01(GroupJoinRequestBanner groupJoinRequestBanner, ThreadSummary threadSummary) {
        if (threadSummary.A0i.A17()) {
            FbUserSession fbUserSession = groupJoinRequestBanner.A01;
            return ((CY6) AbstractC29061Hl.A06(fbUserSession, 83062)).A01(threadSummary) && !((C27618Cyj) C272118f.A01(83061)).A01(fbUserSession, threadSummary.A06);
        }
        C0M4 c0m4 = groupJoinRequestBanner.A02.A00;
        if (((C113355Tl) c0m4.get()).A07(threadSummary)) {
            return ((C113355Tl) c0m4.get()).A06(threadSummary) && ((C113355Tl) c0m4.get()).A09(threadSummary);
        }
        C273418w.A0G(groupJoinRequestBanner.A03);
        return threadSummary.Aqk().A06.A00 == null;
    }
}
