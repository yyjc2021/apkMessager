package com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.groupthread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30379EKm;

/* loaded from: classes7.dex */
public final class GroupThreadLimitWarningDialogImplementation {
    public final int A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadSummary A04;
    public final C0K4 A05;
    public final Context A06;

    public GroupThreadLimitWarningDialogImplementation(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, int i) {
        C24750yX.A0G(context, 1);
        this.A06 = context;
        this.A00 = i;
        this.A04 = threadSummary;
        this.A01 = fbUserSession;
        this.A03 = C273518x.A00(100618);
        this.A02 = C273318u.A00(100617);
        this.A05 = AnonymousClass016.A00(C0RG.A0C, new C30379EKm(this, 27));
    }
}
