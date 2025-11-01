package p000X;

import android.os.Bundle;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fury.context.ReqContext;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.1Bt */
/* loaded from: classes2.dex */
public final class C27971Bt implements CallerContextable {
    public static final String __redex_internal_original_name = "ThreadsPrefetcher";
    public final C273418w A00 = C273318u.A00(100895);

    public final void A00(final FbUserSession fbUserSession, CallerContext callerContext, BlueServiceOperationFactory blueServiceOperationFactory, EnumC28011By enumC28011By) {
        int i;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(blueServiceOperationFactory, 1);
        C02M.A04("KickOffThreadPrefetcher", enumC28011By.dbName, "%s.%s", -1706907919);
        try {
            final C1CN c1cn = (C1CN) C1C7.A01(null, null, fbUserSession, 68037);
            EnumC28011By enumC28011By2 = EnumC28011By.A0M;
            int iAxI = enumC28011By == enumC28011By2 ? (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011061401L) : 0;
            EnumC28201Db enumC28201Db = EnumC28201Db.A02;
            ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L);
            FetchThreadListParams fetchThreadListParams = new FetchThreadListParams(EnumC28211Dd.A03, RequestPriority.A00, enumC28011By, enumC28201Db, null, null, C0RG.A00, null, iAxI, 0);
            Bundle bundle = new Bundle();
            bundle.putParcelable("fetchThreadListParams", fetchThreadListParams);
            C28261Dk c28261Dk = (C28261Dk) C1C7.A01(null, null, fbUserSession, 68079);
            if (enumC28011By == enumC28011By2 && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039725020L)) {
                final SettableFuture settableFutureA0f = C18N.A0f();
                c28261Dk.A00 = settableFutureA0f;
                ((Handler) c1cn.A02.getValue()).post(new Runnable() { // from class: X.3ZB
                    public static final String __redex_internal_original_name = "ThreadsPrefetcher$fetchThreadList$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C114295Yt c114295Yt = new C114295Yt(fbUserSession);
                        EnumC28011By enumC28011By3 = EnumC28011By.A0M;
                        String str = enumC28011By3.dbName;
                        C24750yX.A0C(str);
                        Integer numA02 = enumC28011By3.A02();
                        Long lA0b = numA02 != null ? C18O.A0b(numA02) : null;
                        Executor executor = (Executor) c1cn.A01.getValue();
                        final SettableFuture settableFuture = settableFutureA0f;
                        c114295Yt.A00(new InterfaceC21957AdG() { // from class: X.3Rs
                            @Override // p000X.InterfaceC21957AdG
                            public final void CQR(List list) {
                                if (list != null) {
                                    settableFuture.set(C18N.A17(list, AnonymousClass002.A06()));
                                    list.size();
                                }
                            }
                        }, 0, lA0b, str, null, null, executor, 20, true, false, true, false, true, true, false, false, false, false);
                    }
                });
                i = 200046003;
            } else {
                C1ER c1erA01 = C1EO.A01(bundle, fbUserSession, callerContext, blueServiceOperationFactory, "fetch_thread_list", 1, -1893517302);
                c1erA01.A09 = true;
                C1EZ c1ezA00 = C1ER.A00(c1erA01, false);
                C24750yX.A0C(c1ezA00);
                C1E6.A0E(new C4CG() { // from class: X.1NC
                    public final ReqContext A00;
                    public final /* synthetic */ CallerContext A01;
                    public final /* synthetic */ FetchThreadListParams A02;
                    public final /* synthetic */ C27971Bt A03;

                    public C1NC(CallerContext callerContext2, FetchThreadListParams fetchThreadListParams2, C27971Bt this) {
                        c27971Bt = this;
                        fetchThreadListParams = fetchThreadListParams2;
                        callerContext = callerContext2;
                        ReqContext reqContextA04 = C03H.A04(C27971Bt.__redex_internal_original_name, 0);
                        reqContextA04.close();
                        this.A00 = reqContextA04;
                    }

                    @Override // p000X.C45I
                    public /* bridge */ /* synthetic */ void A02(Object obj) {
                        ThreadsCollection threadsCollection;
                        ImmutableList immutableList;
                        OperationResult operationResult = (OperationResult) obj;
                        C24750yX.A0G(operationResult, 0);
                        FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) operationResult.A0A();
                        if (fetchThreadListResult == null || (threadsCollection = fetchThreadListResult.A07) == null || (immutableList = threadsCollection.A01) == null) {
                            return;
                        }
                        immutableList.size();
                    }

                    @Override // p000X.C45I
                    public void A03(Throwable th) {
                        C24750yX.A0G(th, 0);
                        ReqContext reqContext = this.A00;
                        ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), 0);
                        C27971Bt c27971Bt = c27971Bt;
                        FetchThreadListParams fetchThreadListParams2 = fetchThreadListParams;
                        CallerContext callerContext2 = callerContext;
                        try {
                            C3J7 c3j7 = (C3J7) C273418w.A0D(c27971Bt.A00);
                            String str = callerContext2.A04;
                            if (str == null) {
                                str = XplatRemoteAsset.UNKNOWN;
                            }
                            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "callerContext", (Object) str);
                            C24750yX.A0C(immutableMapM424of);
                            c3j7.A00(fetchThreadListParams2, C27971Bt.__redex_internal_original_name, th, immutableMapM424of);
                            if (reqContextA02 != null) {
                                reqContextA02.close();
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                C0GM.A00(reqContextA02, th2);
                                throw th3;
                            }
                        }
                    }
                }, c1ezA00, (Executor) c1cn.A01.getValue());
                i = -602414562;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1498082786);
            throw th;
        }
    }
}
