package com.facebook.messaging.contacts.ranking.featurewallet.task;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import p000X.AbstractC18180ln;
import p000X.AbstractC272018e;
import p000X.C111405Ki;
import p000X.C18P;
import p000X.C34177GAy;
import p000X.C45051LMe;
import p000X.MWH;

/* loaded from: classes7.dex */
public final class FeatureFetchWorker extends Worker {
    public final Context A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureFetchWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A00 = context;
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        int iA00 = this.mWorkerParams.A02.A00("feature_set_id", 0);
        String strA01 = this.mWorkerParams.A02.A01("viewer_id");
        if (strA01 == null) {
            strA01 = "";
        }
        if (AbstractC18180ln.A0g(strA01) == null) {
            return new C45051LMe();
        }
        ((C34177GAy) AbstractC272018e.A05(99470)).A00(this.A00, strA01, iA00);
        return new C111405Ki();
    }
}
