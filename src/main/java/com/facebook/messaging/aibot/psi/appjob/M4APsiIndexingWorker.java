package com.facebook.messaging.aibot.psi.appjob;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36436HSr;
import p000X.C101754p6;
import p000X.C111405Ki;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C273418w;
import p000X.C49639Nrz;
import p000X.C4GJ;
import p000X.MWH;

/* loaded from: classes9.dex */
public final class M4APsiIndexingWorker extends Worker {
    public final Context A00;
    public final C273418w A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M4APsiIndexingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A01 = AbstractC36436HSr.A0f(context);
        this.A00 = C18N.A0D();
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
        C4GJ c4gjA0a = AbstractC22357AkI.A0a(fbUserSessionA04);
        new C101754p6(c4gjA0a).A00().addResultCallback(new C49639Nrz(4, fbUserSessionA04, c4gjA0a, this));
        return new C111405Ki();
    }
}
