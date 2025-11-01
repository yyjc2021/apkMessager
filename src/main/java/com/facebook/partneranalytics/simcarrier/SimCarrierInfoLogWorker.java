package com.facebook.partneranalytics.simcarrier;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p000X.AbstractC08530Ft;
import p000X.AnonymousClass177;
import p000X.C111405Ki;
import p000X.C152937De;
import p000X.C1NF;
import p000X.C1OD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C44L;
import p000X.C56952gp;
import p000X.C62112rg;
import p000X.C79P;
import p000X.C79X;
import p000X.EnumC64292vh;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC90164Io;
import p000X.MWH;

/* loaded from: classes4.dex */
public final class SimCarrierInfoLogWorker extends Worker {
    public static final Object A03 = new Object();
    public final C79P A00;
    public final C273418w A01;
    public final C273418w A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimCarrierInfoLogWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(workerParameters, 2);
        this.A02 = C273518x.A00(131091);
        this.A01 = C273518x.A00(16518);
        C79P c79p = C79P.A03;
        if (c79p == null) {
            synchronized (C79P.A04) {
                c79p = C79P.A03;
                if (c79p == null) {
                    c79p = new C79P(context);
                    C79P.A03 = c79p;
                }
            }
        }
        this.A00 = c79p;
    }

    @Override // androidx.work.Worker
    public MWH doWork() {
        Boolean boolValueOf;
        SubscriptionManager subscriptionManager;
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).Ac4(2342163924138345429L)) {
            C79P c79p = this.A00;
            C56952gp c56952gp = c79p.A02;
            if (c56952gp != null) {
                int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                int defaultVoiceSubscriptionId = SubscriptionManager.getDefaultVoiceSubscriptionId();
                int defaultSmsSubscriptionId = SubscriptionManager.getDefaultSmsSubscriptionId();
                TreeMap treeMap = new TreeMap();
                C79P.A00(EnumC64292vh.A02, treeMap, defaultDataSubscriptionId);
                C79P.A00(EnumC64292vh.A04, treeMap, defaultVoiceSubscriptionId);
                C79P.A00(EnumC64292vh.A03, treeMap, defaultSmsSubscriptionId);
                if (!treeMap.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : treeMap.entrySet()) {
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        List list = (List) entry.getValue();
                        String string = null;
                        TelephonyManager telephonyManagerCreateForSubscriptionId = c56952gp.A00.createForSubscriptionId(iIntValue);
                        SubscriptionInfo activeSubscriptionInfo = (AbstractC08530Ft.A00(c79p.A00, "android.permission.READ_PHONE_STATE") != 0 || (subscriptionManager = c79p.A01) == null) ? null : subscriptionManager.getActiveSubscriptionInfo(iIntValue);
                        String simCountryIso = telephonyManagerCreateForSubscriptionId.getSimCountryIso();
                        String simOperator = telephonyManagerCreateForSubscriptionId.getSimOperator();
                        String simOperatorName = telephonyManagerCreateForSubscriptionId.getSimOperatorName();
                        int simCarrierId = telephonyManagerCreateForSubscriptionId.getSimCarrierId();
                        CharSequence simCarrierIdName = telephonyManagerCreateForSubscriptionId.getSimCarrierIdName();
                        String string2 = simCarrierIdName != null ? simCarrierIdName.toString() : null;
                        String networkCountryIso = telephonyManagerCreateForSubscriptionId.getNetworkCountryIso();
                        String networkOperator = telephonyManagerCreateForSubscriptionId.getNetworkOperator();
                        String networkOperatorName = telephonyManagerCreateForSubscriptionId.getNetworkOperatorName();
                        boolean zIsNetworkRoaming = telephonyManagerCreateForSubscriptionId.isNetworkRoaming();
                        if (activeSubscriptionInfo != null) {
                            boolValueOf = Boolean.valueOf(activeSubscriptionInfo.isEmbedded());
                            CharSequence displayName = activeSubscriptionInfo.getDisplayName();
                            if (displayName != null) {
                                string = displayName.toString();
                            }
                        } else {
                            boolValueOf = null;
                        }
                        arrayList.add(new C79X(boolValueOf, simCountryIso, simOperator, simOperatorName, string2, networkCountryIso, networkOperator, networkOperatorName, string, list, simCarrierId, zIsNetworkRoaming));
                    }
                    if (!arrayList.isEmpty()) {
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A01.A00.get()), C1OD.A02, "sim_carrier_info");
                        if (c62112rgA00.isSampled()) {
                            ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C79X c79x = (C79X) it.next();
                                C152937De c152937De = new C152937De();
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it2 = c79x.A0A.iterator();
                                while (it2.hasNext()) {
                                    arrayList3.add(it2.next().toString());
                                }
                                c152937De.A08("service_types", arrayList3);
                                c152937De.A07("sim_country_iso", c79x.A07);
                                c152937De.A07("sim_operator_mcc_mnc", c79x.A08);
                                c152937De.A07("sim_operator_name", c79x.A09);
                                c152937De.A06("sim_carrier_id", Long.valueOf(c79x.A00));
                                c152937De.A07("sim_carrier_id_name", c79x.A06);
                                c152937De.A07("network_country_iso", c79x.A03);
                                c152937De.A07("network_operator_mcc_mnc", c79x.A04);
                                c152937De.A07("network_operator_name", c79x.A05);
                                c152937De.A03("is_network_roaming", Boolean.valueOf(c79x.A0B));
                                c152937De.A03("is_esim", c79x.A01);
                                c152937De.A07("display_name", c79x.A02);
                                arrayList2.add(c152937De);
                            }
                            c62112rgA00.A7u("carrier_info", arrayList2);
                            c62112rgA00.A7f("device_model", Build.MODEL);
                            c62112rgA00.A7f("os_version", Build.VERSION.RELEASE);
                            c62112rgA00.Beo();
                        }
                    }
                }
            }
        } else {
            synchronized (A03) {
                Context contextA00 = FbInjector.A00();
                C24750yX.A0F(contextA00);
                C44L.A00(contextA00).A05("sim_carrier_info_logging_background_work");
            }
        }
        return new C111405Ki();
    }
}
