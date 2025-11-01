package com.facebook.messaging.notify.generic;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC09850Mz;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AbstractC872243y;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C101854pJ;
import p000X.C111405Ki;
import p000X.C112695Px;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1E6;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C35949H8n;
import p000X.InterfaceC90234Iy;
import p000X.MWH;

/* loaded from: classes7.dex */
public final class GenericNotificationWorker extends Worker {
    public final C1ZI A00;
    public final Context A01;
    public final WorkerParameters A02;
    public final C1ZH A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericNotificationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A02 = workerParameters;
        this.A01 = context;
        C1ZH c1zh = (C1ZH) C272118f.A01(16645);
        this.A03 = c1zh;
        this.A00 = c1zh.A00("notification_instance");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    @Override // androidx.work.Worker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MWH doWork() throws Resources.NotFoundException {
        C101854pJ c101854pJ = this.A02.A02;
        String strA01 = c101854pJ.A01("wa_push_id");
        if (strA01 == null) {
            strA01 = "";
        }
        String strA0I = AbstractC18130li.A0I(strA01, "_", strA01);
        AbstractC872243y.A00().C7m(strA01);
        String strA012 = c101854pJ.A01(AbstractC76793hO.A00(238));
        if (strA012 != null) {
            Parcelable.Creator creator = ViewerContext.CREATOR;
            C24750yX.A0D(creator);
            ViewerContext viewerContext = (ViewerContext) AbstractC09850Mz.A00(creator, strA012);
            if (viewerContext != null) {
                FbUserSession fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
                if (fbUserSessionA06 == null) {
                    FbUserSession fbUserSession = C19p.A07;
                    fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC93754aD.A0l(65552));
                }
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA06, 98374);
                Context context = this.A01;
                C273418w c273418wA01 = C273318u.A01(context, 66317);
                C112695Px c112695Px = (C112695Px) C273318u.A05(context, 82912);
                String strA013 = c101854pJ.A01("thread_id");
                String strA014 = c101854pJ.A01("envelope_type");
                User userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), strA013);
                SettableFuture settableFutureA04 = c112695Px.A04(fbUserSessionA06, userA0i, true);
                long jNow = C18P.A0P().now() - 1000;
                String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132032909);
                String strA015 = c101854pJ.A01("fallback_message");
                if (strA015 == null) {
                    strA015 = strA0k;
                }
                C1E6.A0E(new C35949H8n(c273418wA02, c273418wA01, this, userA0i, strA01, strA0I, strA013, strA014, strA015, jNow), settableFutureA04, AbstractC93734aB.A1F(16436));
                return new C111405Ki();
            }
        }
    }
}
