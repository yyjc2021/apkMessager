package p000X;

import android.accounts.Account;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NNI {
    public static final String[] A0F = {"android.permission.GET_ACCOUNTS", "android.permission.READ_CONTACTS"};
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public String A0D;
    public ArrayList A0E;

    public static final C41796Jnj A00(NNI nni) {
        return (C41796Jnj) C273418w.A0D(nni.A03);
    }

    public static final QuickPerformanceLogger A01(NNI nni) {
        return C273418w.A0C(nni.A0A);
    }

    public static final ListenableFuture A02(ListenableFuture listenableFuture) {
        return C1E6.A08(listenableFuture, AbstractC44810L6p.A10(16439), TimeUnit.MILLISECONDS, 500L);
    }

    public final void A03(Context context, FbUserSession fbUserSession, String str, Function1 function1) {
        SettableFuture settableFutureA0f;
        SettableFuture settableFutureA0f2;
        C24750yX.A0G(fbUserSession, 0);
        this.A0D = str;
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
        boolean z = true;
        Account[] accountArrA03 = ((LFt) C273418w.A0D(this.A01)).A03(true);
        C24750yX.A0C(accountArrA03);
        C273418w.A0C(this.A0A).markerAnnotate(896612552, "count_of_google_accounts_for_token_fetch", accountArrA03.length);
        if (((C4MQ) C273418w.A0D(this.A0B)).Ac4(18303428333679623L)) {
            C24750yX.A0F(listSynchronizedList);
            function1.invoke(listSynchronizedList);
            return;
        }
        ArrayList arrayList = this.A0E;
        arrayList.add(ECH.A0p(this.A0C).submit(new OHE(3, listSynchronizedList, context, this, fbUserSession)));
        C24750yX.A0F(listSynchronizedList);
        Executor executorA0E = C273418w.A0E(this.A0C);
        C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_active_fb_accounts_start");
        C0CN c0cn = new C0CN();
        EnumC1081956b enumC1081956b = EnumC1081956b.A03;
        Set setA13 = C18N.A13(enumC1081956b);
        EnumC1082056c enumC1082056c = EnumC1082056c.A02;
        Set setA132 = C18N.A13(enumC1082056c);
        String str2 = this.A0D;
        if (str2 == null) {
            str2 = "msgr_android_access_library_caa_aymh_fetch_fb_active_access_token";
        }
        C2AC c2acA00 = AbstractC47460MiU.A00(context, str2, "account_manager", setA13, setA132);
        SettableFuture settableFutureA0f3 = C18N.A0f();
        C22450Alq c22450Alq = new C22450Alq(this, 21);
        C1E6.A0E(new C49937O4w(0, c0cn, settableFutureA0f3, fbUserSession, c22450Alq, listSynchronizedList, this), A02(c2acA00), executorA0E);
        Executor executorA0E2 = C273418w.A0E(this.A0C);
        C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_saved_fb_accounts_start");
        C0CN c0cn2 = new C0CN();
        Set setA133 = C18N.A13(enumC1081956b);
        EnumC1082056c enumC1082056c2 = EnumC1082056c.A05;
        Set setA134 = C18N.A13(enumC1082056c2);
        String str3 = this.A0D;
        if (str3 == null) {
            str3 = "msgr_android_access_library_caa_aymh_fetch_fb_local_auth";
        }
        C2AC c2acA002 = AbstractC47460MiU.A00(context, str3, "account_manager", setA133, setA134);
        C22450Alq c22450Alq2 = new C22450Alq(this, 24);
        SettableFuture settableFutureA0f4 = C18N.A0f();
        C1E6.A0E(new C49937O4w(2, c0cn2, settableFutureA0f4, fbUserSession, c22450Alq2, listSynchronizedList, this), A02(c2acA002), executorA0E2);
        Executor executorA0E3 = C273418w.A0E(this.A0C);
        C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_active_ig_accounts_start");
        EnumC1081956b enumC1081956b2 = EnumC1081956b.A09;
        Set setA135 = C18N.A13(enumC1081956b2);
        Set setA136 = C18N.A13(enumC1082056c);
        String str4 = this.A0D;
        if (str4 == null) {
            str4 = "msgr_android_access_library_caa_aymh_fetch_ig_android_active_access_token";
        }
        C2AC c2acA003 = AbstractC47460MiU.A00(context, str4, "content_provider", setA135, setA136);
        C22450Alq c22450Alq3 = new C22450Alq(this, 23);
        SettableFuture settableFutureA0f5 = C18N.A0f();
        C1E6.A0E(new C49933O4s(1, c22450Alq3, this, listSynchronizedList, fbUserSession, settableFutureA0f5), A02(c2acA003), executorA0E3);
        if (((C44955LEa) C273418w.A0D(this.A07)).A03(MJG.A0Q, true) != 1 && !((C4MQ) C273418w.A0D(this.A0B)).Ac4(18305189270470107L)) {
            z = false;
        }
        C273418w.A0C(this.A0A).markerAnnotate(896612552, "is_in_cloud_nonce_timeout_fix_holdout", z);
        arrayList.add(settableFutureA0f3);
        arrayList.add(settableFutureA0f4);
        arrayList.add(settableFutureA0f5);
        ExecutorService executorServiceA18 = ECH.A18(this.A0C);
        if (z) {
            C0CN c0cn3 = new C0CN();
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_cloud_accounts_start");
            C22I c22iA03 = ((C27851D9w) C273418w.A0D(this.A08)).A03(context);
            settableFutureA0f = C18N.A0f();
            if (c22iA03 == null) {
                settableFutureA0f.setException(ECF.A1I("pre_checks_failed"));
                C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_cloud_accounts_end");
            } else {
                C1E6.A0E(new LGU(7, settableFutureA0f, this, fbUserSession), C1E6.A08(MoreExecutors.listeningDecorator(executorServiceA18).submit(new OHH(4, settableFutureA0f, this, c22iA03, c0cn3, listSynchronizedList, fbUserSession)), AbstractC44810L6p.A10(16439), TimeUnit.MILLISECONDS, 500L), executorServiceA18);
            }
        } else {
            C0CN c0cn4 = new C0CN();
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_cloud_accounts_start");
            C22I c22iA032 = ((C27851D9w) C273418w.A0D(this.A08)).A03(context);
            settableFutureA0f = C18N.A0f();
            if (c22iA032 == null) {
                settableFutureA0f.setException(ECF.A1I("pre_checks_failed"));
                C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_cloud_accounts_end");
            } else {
                ScheduledExecutorService scheduledExecutorServiceA10 = AbstractC44810L6p.A10(16439);
                MoreExecutors.listeningDecorator(executorServiceA18).execute(new RunnableC50174OFi(fbUserSession, c22iA032, this, settableFutureA0f, listSynchronizedList, c0cn4));
                C1E6.A0E(new LGU(8, settableFutureA0f, this, fbUserSession), C1E6.A08(settableFutureA0f, scheduledExecutorServiceA10, TimeUnit.MILLISECONDS, 500L), executorServiceA18);
            }
        }
        arrayList.add(settableFutureA0f);
        if (!((C4MQ) C273418w.A0D(((C37951kU) C273418w.A0D(this.A09)).A02)).Ac4(2324154640934984600L)) {
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_local_accounts_start");
            try {
                C37951kU c37951kU = (C37951kU) C273418w.A0D(this.A09);
                FbSharedPreferences fbSharedPreferencesA00 = C37951kU.A00(c37951kU);
                C28051Cd c28051Cd = AbstractC37961kV.A01;
                Set<C28051Cd> setKeySet = fbSharedPreferencesA00.AmS(c28051Cd).keySet();
                C24750yX.A0C(setKeySet);
                HashMap mapA0w = AnonymousClass001.A0w();
                for (C28051Cd c28051Cd2 : setKeySet) {
                    String strA03 = C24750yX.A03(c28051Cd2);
                    String strA01 = c28051Cd.A01();
                    C24750yX.A0C(strA01);
                    String strA0D = AbstractC18130li.A0D(strA01, strA03);
                    String strA0q = AbstractC93754aD.A0q(C37951kU.A00(c37951kU), c28051Cd2);
                    if (strA0q.length() > 0) {
                        mapA0w.put(strA0D, strA0q);
                    }
                }
                C37951kU c37951kU2 = (C37951kU) C273418w.A0D(this.A09);
                FbSharedPreferences fbSharedPreferencesA002 = C37951kU.A00(c37951kU2);
                C28051Cd c28051Cd3 = AbstractC37961kV.A02;
                Set<C28051Cd> setKeySet2 = fbSharedPreferencesA002.AmS(c28051Cd3).keySet();
                C24750yX.A0C(setKeySet2);
                HashMap mapA0w2 = AnonymousClass001.A0w();
                for (C28051Cd c28051Cd4 : setKeySet2) {
                    String strA032 = C24750yX.A03(c28051Cd4);
                    String strA012 = c28051Cd3.A01();
                    C24750yX.A0C(strA012);
                    String strA0D2 = AbstractC18130li.A0D(strA012, strA032);
                    String strA0q2 = AbstractC93754aD.A0q(C37951kU.A00(c37951kU2), c28051Cd4);
                    if (strA0q2.length() > 0) {
                        mapA0w2.put(strA0D2, strA0q2);
                    }
                }
                Iterator itA0t = C18O.A0t(mapA0w);
                int i = 0;
                while (itA0t.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itA0t);
                    String strA17 = AbstractC93734aB.A17(strA0h, mapA0w);
                    String strA172 = AbstractC93734aB.A17(strA0h, mapA0w2);
                    if (strA17 != null && strA17.length() != 0 && strA172 != null && strA172.length() != 0) {
                        i++;
                        listSynchronizedList.add(C05A.A0D(AbstractC44812L6r.A1a("metadata", C05A.A0D(AbstractC22356AkH.A1b("source_device_id", strA172, C18N.A17("previously_authenticated_nonce", strA17))), C18N.A17("uid", strA0h), C18N.A17("credential_type", "previously_authenticated_nonce"), C18N.A17("token", ""))));
                    }
                }
                if (i == 0) {
                    A00(this).A04("previously_authenticated_nonce");
                } else {
                    A00(this).A05("previously_authenticated_nonce");
                }
            } catch (Exception e) {
                C41796Jnj c41796JnjA00 = A00(this);
                String message = e.getMessage();
                if (message == null) {
                    message = "other_exception";
                }
                c41796JnjA00.A06("previously_authenticated_nonce", message);
            }
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_previously_authenticated_local_accounts_end");
        }
        if (!((C4MQ) C273418w.A0D(this.A0B)).Ac4(18306602314515505L)) {
            Executor executorA0E4 = C273418w.A0E(this.A0C);
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_inactive_ig_accounts_start");
            C22450Alq c22450Alq4 = new C22450Alq(this, 22);
            C0CN c0cn5 = new C0CN();
            Set setA137 = C18N.A13(enumC1081956b2);
            Set setA138 = C18N.A13(EnumC1082056c.A04);
            String str5 = this.A0D;
            if (str5 == null) {
                str5 = "msgr_android_access_library_caa_aymh_fetch_ig_android_active_access_token";
            }
            C2AC c2acA004 = AbstractC47460MiU.A00(context, str5, "content_provider", setA137, setA138);
            SettableFuture settableFutureA0f6 = C18N.A0f();
            C1E6.A0E(new C49937O4w(1, c0cn5, settableFutureA0f6, fbUserSession, c22450Alq4, listSynchronizedList, this), A02(c2acA004), executorA0E4);
            arrayList.add(settableFutureA0f6);
        }
        Executor executorA0E5 = C273418w.A0E(this.A0C);
        C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_saved_ig_accounts_start");
        C0CN c0cn6 = new C0CN();
        Set setA139 = C18N.A13(enumC1081956b2);
        Set setA1310 = C18N.A13(enumC1082056c2);
        String str6 = this.A0D;
        if (str6 == null) {
            str6 = "msgr_android_access_library_caa_aymh_fetch_ig_local_auth";
        }
        C2AC c2acA005 = AbstractC47460MiU.A00(context, str6, "content_provider", setA139, setA1310);
        C22450Alq c22450Alq5 = new C22450Alq(this, 25);
        SettableFuture settableFutureA0f7 = C18N.A0f();
        C1E6.A0E(new C49937O4w(3, c0cn6, settableFutureA0f7, fbUserSession, c22450Alq5, listSynchronizedList, this), A02(c2acA005), executorA0E5);
        arrayList.add(settableFutureA0f7);
        ExecutorService executorServiceA182 = ECH.A18(this.A0C);
        C37971kW c37971kW = (C37971kW) C273418w.A0D(this.A06);
        if (z) {
            C22I c22iA05 = c37971kW.A05(context);
            settableFutureA0f2 = C18N.A0f();
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_block_store_nonce_start");
            if (c22iA05 == null) {
                settableFutureA0f2.setException(ECF.A1I("pre-checks-failed"));
                C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_block_store_nonce_end");
            } else {
                C0CN c0cn7 = new C0CN();
                C1E6.A0E(new LGU(9, settableFutureA0f2, this, fbUserSession), C1E6.A08(MoreExecutors.listeningDecorator(executorServiceA182).submit(new OHH(5, settableFutureA0f2, this, c22iA05, c0cn7, listSynchronizedList, fbUserSession)), AbstractC44810L6p.A10(16439), TimeUnit.MILLISECONDS, 500L), executorServiceA182);
            }
        } else {
            C22I c22iA052 = c37971kW.A05(context);
            settableFutureA0f2 = C18N.A0f();
            C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_block_store_nonce_start");
            if (c22iA052 == null) {
                settableFutureA0f2.setException(ECF.A1I("pre-checks-failed"));
                C273418w.A0C(this.A0A).markerPoint(896612552, "fetch_block_store_nonce_end");
            } else {
                C0CN c0cn8 = new C0CN();
                ScheduledExecutorService scheduledExecutorServiceA102 = AbstractC44810L6p.A10(16439);
                MoreExecutors.listeningDecorator(executorServiceA182).execute(new RunnableC50175OFj(fbUserSession, c22iA052, this, settableFutureA0f2, listSynchronizedList, c0cn8));
                C1E6.A0E(new LGU(10, settableFutureA0f2, this, fbUserSession), C1E6.A08(settableFutureA0f2, scheduledExecutorServiceA102, TimeUnit.MILLISECONDS, 500L), executorServiceA182);
            }
        }
        arrayList.add(settableFutureA0f2);
        C1E6.A04(arrayList).A01(new L7R(function1, listSynchronizedList, 17), C273418w.A0E(this.A0C));
    }
}
