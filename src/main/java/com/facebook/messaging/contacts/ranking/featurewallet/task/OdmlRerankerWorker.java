package com.facebook.messaging.contacts.ranking.featurewallet.task;

import android.app.ActivityManager;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.ArrayList;
import p000X.AbstractC122935qb;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass456;
import p000X.C104234uA;
import p000X.C1070651d;
import p000X.C111405Ki;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28061Ce;
import p000X.C44L;
import p000X.C45051LMe;
import p000X.C49639Nrz;
import p000X.C4EC;
import p000X.C4K0;
import p000X.MWH;

/* loaded from: classes9.dex */
public final class OdmlRerankerWorker extends Worker implements C4EC {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final Context A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OdmlRerankerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A07 = context;
        FbUserSession fbUserSessionA0K = C18P.A0K();
        this.A00 = fbUserSessionA0K;
        this.A06 = C18N.A0D();
        this.A02 = AbstractC29061Hl.A02(fbUserSessionA0K, 99116);
        this.A01 = AbstractC93734aB.A0d();
        this.A05 = C18N.A0L();
        this.A04 = C273318u.A00(99879);
        this.A03 = C273518x.A00(65878);
        if (((C104234uA) C273418w.A0D(this.A04)).A0F) {
            ((AnonymousClass456) C273418w.A0D(this.A03)).CmS(this);
        }
    }

    @Override // p000X.C4EC
    public void DG0(C4K0 c4k0) {
        C24750yX.A0G(c4k0, 0);
        if (((C104234uA) C273418w.A0D(this.A04)).A0F) {
            int iOrdinal = c4k0.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 5) {
                C44L.A00(this.A06).A05("odmlRerankerWorker");
            }
        }
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        try {
            if (((C104234uA) C273418w.A0D(this.A04)).A08 > 0) {
                ActivityManager activityManagerA0C = AbstractC165637oT.A0C(this.A06);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManagerA0C.getMemoryInfo(memoryInfo);
                if (memoryInfo.availMem / 1048576 < ((C104234uA) C273418w.A0D(this.A04)).A08) {
                    return new C45051LMe();
                }
            }
            if (isStopped() && ((C104234uA) C273418w.A0D(this.A04)).A0E) {
                return new C45051LMe();
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            int i = ((C104234uA) C273418w.A0D(this.A04)).A0G ? -1000 : 0;
            synchronized (this) {
                ((C1070651d) C273418w.A0D(this.A02)).A08(new C49639Nrz(6, arrayListA0t2, arrayListA0t, this), i);
            }
            if (isStopped() && ((C104234uA) C273418w.A0D(this.A04)).A0E) {
                return new C45051LMe();
            }
            String str = ((FbUserSessionImpl) this.A00).A00;
            C28061Ce c28061Ce = AbstractC122935qb.A00;
            C18P.A13(this.A01.A00, C273418w.A0A(this.A05), C28061Ce.A01.A03(AbstractC122935qb.A00.A06("odml_reranker_last_run"), str));
            return new C111405Ki();
        } catch (Exception e) {
            C18960nH.A0H("OdmlRerankerWorker", "doWork() failed odmlRerankerWorker", e);
            return new C45051LMe();
        }
    }

    @Override // p000X.AbstractC44838L7w
    public void onStopped() {
        if (((C104234uA) C273418w.A0D(this.A04)).A0F) {
            ((AnonymousClass456) C273418w.A0D(this.A03)).DGz(this);
        }
    }
}
