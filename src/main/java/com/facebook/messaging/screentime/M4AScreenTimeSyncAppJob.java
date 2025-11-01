package com.facebook.messaging.screentime;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import com.facebook.rsys.call.gen.CallModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AWA;
import p000X.AbstractC119455kA;
import p000X.AbstractC12100Xa;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass177;
import p000X.C06T;
import p000X.C1081055s;
import p000X.C153967Hj;
import p000X.C155777Pj;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C190528y9;
import p000X.C194879Hc;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C58472je;
import p000X.C84803wu;
import p000X.C95314dI;
import p000X.C95444dW;
import p000X.C95454dX;
import p000X.C95464dY;
import p000X.C95594dl;
import p000X.C95624dp;
import p000X.C99824lL;
import p000X.EKX;
import p000X.H8C;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class M4AScreenTimeSyncAppJob {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final AWA A04;
    public final AtomicReference A05;
    public final Runnable A06;
    public final AtomicReference A07;

    public M4AScreenTimeSyncAppJob(int i) {
        this.A07 = new AtomicReference();
        this.A05 = new AtomicReference(C18O.A0Z());
        this.A06 = new Runnable() { // from class: X.4dG
            public static final String __redex_internal_original_name = "ScreenTimeAppJob$runnable$1";

            @Override // java.lang.Runnable
            public void run() {
                C95624dp c95624dpA00;
                boolean z;
                M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob = this.A00;
                C95444dW c95444dWA04 = m4AScreenTimeSyncAppJob.A04();
                if (c95444dWA04 == null || (c95624dpA00 = c95444dWA04.A00()) == null) {
                    return;
                }
                M4AScreenTimeSyncAppJob.A02(c95444dWA04, C18O.A1W(ProcessLifecycleOwner.newInstance.getLifecycle().getCurrentState(), Lifecycle.State.RESUMED), false);
                try {
                    AWA awa = m4AScreenTimeSyncAppJob.A04;
                    C80023nd c80023ndA01 = c95444dWA04.A07.A01();
                    CallModel callModel = c80023ndA01 != null ? (CallModel) c80023ndA01.A00(CallModel.class) : null;
                    z = false;
                    if (callModel != null && callModel.inCallState == 7) {
                        z = true;
                    }
                    ((AtomicBoolean) awa.A00).set(z);
                } catch (Exception e) {
                    C18960nH.A0K("M4AScreenTimeSyncAppJob", "isVoipCallActive: Failed to get call state", e, e);
                    z = ((AtomicBoolean) m4AScreenTimeSyncAppJob.A04.A00).get();
                }
                M4AScreenTimeSyncAppJob.A03(c95444dWA04, z, false);
                long jA07 = AbstractC93734aB.A07(c95444dWA04.A01.A01.now());
                C95594dl c95594dl = c95444dWA04.A08;
                long j = jA07 - c95594dl.A09.get();
                long j2 = jA07 - c95594dl.A08.get();
                Object obj = m4AScreenTimeSyncAppJob.A05.get();
                C24750yX.A0C(obj);
                ((Number) obj).longValue();
                if (j < c95624dpA00.A02 || j2 < c95624dpA00.A03) {
                    return;
                }
                m4AScreenTimeSyncAppJob.A07(c95444dWA04, j2 < j ? AbstractC165597oP.A00(45) : "REGULAR");
            }
        };
    }

    public static C58472je A00(Iterator it) {
        C194879Hc c194879Hc = (C194879Hc) it.next();
        C58472je c58472je = new C58472je(93);
        c58472je.A0A(AbstractC50862Ofx.A00(11), String.valueOf(c194879Hc.A03));
        c58472je.A0A("end_timestamp", String.valueOf(c194879Hc.A01));
        c58472je.A0A("start_mtime", String.valueOf(c194879Hc.A02));
        c58472je.A0A("end_mtime", String.valueOf(c194879Hc.A00));
        return c58472je;
    }

    public static final void A01(EKX ekx, M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob) {
        C95624dp c95624dpA00 = ekx.A00();
        if (c95624dpA00 != null) {
            AtomicReference atomicReference = m4AScreenTimeSyncAppJob.A07;
            C155777Pj c155777Pj = (C155777Pj) atomicReference.get();
            if (c155777Pj == null || c155777Pj.A00 != ekx.hashCode()) {
                synchronized (m4AScreenTimeSyncAppJob) {
                    C155777Pj c155777Pj2 = (C155777Pj) atomicReference.get();
                    if (c155777Pj2 != null) {
                        if (c155777Pj2.A00 != ekx.hashCode()) {
                            ScheduledFuture scheduledFuture = c155777Pj2.A01;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(false);
                            }
                        }
                    }
                    ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = AbstractC93754aD.A0z(m4AScreenTimeSyncAppJob.A00).scheduleAtFixedRate(m4AScreenTimeSyncAppJob.A06, 0L, c95624dpA00.A00, TimeUnit.SECONDS);
                    C24750yX.A0C(scheduledFutureScheduleAtFixedRate);
                    int iHashCode = ekx.hashCode();
                    C155777Pj c155777Pj3 = new C155777Pj();
                    c155777Pj3.A01 = scheduledFutureScheduleAtFixedRate;
                    c155777Pj3.A00 = iHashCode;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    atomicReference.set(c155777Pj3);
                }
            }
        }
    }

    public static final void A02(EKX ekx, boolean z, boolean z2) {
        C95624dp c95624dpA00 = ekx.A00();
        if (c95624dpA00 == null || !c95624dpA00.A06) {
            return;
        }
        try {
            ((C95444dW) ekx).A02.A02(z, z2);
        } catch (Exception e) {
            C18960nH.A0Q("M4AScreenTimeSyncAppJob", e, "notifyForegroundedState: Failed to notify app state");
        }
    }

    public static final void A03(EKX ekx, boolean z, boolean z2) {
        C95624dp c95624dpA00 = ekx.A00();
        if (c95624dpA00 == null || !c95624dpA00.A06) {
            return;
        }
        try {
            ((C95444dW) ekx).A03.A02(z, z2);
        } catch (Exception e) {
            C18960nH.A0Q("M4AScreenTimeSyncAppJob", e, "notifyVoipState: Failed to notify app state");
        }
    }

    public final C95444dW A04() {
        FbUserSession fbUserSessionA02 = ((C19p) this.A01.A00.get()).A02();
        if (!((FbUserSessionImpl) fbUserSessionA02).A04) {
            C95444dW c95444dW = (C95444dW) C1C7.A02(null, fbUserSessionA02, 99944);
            if (c95444dW.A00() != null) {
                return c95444dW;
            }
        }
        return null;
    }

    public final void A05() {
        try {
            if (C95314dI.A01.get()) {
                return;
            }
            C95314dI.A02.set(this);
            ((ExecutorService) C273418w.A0D(this.A02)).execute(new Runnable() { // from class: X.4dK
                public static final String __redex_internal_original_name = "ScreenTimeAppJob$ensureObserverRegistered$1";

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C95314dI c95314dI = C95314dI.A00;
                        AtomicBoolean atomicBoolean = C95314dI.A01;
                        if (atomicBoolean.get()) {
                            return;
                        }
                        synchronized (c95314dI) {
                            if (!atomicBoolean.get()) {
                                ProcessLifecycleOwner.newInstance.getLifecycle().addObserver(c95314dI);
                                atomicBoolean.set(true);
                            }
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("M4AScreenTimeSyncAppJob", "Failed to register observer on UI thread", e);
                    }
                }
            });
        } catch (Exception e) {
            C18960nH.A0H("M4AScreenTimeSyncAppJob", "Failed to register observer", e);
        }
    }

    public /* bridge */ /* synthetic */ void A06(EKX ekx) {
        C95444dW c95444dW = (C95444dW) ekx;
        C24750yX.A0G(c95444dW, 0);
        try {
            AtomicBoolean atomicBoolean = c95444dW.A0A;
            if (atomicBoolean.get()) {
                return;
            }
            synchronized (this) {
                if (!atomicBoolean.get()) {
                    c95444dW.A07.A02(new C190528y9(this, 36), true);
                    atomicBoolean.set(true);
                }
            }
        } catch (Exception e) {
            C18960nH.A0H("M4AScreenTimeSyncAppJob", "Failed to register rtc listener", e);
        }
    }

    public final void A07(EKX ekx, String str) {
        try {
            if (ekx.A00() != null) {
                C95594dl c95594dl = ((C95444dW) ekx).A08;
                try {
                    C95454dX c95454dX = c95594dl.A01;
                    long jNow = c95454dX.A00.now() / 1000;
                    long offset = TimeZone.getDefault().getOffset(1000 * jNow) / 60000;
                    long jNow2 = c95454dX.A01.now() / 1000;
                    C95464dY c95464dY = c95594dl.A02;
                    List listA01 = c95464dY.A01();
                    C95464dY c95464dY2 = c95594dl.A03;
                    List listA012 = c95464dY2.A01();
                    if (listA01.isEmpty() && listA012.isEmpty()) {
                        return;
                    }
                    C58472je c58472je = new C58472je(94);
                    c58472je.A0A("device_id", c95594dl.A04.A03());
                    c58472je.A0A("device_timestamp", String.valueOf(jNow));
                    c58472je.A0A("device_timezone_offset", String.valueOf(offset));
                    c58472je.A0A("device_mtime", String.valueOf(jNow2));
                    c58472je.A0A("session_id", c95594dl.A06);
                    List listA013 = c95464dY.A01();
                    ArrayList arrayListA1S = AnonymousClass177.A1S(listA013);
                    Iterator it = listA013.iterator();
                    while (it.hasNext()) {
                        C58472je c58472jeA00 = A00(it);
                        c58472jeA00.A0A("type", "FOREGROUND");
                        arrayListA1S.add(c58472jeA00);
                    }
                    List listA014 = c95464dY2.A01();
                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA014);
                    Iterator it2 = listA014.iterator();
                    while (it2.hasNext()) {
                        C58472je c58472jeA002 = A00(it2);
                        c58472jeA002.A0A("type", "VOIP");
                        arrayListA1S2.add(c58472jeA002);
                    }
                    c58472je.A0B(AbstractC56223RyW.A00(36), AbstractC12100Xa.A0e(arrayListA1S2, arrayListA1S));
                    c95594dl.A08.set(jNow2);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    C06T c06tA02 = GraphQlCallInput.A02.A02();
                    c06tA02.A0I(c58472je.A03(), "m4a_intervals_payload");
                    C06T.A00(c06tA02, str, "trigger_reason");
                    GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0U, "data");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C153967Hj.class, "M4AScreenTimeSyncMutation", null, "data", "fbandroid", -1240501028, 384, 403219668L, 403219668L, false, true));
                    c99824lLA02.A00 = C1CL.A02(c95594dl.A00);
                    C18960nH.A01(4, "M4AScreenTimeApi", "Executing request");
                    C1E6.A0E(new H8C(c95594dl, jNow2), AbstractC119455kA.A00(c95594dl.A05.A05(c99824lLA02, C1081055s.A01)), c95594dl.A07);
                } catch (Exception e) {
                    C18960nH.A0H("M4AScreenTimeApi", "Error in sync", e);
                }
            }
        } catch (Exception e2) {
            C18960nH.A0Q("M4AScreenTimeSyncAppJob", e2, "syncNow: Failed to sync");
        }
    }

    public M4AScreenTimeSyncAppJob() {
        this(0);
        this.A03 = C273318u.A00(65552);
        this.A00 = C273518x.A00(16431);
        this.A02 = C273518x.A00(16421);
        this.A01 = C273518x.A00(66011);
        this.A04 = new AWA(this);
    }
}
