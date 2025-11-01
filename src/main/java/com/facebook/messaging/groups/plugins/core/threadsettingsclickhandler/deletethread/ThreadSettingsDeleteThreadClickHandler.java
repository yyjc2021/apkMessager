package com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.deletethread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165617oR;
import p000X.C0X0;
import p000X.C118315hS;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2TH;
import p000X.CO7;
import p000X.ECF;
import p000X.ECI;
import p000X.HPU;

/* loaded from: classes7.dex */
public final class ThreadSettingsDeleteThreadClickHandler {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public HPU A04;

    public static final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        if (C2TH.A08(threadSummary)) {
            ECI.A0S().A0G(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), z);
        } else if (C2TH.A07(threadSummary)) {
            C272118f.A01(68126);
            long jA08 = ECF.A08(threadSummary);
            C24750yX.A0G(fbUserSession, 0);
            C118315hS.A0B(CO7.A0V, 27, jA08, z);
        }
    }
}
