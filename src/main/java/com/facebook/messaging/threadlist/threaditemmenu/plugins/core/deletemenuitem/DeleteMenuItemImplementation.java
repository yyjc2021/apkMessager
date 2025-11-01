package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.deletemenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C118315hS;
import p000X.C139736gO;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2TH;
import p000X.C34420GQm;
import p000X.CO7;
import p000X.CZQ;
import p000X.ECF;
import p000X.ECI;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.EnumC35341fo;
import p000X.GBT;
import p000X.GSZ;
import p000X.GnW;

/* loaded from: classes7.dex */
public final class DeleteMenuItemImplementation {
    public FbUserSession A00;
    public C273418w A01;

    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        if (C2TH.A08(threadSummary)) {
            ECI.A0S().A0G(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), z);
        } else if (C2TH.A07(threadSummary)) {
            C272118f.A01(68126);
            C118315hS.A0B(CO7.A0M, 16, ECF.A08(threadSummary), z);
        }
    }

    public final C34420GQm A01(Context context) {
        int i = C18N.A1X(C1CO.A0A(context), 36311251248286673L) ? 2132035556 : 2132034109;
        GSZ gsz = new GSZ();
        gsz.A00 = 33;
        gsz.A05(EnumC34131dQ.A7h);
        GSZ.A02(context, gsz, i);
        GSZ.A01(context, gsz, 2132034110);
        return C34420GQm.A00(gsz, "delete");
    }

    public final void A02(Context context, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        AbstractC93764aE.A13(context, threadSummary, c0x0);
        C18O.A1N(enumC35341fo, 4, fbUserSession);
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By != null && enumC28011By == EnumC28011By.A0V) {
            ((CZQ) AbstractC272018e.A07(context, 82766)).A01(context, c0x0, fbUserSession, threadSummary, "pending", C18P.A0i());
            return;
        }
        if (callerContext == null) {
            callerContext = CallerContext.A0B("DeleteMenuItemImplementation");
        }
        CallerContext callerContextA03 = CallerContext.A03(callerContext, "DeleteMenuItemImplementation");
        C273418w.A0G(this.A01);
        new GBT(context, c0x0, fbUserSession, callerContextA03).A00(threadSummary, new GnW(fbUserSession, threadSummary, this), enumC35341fo);
        ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, AbstractC22352AkD.A0b(threadSummary), "entrypoint_thread_list");
    }
}
