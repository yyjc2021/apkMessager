package p000X;

import android.database.SQLException;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ru */
/* loaded from: classes2.dex */
public final class C62242ru extends C4CG {

    /* renamed from: $t */
    public final int f144$t;
    public final Object A00;
    public final Object A01;

    public C62242ru(C28M c28m, C37061is c37061is, int i) {
        this.f144$t = i;
        this.A01 = c37061is;
        this.A00 = c28m;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String string;
        C35261ff c35261ff;
        String str;
        OperationResult operationResult = (OperationResult) obj;
        if (this.f144$t != 0) {
            C24750yX.A0G(operationResult, 0);
            C37061is c37061is = (C37061is) this.A01;
            c37061is.A02 = null;
            C28M c28m = c37061is.A09;
            Bundle bundle = operationResult.resultDataBundle;
            if (bundle == null || (string = bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE)) == null) {
                string = XplatRemoteAsset.UNKNOWN;
            }
            c37061is.A09 = null;
            FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) operationResult.A0A();
            C28M c28m2 = (C28M) this.A00;
            if (fetchThreadListResult == null) {
                C24750yX.A08();
            } else {
                if (c37061is.A08 == null) {
                    C18960nH.A0F(C37061is.__redex_internal_original_name, "mCurrentParams is null in onFetchThreadsSucceeded.");
                } else {
                    DataFetchDisposition dataFetchDisposition = fetchThreadListResult.A02;
                    C24750yX.A0B(dataFetchDisposition);
                    C37091iv c37091iv = C37091iv.A04;
                    ThreadsCollection threadsCollection = fetchThreadListResult.A07;
                    C24750yX.A0B(threadsCollection);
                    long j = fetchThreadListResult.A00;
                    EnumC37101iw enumC37101iw = c28m2.A04;
                    C24750yX.A0G(enumC37101iw, 2);
                    C37091iv c37091iv2 = new C37091iv(dataFetchDisposition, threadsCollection, enumC37101iw, j);
                    long jA00 = C273418w.A00(c37061is.A0C);
                    c37061is.A0Q.put(c28m2.A03, c37091iv2);
                    C28N c28nA00 = C37061is.A00(c37061is);
                    C28M c28m3 = c37061is.A08;
                    if (c28m3 != null) {
                        EnumC28211Dd enumC28211Dd = c37061is.A04;
                        if (enumC28211Dd != null) {
                            StringBuilder sbA0l = AnonymousClass001.A0l(128);
                            sbA0l.append(c28m3);
                            sbA0l.append(", lastDataFreshnessParam=");
                            sbA0l.append(enumC28211Dd);
                            sbA0l.append(", dataFreshness=");
                            sbA0l.append(dataFetchDisposition);
                            AnonymousClass001.A1G(sbA0l);
                            String strA0e = AnonymousClass001.A0e(C37061is.A01(c37061is, null), sbA0l);
                            C24750yX.A0C(strA0e);
                            c28nA00.A00(c28m2, strA0e);
                            ((MessagingPerformanceLogger) C273418w.A0D(c37061is.A0H)).A0h("thread_list_loaded");
                            C273418w.A0G(c37061is.A0F);
                            if (dataFetchDisposition.A04.asBoolean(false) || (c37061is.A05 != EnumC28011By.A0V && jA00 - c37091iv2.A00 >= 1800000)) {
                                C37061is.A06(c28m2, c37091iv2, c37061is);
                                C28M c28m4 = c37061is.A08;
                                C24750yX.A0F(c28m4);
                                C37061is.A03(EnumC28211Dd.A02, c28m4, c37061is);
                            } else {
                                C37061is.A06(c28m2, c37091iv2, c37061is);
                                C28M c28m5 = c37061is.A08;
                                if (c28m5 != null) {
                                    C37061is.A05(c28m5, c37091iv2, c37061is);
                                    if (c28m != null) {
                                        C37061is.A07(c28m, c37061is, "onFetchThreadsSucceeded");
                                    }
                                }
                                C24750yX.A08();
                            }
                        } else {
                            Preconditions.checkNotNull(enumC28211Dd);
                        }
                    } else {
                        Preconditions.checkNotNull(c28m3);
                    }
                }
                C0M4 c0m4 = c37061is.A0M.A00;
                ((C35261ff) C273418w.A0D(((C480729s) c0m4.get()).A00)).A01("android_messenger_thread_list_load_threads_success");
                c35261ff = (C35261ff) C273418w.A0D(((C480729s) c0m4.get()).A00);
                str = "android_messenger_thread_list_load_threads_from_";
            }
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(operationResult, 0);
        C37061is c37061is2 = (C37061is) this.A01;
        c37061is2.A01 = null;
        FetchMoreThreadsResult fetchMoreThreadsResult = (FetchMoreThreadsResult) operationResult.A0A();
        C28M c28m6 = (C28M) this.A00;
        Bundle bundle2 = operationResult.resultDataBundle;
        C24750yX.A0C(bundle2);
        C24750yX.A0F(fetchMoreThreadsResult);
        Bundle bundle3 = operationResult.resultDataBundle;
        if (bundle3 == null || (string = bundle3.getString(Property.SYMBOL_Z_ORDER_SOURCE)) == null) {
            string = XplatRemoteAsset.UNKNOWN;
        }
        Map map = c37061is2.A0Q;
        EnumC28201Db enumC28201Db = c28m6.A03;
        C37091iv c37091iv3 = (C37091iv) map.get(enumC28201Db);
        if (c37091iv3 != null) {
            int i = c28m6.A00;
            Map map2 = c37061is2.A0P;
            C57372hc c57372hc = (C57372hc) map2.get(enumC28201Db);
            if (c57372hc == null) {
                c57372hc = new C57372hc();
                c57372hc.A01 = i;
                c57372hc.A00 = 0;
                map2.put(enumC28201Db, c57372hc);
            }
            c57372hc.A00++;
            ThreadsCollection threadsCollection2 = fetchMoreThreadsResult.A03;
            C24750yX.A0B(threadsCollection2);
            DataFetchDisposition dataFetchDisposition2 = fetchMoreThreadsResult.A01;
            C24750yX.A0B(dataFetchDisposition2);
            C37061is.A00(c37061is2).A00(c28m6, C37061is.A01(c37061is2, null));
            Parcelable.Creator creator = ThreadsCollection.CREATOR;
            ThreadsCollection threadsCollectionA00 = AbstractC127625zp.A00(c37091iv3.A02, threadsCollection2);
            long j2 = c37091iv3.A00;
            EnumC37101iw enumC37101iw2 = c28m6.A04;
            C24750yX.A0G(enumC37101iw2, 2);
            C37091iv c37091iv4 = new C37091iv(dataFetchDisposition2, threadsCollectionA00, enumC37101iw2, j2);
            map.put(enumC28201Db, c37091iv4);
            C37061is.A06(c28m6, c37091iv4, c37061is2);
            C37061is.A05(c28m6, c37091iv4, c37061is2);
            if (bundle2.containsKey(Property.SYMBOL_Z_ORDER_SOURCE)) {
                C273418w.A0C(c37061is2.A0K).markerAnnotate(5505136, c37061is2.A00, bundle2.getString(Property.SYMBOL_Z_ORDER_SOURCE), -1);
            }
            C0M4 c0m42 = c37061is2.A0K.A00;
            C18N.A0W(c0m42).markerAnnotate(5505136, c37061is2.A00, "inbox_subtabs_enabled", C18N.A1X(C1CO.A08(), 36320257794654340L));
            C18N.A0W(c0m42).markerEnd(5505136, c37061is2.A00, (short) 2);
        }
        C0M4 c0m43 = c37061is2.A0M.A00;
        ((C35261ff) C273418w.A0D(((C480729s) c0m43.get()).A00)).A01("android_messenger_thread_list_load_more_threads_success");
        c35261ff = (C35261ff) C273418w.A0D(((C480729s) c0m43.get()).A00);
        str = "android_messenger_thread_list_load_more_threads_from_";
        c35261ff.A01(AbstractC10760Rg.A0Z(str, string));
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C35261ff c35261ff;
        String str;
        int i = this.f144$t;
        C24750yX.A0G(th, 0);
        ServiceException serviceExceptionA00 = ServiceException.A00(th);
        C37061is c37061is = (C37061is) this.A01;
        if (i != 0) {
            c37061is.A02 = null;
            C28M c28m = c37061is.A09;
            c37061is.A09 = null;
            C28M c28m2 = (C28M) this.A00;
            C24750yX.A0F(serviceExceptionA00);
            EnumC37101iw enumC37101iw = c28m2.A04;
            boolean z = c28m2.A06;
            C18P.A1I(serviceExceptionA00, enumC37101iw);
            C29R c29r = new C29R();
            c29r.A00 = serviceExceptionA00;
            c29r.A01 = enumC37101iw;
            c29r.A02 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C37061is.A04(c29r, c28m2, c37061is);
            if (c28m != null) {
                C37061is.A07(c28m, c37061is, "onFetchThreadsError");
            }
            C480729s c480729s = (C480729s) C273418w.A0D(c37061is.A0M);
            Throwable cause = serviceExceptionA00.result.errorThrowable;
            boolean z2 = false;
            if (cause != null) {
                int i2 = 0;
                while (true) {
                    if (!SQLException.class.isInstance(cause)) {
                        cause = cause.getCause();
                        if (cause == null) {
                            break;
                        }
                        int i3 = i2 + 1;
                        if (i2 >= 5) {
                            break;
                        } else {
                            i2 = i3;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                }
            }
            C0M4 c0m4 = c480729s.A00.A00;
            ((C35261ff) c0m4.get()).A01("android_messenger_thread_list_load_threads_failure");
            if (!z2) {
                return;
            }
            c35261ff = (C35261ff) c0m4.get();
            str = "android_messenger_thread_list_load_threads_db_failure";
        } else {
            c37061is.A01 = null;
            C28M c28m3 = (C28M) this.A00;
            C24750yX.A0F(serviceExceptionA00);
            EnumC37101iw enumC37101iw2 = c28m3.A04;
            C24750yX.A0H(serviceExceptionA00, 1, enumC37101iw2);
            C29R c29r2 = new C29R();
            c29r2.A00 = serviceExceptionA00;
            c29r2.A01 = enumC37101iw2;
            c29r2.A02 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C37061is.A04(c29r2, c28m3, c37061is);
            C273418w.A0C(c37061is.A0K).markerEnd(5505136, c37061is.A00, (short) 3);
            C1OI c1oi = (C1OI) C273418w.A0D(c37061is.A0J);
            c1oi.A04.execute(new RunnableC73453Yt(c37061is.A0A, c1oi, (short) 3));
            C480729s c480729s2 = (C480729s) C273418w.A0D(c37061is.A0M);
            Throwable cause2 = serviceExceptionA00.result.errorThrowable;
            boolean z3 = false;
            if (cause2 != null) {
                int i4 = 0;
                while (true) {
                    if (!SQLException.class.isInstance(cause2)) {
                        cause2 = cause2.getCause();
                        if (cause2 == null) {
                            break;
                        }
                        int i5 = i4 + 1;
                        if (i4 >= 5) {
                            break;
                        } else {
                            i4 = i5;
                        }
                    } else {
                        z3 = true;
                        break;
                    }
                }
            }
            C0M4 c0m42 = c480729s2.A00.A00;
            ((C35261ff) c0m42.get()).A01("android_messenger_thread_list_load_more_threads_failure");
            if (!z3) {
                return;
            }
            c35261ff = (C35261ff) c0m42.get();
            str = "android_messenger_thread_list_load_more_threads_db_failure";
        }
        c35261ff.A01(str);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        int i = this.f144$t;
        C24750yX.A0G(cancellationException, 0);
        C37061is c37061is = (C37061is) this.A01;
        if (i != 0) {
            c37061is.A02 = null;
        } else {
            c37061is.A01 = null;
            C1OI c1oi = (C1OI) C273418w.A0D(c37061is.A0J);
            c1oi.A04.execute(new RunnableC73453Yt(c37061is.A0A, c1oi, (short) 4));
        }
        c37061is.A07.Bt1(cancellationException);
    }
}
