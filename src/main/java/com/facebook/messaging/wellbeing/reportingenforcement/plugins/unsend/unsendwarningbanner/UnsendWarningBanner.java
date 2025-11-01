package com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner;

import android.R;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.AbstractC47232Mef;
import p000X.C135356Wf;
import p000X.C143016mQ;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4GU;
import p000X.C6YA;
import p000X.C82Y;
import p000X.ECF;
import p000X.LC1;
import p000X.MXF;
import p000X.NCJ;
import p000X.ViewOnClickListenerC48803NbG;
import p000X.ViewOnClickListenerC48805NbI;

/* loaded from: classes9.dex */
public final class UnsendWarningBanner {
    public C4GU A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final NCJ A03;
    public final MXF A04;
    public final C82Y A05;

    public UnsendWarningBanner(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = fbUserSession;
        this.A05 = (C82Y) AbstractC272018e.A05(67958);
        this.A03 = (NCJ) AbstractC272018e.A05(83193);
        this.A04 = (MXF) AbstractC272018e.A07(context, 131399);
        this.A02 = C273518x.A00(68559);
    }

    public static final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, LC1 lc1, UnsendWarningBanner unsendWarningBanner) {
        C273418w.A0G(unsendWarningBanner.A02);
        boolean zA00 = C143016mQ.A00(fbUserSession, threadSummary.A0i);
        String string = context.getString(zA00 ? 2132026194 : 2132026251);
        ECF.A1Y(string);
        lc1.A01(new C6YA(null, null, null, null, AbstractC47232Mef.A00(new ViewOnClickListenerC48805NbI(1, context, fbUserSession, threadSummary, lc1, unsendWarningBanner), C18N.A0t(context, 2132026249)), AbstractC47232Mef.A00(new ViewOnClickListenerC48803NbG(3, fbUserSession, threadSummary, unsendWarningBanner, lc1), C18N.A0t(context, R.string.ok)), null, "ls://circleicon?icon=undo&iconColor=staticwhite&circleColor=blue", context.getString(zA00 ? 2132026193 : 2132026250), string, C135356Wf.class, null, 0, false));
        NCJ.A00(unsendWarningBanner.A03, threadSummary, "show");
        unsendWarningBanner.A05.A00();
    }
}
