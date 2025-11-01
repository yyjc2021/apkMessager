package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37061is implements C4EX, CallerContextable {
    public static final String __redex_internal_original_name = "ThreadListLoader";
    public int A00;
    public C475727j A01;
    public C475727j A02;
    public C4G2 A03;
    public EnumC28211Dd A04;
    public EnumC28011By A05;
    public EnumC28201Db A06;
    public C4FM A07;
    public C28M A08;
    public C28M A09;
    public final FbUserSession A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final Map A0P;
    public final Map A0Q;
    public final Context A0R;
    public final C273418w A0S;
    public static final C4FM A0U = new C4FM() { // from class: X.1it
        @Override // p000X.C4FM
        public void Bt1(CancellationException cancellationException) {
        }
    };
    public static final AtomicInteger A0T = new AtomicInteger();

    public C37061is(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A0C = C273518x.A00(131160);
        this.A0E = C273518x.A00(114737);
        this.A0G = C273518x.A00(65727);
        this.A0K = C273518x.A00(16494);
        this.A0M = C273318u.A00(100896);
        this.A0D = C273518x.A00(67028);
        this.A0N = C273518x.A00(16434);
        this.A0L = C273318u.A00(100895);
        this.A0H = C273518x.A00(66918);
        this.A0I = C273518x.A00(66919);
        this.A0J = C273518x.A00(67351);
        this.A0S = C273518x.A00(16753);
        this.A0O = C273518x.A00(65723);
        this.A0F = C273518x.A00(67424);
        this.A06 = EnumC28201Db.A02;
        this.A07 = A0U;
        this.A0Q = new EnumMap(EnumC28201Db.class);
        this.A0P = new C06A(0);
        this.A0R = context;
        this.A0B = C273318u.A00(65947);
        this.A0A = fbUserSession;
    }

    public static final C28N A00(C37061is c37061is) {
        return (C28N) c37061is.A0S.A00.get();
    }

    public static final String A01(C37061is c37061is, String str) {
        StringBuilder sb = new StringBuilder(64);
        if (str != null) {
            sb.append(str);
            sb.append(", ");
        }
        sb.append("mFolder=");
        sb.append(c37061is.A05);
        sb.append(", mCallback=");
        sb.append(c37061is.A03);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(", this=");
        sb2.append(c37061is);
        sb.append(sb2.toString());
        String string = sb.toString();
        C24750yX.A0C(string);
        return string;
    }

    public static final void A02(C1ER c1er, C28M c28m, C37061is c37061is) {
        A00(c37061is).A00(c28m, c1er.A0N);
        C1EZ c1ezA00 = C1ER.A00(c1er, false);
        C24750yX.A0C(c1ezA00);
        C62242ru c62242ru = new C62242ru(c28m, c37061is, 1);
        c37061is.A02 = new C475727j(c62242ru, c1ezA00);
        C4G2 c4g2 = c37061is.A03;
        if (c4g2 != null) {
            c4g2.CD3(c1ezA00, c28m);
        } else {
            C273418w.A06(c37061is.A0G).DBI(__redex_internal_original_name, "callback is null");
        }
        C1E6.A0E(c62242ru, c1ezA00, (Executor) c37061is.A0N.A00.get());
    }

    public static final void A03(EnumC28211Dd enumC28211Dd, final C28M c28m, final C37061is c37061is) {
        if (BackgroundStartupDetector.Companion.A07() && C18N.A1X(C1CO.A08(), 36313819641880432L)) {
            return;
        }
        C28N c28nA00 = A00(c37061is);
        FbUserSession fbUserSession = c37061is.A0A;
        c28nA00.A00(c28m, enumC28211Dd.name());
        if (c37061is.A02 != null) {
            A00(c37061is).A00(c28m, "loadAlreadyInProgress");
            return;
        }
        RequestPriority requestPriority = (c28m.A05 || c28m.A06) ? RequestPriority.INTERACTIVE : RequestPriority.NON_INTERACTIVE;
        CallerContext callerContext = c28m.A02;
        c37061is.A04 = enumC28211Dd;
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L);
        FetchThreadListParams fetchThreadListParams = new FetchThreadListParams(enumC28211Dd, requestPriority, c37061is.A05, c28m.A03, null, null, C0RG.A00, null, c28m.A00, 0);
        C1XE c1xe = (C1XE) c37061is.A0E.A00.get();
        C28R c28r = C28Q.A06;
        StringBuilder sb = new StringBuilder();
        sb.append("ThreadListLoader FETCH_THREAD_LIST (folder=");
        sb.append(c37061is.A05);
        sb.append(')');
        c1xe.A04(c28r, sb.toString());
        C02M.A04("KickOffThreadListLoader", c37061is.A05, "%s.%s", 1526104052);
        Bundle bundle = new Bundle();
        bundle.putParcelable("fetchThreadListParams", fetchThreadListParams);
        final C1ER c1erA01 = C1EO.A01(bundle, fbUserSession, callerContext, (BlueServiceOperationFactory) c37061is.A0B.A00.get(), "fetch_thread_list", 1, -1684367328);
        C24750yX.A0C(c1erA01);
        if (enumC28211Dd != EnumC28211Dd.A05) {
            C1I7 c1i7A0M = C18P.A0M();
            c1i7A0M.A01 = new Runnable() { // from class: X.3ZC
                public static final String __redex_internal_original_name = "ThreadListLoader$loadThreads$fetchThreadRunnable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C37061is.A02(c1erA01, c28m, c37061is);
                }
            };
            c1i7A0M.A03("FetchThreadList");
            c1i7A0M.A00 = new C85283yB();
            C273418w.A0F(c1i7A0M.A01(), c37061is.A0D);
        } else {
            A02(c1erA01, c28m, c37061is);
        }
        c37061is.A08 = c28m;
        C02M.A00(-2085766565);
    }

    public static final void A04(C29R c29r, C28M c28m, C37061is c37061is) {
        if (c37061is.A03 != null) {
            ServiceException serviceException = c29r.A00;
            serviceException.getMessage();
            A00(c37061is).A00(c28m, serviceException);
            C4G2 c4g2 = c37061is.A03;
            C24750yX.A0F(c4g2);
            c4g2.CCM(c28m, c29r);
        } else {
            C273418w.A06(c37061is.A0G).DBI(__redex_internal_original_name, "callback is null");
        }
        ((C3J7) C273418w.A0D(c37061is.A0L)).A00(c28m, __redex_internal_original_name, c29r.A00, AnonymousClass001.A0w());
    }

    public static final void A05(C28M c28m, C37091iv c37091iv, C37061is c37061is) {
        if (c37061is.A03 == null) {
            C273418w.A06(c37061is.A0G).DBI(__redex_internal_original_name, "callback is null");
            return;
        }
        c37091iv.A02.A01.size();
        A00(c37061is).A00(c28m, c37091iv);
        C4G2 c4g2 = c37061is.A03;
        if (c4g2 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        c4g2.CCl(c28m, c37091iv);
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c37061is.A0H.A00.get();
        if (messagingPerformanceLogger.A0b) {
            messagingPerformanceLogger.A0i("ThreadListLoader_loadSucceeded");
        }
    }

    public static final void A06(C28M c28m, C37091iv c37091iv, C37061is c37061is) {
        if (c37061is.A03 == null) {
            C273418w.A06(c37061is.A0G).DBI(__redex_internal_original_name, "callback is null");
            return;
        }
        c37091iv.A02.A01.size();
        A00(c37061is).A00(c28m, c37091iv);
        C4G2 c4g2 = c37061is.A03;
        if (c4g2 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        c4g2.CHR(c28m, c37091iv);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C28M c28m, C37061is c37061is, String str) {
        C37091iv c37091iv;
        EnumC28211Dd enumC28211Dd;
        EnumC37101iw enumC37101iw;
        EnumC28201Db enumC28201Db;
        C28N c28nA00;
        String str2;
        C0M4 c0m4 = c37061is.A0H.A00;
        ((MessagingPerformanceLogger) c0m4.get()).A0h("thread_list_loading");
        C0M4 c0m42 = c37061is.A0I.A00;
        ((C1NX) c0m42.get()).A00("thread_list_loading");
        C28N c28nA002 = A00(c37061is);
        FbUserSession fbUserSession = c37061is.A0A;
        c28nA002.A00(c28m, A01(c37061is, str));
        C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A06(fbUserSession, 16671);
        EnumC28011By enumC28011By = c37061is.A05;
        if (enumC28011By != null) {
            EnumC28201Db enumC28201Db2 = c28m.A03;
            boolean z = false;
            if (enumC28201Db2 != EnumC28201Db.A0P && enumC28201Db2 != EnumC28201Db.A0L && enumC28201Db2 != EnumC28201Db.A06 && enumC28201Db2 != EnumC28201Db.A0B && enumC28201Db2 != EnumC28201Db.A05 && enumC28201Db2 != EnumC28201Db.A03 && enumC28201Db2 != EnumC28201Db.A0C && enumC28201Db2 != EnumC28201Db.A0F && enumC28201Db2 != EnumC28201Db.A0G) {
                Iterator it = C36611i3.A02(fbUserSession, c36611i3, enumC28011By, enumC28201Db2).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    } else if (!((InterfaceC90534Kk) it.next()).Bbs(enumC28011By)) {
                        break;
                    }
                }
            }
            if (z) {
                EnumC28011By enumC28011By2 = c37061is.A05;
                if (enumC28011By2 != null) {
                    ThreadsCollection threadsCollectionA06 = c36611i3.A06(fbUserSession, enumC28011By2, enumC28201Db2);
                    C24750yX.A0C(threadsCollectionA06);
                    threadsCollectionA06.A01.size();
                    EnumC28011By enumC28011By3 = c37061is.A05;
                    if (enumC28011By3 != null) {
                        C0M4 c0m43 = c36611i3.A00;
                        c0m43.get();
                        C0M4 c0m44 = c36611i3.A03;
                        long jBJ0 = ((InterfaceC90534Kk) c0m44.get()).BJ0(enumC28011By3);
                        if (((C30321Nd) c36611i3.A05.get()).A00() && EnumC28011By.A0M.equals(enumC28011By3)) {
                            jBJ0 = Math.min(jBJ0, ((InterfaceC90534Kk) c0m44.get()).BJ0(enumC28011By3));
                        }
                        EnumC28011By enumC28011By4 = c37061is.A05;
                        if (enumC28011By4 != null) {
                            c0m43.get();
                            ((InterfaceC90534Kk) c0m44.get()).ApG(enumC28011By4);
                            C37091iv c37091iv2 = C37091iv.A04;
                            EnumC37101iw enumC37101iw2 = c28m.A04;
                            DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0C;
                            C24750yX.A0D(dataFetchDisposition);
                            C24750yX.A0G(enumC37101iw2, 2);
                            c37091iv = new C37091iv(dataFetchDisposition, threadsCollectionA06, enumC37101iw2, jBJ0);
                            c37061is.A0Q.put(enumC28201Db2, c37091iv);
                            ((MessagingPerformanceLogger) c0m4.get()).A0h("thread_list_loaded_from_cache");
                            ((C1NX) c0m42.get()).A00("thread_list_loaded_from_cache");
                            A06(c28m, c37091iv, c37061is);
                        }
                    }
                }
            } else {
                c37091iv = null;
            }
            C475727j c475727j = c37061is.A01;
            if (c475727j != null) {
                C28M c28m2 = c37061is.A08;
                if (c28m2 != null) {
                    if (c28m2.A06 && !c28m.A06) {
                        c28nA00 = A00(c37061is);
                        str2 = "nonUserActionCannotPrioritizeUserAction";
                        c28nA00.A00(c28m, str2);
                        return;
                    } else {
                        c475727j.A00(false);
                        c37061is.A01 = null;
                        c37061is.A08 = null;
                        ((QuickPerformanceLogger) c37061is.A0K.A00.get()).markerEnd(5505136, c37061is.A00, (short) 4);
                    }
                }
            }
            if (c37061is.A02 != null) {
                C28M c28m3 = c37061is.A08;
                if (c28m3 != null && (enumC37101iw = c28m3.A04) == c28m.A04 && (enumC28201Db = c28m3.A03) == enumC28201Db2) {
                    boolean z2 = c28m3.A07;
                    if (!z2) {
                        boolean z3 = c28m.A07;
                        boolean z4 = c28m3.A06;
                        if (!z4) {
                            boolean z5 = c28m.A06;
                            if (z2 != z3 || z4 != z5) {
                                boolean z6 = c28m3.A05;
                                CallerContext callerContext = c28m.A02;
                                if (callerContext == null) {
                                    callerContext = c28m3.A02;
                                }
                                c28m3 = new C28M(callerContext, enumC28201Db, enumC37101iw, c28m.A00, z3, z5, z6);
                            }
                            c37061is.A08 = c28m3;
                            if (c28m.A05) {
                                c37061is.A09 = c28m;
                            }
                            c28nA00 = A00(c37061is);
                            str2 = "loadAlreadyInProgress";
                        }
                    }
                    c28nA00.A00(c28m, str2);
                    return;
                }
                C35291fi c35291fi = (C35291fi) c37061is.A0O.A00.get();
                if (C66302zK.A00 == null) {
                    synchronized (C66302zK.class) {
                        if (C66302zK.A00 == null) {
                            C66302zK.A00 = new C66302zK(c35291fi);
                        }
                    }
                }
                AbstractC62122ri abstractC62122riA3q = C66302zK.A00.A00.A3q("thread_list_loader_mismatched");
                if (abstractC62122riA3q.A0C()) {
                    C28M c28m4 = c37061is.A08;
                    abstractC62122riA3q.A09("current_params", c28m4 != null ? c28m4.toString() : StrictModeDI.empty);
                    abstractC62122riA3q.A09("new_params", c28m.toString());
                    abstractC62122riA3q.A03();
                }
                C28M c28m5 = c37061is.A08;
                A08(c37061is, c28m5 == null || c28m5.A04 != c28m.A04);
            }
            if (c37091iv != null) {
                C56532fv c56532fv = (C56532fv) AbstractC29061Hl.A06(fbUserSession, 16823);
                c37061is.A0F.A00.get();
                EnumC28011By enumC28011By5 = c37061is.A05;
                if (enumC28011By5 != null) {
                    if (c56532fv.A00(null, enumC28011By5).A00 == null) {
                        c37061is.A08 = c28m;
                        A05(c28m, c37091iv, c37061is);
                        C0M4 c0m45 = c37061is.A0M.A00;
                        ((C35261ff) ((C480729s) c0m45.get()).A00.A00.get()).A01("android_messenger_thread_list_load_threads_success");
                        ((C35261ff) ((C480729s) c0m45.get()).A00.A00.get()).A01(AbstractC10760Rg.A0Z("android_messenger_thread_list_load_threads_from_", "direct_cache"));
                        return;
                    }
                    enumC28211Dd = EnumC28211Dd.A04;
                }
            } else {
                enumC28211Dd = EnumC28211Dd.A05;
            }
            A03(enumC28211Dd, c28m, c37061is);
            return;
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }

    public static final void A08(C37061is c37061is, boolean z) {
        C475727j c475727j = c37061is.A02;
        if (c475727j != null) {
            c475727j.A00(false);
            c37061is.A02 = null;
        }
        C475727j c475727j2 = c37061is.A01;
        if (c475727j2 != null) {
            c475727j2.A00(false);
            c37061is.A01 = null;
            C273418w.A0C(c37061is.A0K).markerEnd(5505136, c37061is.A00, (short) 4);
        }
        c37061is.A08 = null;
        if (z) {
            c37061is.A0Q.clear();
            c37061is.A0P.clear();
        }
    }

    public final void A09(EnumC28011By enumC28011By) {
        if (enumC28011By == null) {
            Preconditions.checkNotNull(enumC28011By);
            throw C0RU.createAndThrow();
        }
        if (enumC28011By != this.A05) {
            this.A05 = enumC28011By;
            A08(this, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0A(C28M c28m) {
        C28N c28nA00;
        String str;
        C24750yX.A0G(c28m, 0);
        EnumC37101iw enumC37101iw = c28m.A04;
        if (enumC37101iw == EnumC37101iw.A03) {
            A07(c28m, this, "startLoad");
            return;
        }
        if (enumC37101iw == EnumC37101iw.A02) {
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A0J.A00.get();
            FbUserSession fbUserSession = this.A0A;
            EnumC28011By enumC28011By = this.A05;
            if (enumC28011By == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            String str2 = enumC28011By.dbName;
            C24750yX.A0B(str2);
            abstractC63092tJ.A0V("folder_name", str2);
            A00(this).A00(c28m, A01(this, "startLoad"));
            if (this.A02 != null) {
                c28nA00 = A00(this);
                str = "stillLoadingInitialThread";
            } else if (this.A01 != null) {
                c28nA00 = A00(this);
                str = "alreadyLoadingMore";
            } else {
                Map map = this.A0Q;
                EnumC28201Db enumC28201Db = c28m.A03;
                C37091iv c37091iv = (C37091iv) map.get(enumC28201Db);
                if (c37091iv != null) {
                    ImmutableList immutableList = c37091iv.A02.A01;
                    if (!immutableList.isEmpty()) {
                        E e = immutableList.get(immutableList.size() - 1);
                        C24750yX.A0C(e);
                        ThreadSummary threadSummary = (ThreadSummary) e;
                        EnumC28211Dd enumC28211Dd = EnumC28211Dd.A02;
                        int i = c28m.A00;
                        Map map2 = this.A0P;
                        C57372hc c57372hc = (C57372hc) map2.get(enumC28201Db);
                        if (c57372hc == null) {
                            c57372hc = new C57372hc();
                            c57372hc.A01 = i;
                            c57372hc.A00 = 0;
                            map2.put(enumC28201Db, c57372hc);
                        }
                        int i2 = c57372hc.A01;
                        FetchMoreThreadsParams fetchMoreThreadsParams = new FetchMoreThreadsParams(enumC28211Dd, this.A05, enumC28201Db, threadSummary.A0i, EnumC57382hd.A0E, immutableList.size() + i2, i2, threadSummary.A0N, Long.MAX_VALUE);
                        this.A00 = A0T.getAndIncrement();
                        ((C1XE) this.A0E.A00.get()).A04(C28Q.A06, "ThreadListLoader FETCH_MORE_THREADS");
                        ((QuickPerformanceLogger) this.A0K.A00.get()).markerStart(5505136, this.A00);
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("fetchMoreThreadsParams", fetchMoreThreadsParams);
                        A00(this).A00(c28m, "fetch_more_threads");
                        C1EZ c1ezA00 = C1ER.A00(C1EO.A01(bundle, fbUserSession, CallerContext.A06(getClass()), (BlueServiceOperationFactory) this.A0B.A00.get(), "fetch_more_threads", 1, 1889583481), true);
                        C24750yX.A0C(c1ezA00);
                        this.A08 = c28m;
                        C62242ru c62242ru = new C62242ru(c28m, this, 0);
                        this.A01 = new C475727j(c62242ru, c1ezA00);
                        C4G2 c4g2 = this.A03;
                        if (c4g2 != null) {
                            c4g2.CD3(c1ezA00, c28m);
                        } else {
                            C273418w.A06(this.A0G).DBI(__redex_internal_original_name, "callback is null");
                        }
                        C1E6.A0E(c62242ru, c1ezA00, (Executor) this.A0N.A00.get());
                        return;
                    }
                }
                c28nA00 = A00(this);
                str = "noThreads";
            }
            c28nA00.A00(c28m, str);
        }
    }

    @Override // p000X.C4EX
    public void AEA() {
        A00(this).A00(null, null);
        A08(this, true);
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A03 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
