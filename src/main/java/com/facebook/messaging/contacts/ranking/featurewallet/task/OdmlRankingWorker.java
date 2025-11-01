package com.facebook.messaging.contacts.ranking.featurewallet.task;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import p000X.AbstractC123935sT;
import p000X.AbstractC272018e;
import p000X.C111405Ki;
import p000X.C123925sS;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C19p;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44L;
import p000X.C45051LMe;
import p000X.C5XT;
import p000X.MWH;

/* loaded from: classes4.dex */
public final class OdmlRankingWorker extends Worker {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdmlRankingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A00 = context;
        this.A02 = C273318u.A01(context, 65552);
        this.A01 = C273318u.A00(99478);
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        String strA01 = this.mWorkerParams.A02.A01("score_type");
        if (strA01 == null) {
            C18960nH.A0F("OdmlRankingWorker", "Score type is empty!");
            return new C45051LMe();
        }
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A02);
        String str = ((FbUserSessionImpl) fbUserSessionA04).A00;
        String strA012 = this.mWorkerParams.A02.A01("user_id");
        if (strA012 == null || !strA012.equals(str)) {
            C44L.A00(this.A00).A05("odml_contact_score_ranking_task");
            ((C5XT) C273418w.A0D(this.A01)).A03("Cancelling current task due to changed user");
        } else {
            ((C123925sS) AbstractC272018e.A05(99473)).A00(fbUserSessionA04, AbstractC123935sT.A00(strA01));
        }
        return new C111405Ki();
    }
}
