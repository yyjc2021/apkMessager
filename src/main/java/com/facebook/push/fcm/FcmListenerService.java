package com.facebook.push.fcm;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.proxygen.TraceEventType;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC07770Ce;
import p000X.AbstractC10760Rg;
import p000X.AbstractC110895Ib;
import p000X.AbstractC126745xv;
import p000X.AbstractC155167Mo;
import p000X.AbstractC33001b8;
import p000X.AbstractC58892l4;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass071;
import p000X.C02M;
import p000X.C02P;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C110905Ic;
import p000X.C110935If;
import p000X.C110945Ig;
import p000X.C110955Ih;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1YW;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C207929ts;
import p000X.C208929wO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C32101Ya;
import p000X.C48c;
import p000X.C4G1;
import p000X.C57204Sim;
import p000X.C5JC;
import p000X.C5JD;
import p000X.C5RE;
import p000X.C62112rg;
import p000X.C82863sq;
import p000X.C82873sr;
import p000X.C94424bR;
import p000X.EnumC110885Ia;
import p000X.EnumC32161Yh;
import p000X.InterfaceC058803j;
import p000X.InterfaceC88924Cq;
import p000X.RunnableC21641AUn;

/* loaded from: classes4.dex */
public final class FcmListenerService extends FirebaseMessagingService implements InterfaceC058803j {
    public final AnonymousClass071 A07 = new AnonymousClass071();
    public final C273418w A04 = C273318u.A00(82985);
    public final C273418w A00 = C273318u.A01(this, 163877);
    public final C273418w A02 = C273518x.A00(131154);
    public final C273418w A01 = C273518x.A00(131152);
    public final C273418w A03 = C273518x.A00(131153);
    public final C273418w A05 = C273518x.A00(81927);
    public final C273418w A06 = C273518x.A00(131141);

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void A05() {
        C18P.A0v();
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C94424bR) C273418w.A0D(this.A04)).A00), "messaging_notification_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("notif_type", "notif_fcm_deleted");
            c62112rgA0A.A7f("notif_event", "notif_debug");
            c62112rgA0A.A7f("channel", TraceEventType.Push);
            c62112rgA0A.Beo();
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void A06(RemoteMessage remoteMessage) {
        PushInfraMetaData pushInfraMetaDataA02;
        Integer numValueOf;
        Long l;
        C0NX c0nx;
        if (C1YW.A00 == null && (c0nx = C1YW.A01) != null) {
            c0nx.ACl("PushManager was not initialized before access", 817901599).report();
        }
        C32101Ya c32101Ya = C1YW.A00;
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322130400594517L)) {
            pushInfraMetaDataA02 = PushInfraMetaData.Companion.A02(remoteMessage);
            EnumC110885Ia enumC110885Ia = EnumC110885Ia.A04;
            int iA00 = AbstractC110895Ib.A00(enumC110885Ia, pushInfraMetaDataA02.A02, pushInfraMetaDataA02.A04);
            numValueOf = Integer.valueOf(iA00);
            ((C110905Ic) this.A05.A00.get()).A0A(enumC110885Ia, pushInfraMetaDataA02, iA00);
        } else {
            pushInfraMetaDataA02 = null;
            numValueOf = null;
        }
        if (c32101Ya != null) {
            C272118f.A01(68642);
            C24750yX.A0G(fbUserSessionA02, 0);
            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131091).A00.get())).Ac4(36324965078947874L)) {
                LightweightQuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (qPLInstance == null) {
                    qPLInstance = QuickPerformanceLoggerProvider.A01;
                }
                qPLInstance.markerStart(498075280, 2);
                qPLInstance.markerAnnotate(498075280, 2, Property.SYMBOL_Z_ORDER_SOURCE, "C2DM");
            }
            C110935If c110935If = (C110935If) c32101Ya.A08.getValue();
            pushInfraMetaDataA02 = PushInfraMetaData.Companion.A02(remoteMessage);
            C110935If.A02(c110935If, pushInfraMetaDataA02);
            QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerAnnotate(875309620, "is_background", BackgroundStartupDetector.Companion.A07());
                quickPerformanceLogger.markerStart(875309620, C110935If.A00(pushInfraMetaDataA02));
            }
            MarkerEditor markerEditorA01 = C110935If.A01(c110935If, pushInfraMetaDataA02);
            if (markerEditorA01 != null) {
                markerEditorA01.annotate("push_channel", "FCM");
                markerEditorA01.point("received_start");
            }
            try {
                String str = (String) remoteMessage.A02().get("data");
                if (str == null) {
                    str = (String) remoteMessage.A02().get("notification");
                }
                String str2 = (String) remoteMessage.A02().get("bin");
                C110935If.A04(c110935If, new C110955Ih(c110935If.A00, pushInfraMetaDataA02, str != null ? new C110945Ig(str) : null, str2 != null ? new C110945Ig(str2) : null, Integer.valueOf(remoteMessage.A00() - remoteMessage.A01()), "FCM", null, null, null, remoteMessage.A00(), remoteMessage.A01(), false, false, true));
            } catch (AbstractC155167Mo e) {
                C18960nH.A0K("PushProcessor", "Error processing payload: source=%s", e, "FCM");
                C110935If.A03(c110935If, pushInfraMetaDataA02);
            }
        } else {
            C18960nH.A0E("FcmListenerService", "Did not get a PushManager from PushLite SDK");
        }
        if (pushInfraMetaDataA02 == null || (l = pushInfraMetaDataA02.A03) == null || l.longValue() != 52) {
            C0M4 c0m4 = this.A06.A00;
            if ((c0m4.get() != C02P.A0X || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322074567330354L)) && (c0m4.get() != C02P.A0j || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326635821096120L))) {
                return;
            }
            Bundle bundle = new Bundle();
            Iterator it = remoteMessage.A02().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                bundle.putString(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            PushInfraMetaData pushInfraMetaDataA022 = PushInfraMetaData.Companion.A02(remoteMessage);
            int iA002 = remoteMessage.A00() - remoteMessage.A01();
            remoteMessage.A00.getString("message_type");
            AtomicInteger atomicInteger = AbstractC58892l4.A01;
            C0M4 c0m42 = this.A01.A00;
            EnumC32161Yh enumC32161Yh = ((C5JC) c0m42.get()).A02.A07;
            String strName = enumC32161Yh != null ? enumC32161Yh.name() : null;
            EnumC32161Yh enumC32161Yh2 = ((C5JC) c0m42.get()).A02.A07;
            if (enumC32161Yh2 == null || enumC32161Yh2.name() == null) {
                AbstractC58892l4.A00();
                return;
            }
            C57204Sim c57204Sim = (C57204Sim) C273418w.A0D(this.A00);
            C4G1 c4g1 = (C4G1) C273418w.A0D(this.A02);
            AbstractC93764aE.A0j(0, fbUserSessionA02, pushInfraMetaDataA022, c4g1);
            C02M.A05("C2DMMessageHelper.handleMessage", -567792313);
            try {
                if (C18M.A00(1216).equals(bundle.getString("message_type"))) {
                    String string = bundle.getString("total_deleted");
                    C82873sr c82873sr = c57204Sim.A01;
                    String string2 = EnumC110885Ia.A04.toString();
                    if (AbstractC126745xv.A00.contains(string2)) {
                        String strA0Z = AbstractC10760Rg.A0Z("messaging_push_notif_", string2);
                        c82873sr.A02.get();
                        c82873sr.A08(strA0Z, "gcm_deleted_messages", C82863sq.A00("total_deleted", string));
                    }
                    AbstractC58892l4.A02();
                } else {
                    String string3 = bundle.getString("notification");
                    if (string3 == null || string3.length() == 0) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("net_state", String.valueOf(c57204Sim.A04.A0V));
                        mapA0w.put("app_launch", String.valueOf(c57204Sim.A03.A09()));
                        AbstractC93734aB.A1V("is_update", mapA0w, C1GO.A05());
                        AbstractC93734aB.A1V("is_istl", mapA0w, C1GO.A04());
                        c57204Sim.A02.Cur(new Intent().setAction("com.facebook.rti.mqtt.intent.ACTION_WAKEUP"));
                    } else {
                        C48c c48cA0A = C273418w.A0A(c57204Sim.A07);
                        C28051Cd c28051Cd = c4g1.A06;
                        C24750yX.A0C(c28051Cd);
                        C18P.A13(c57204Sim.A06.A00, c48cA0A, c28051Cd);
                        C82873sr c82873sr2 = c57204Sim.A01;
                        EnumC110885Ia enumC110885Ia2 = EnumC110885Ia.A04;
                        c82873sr2.A04(Integer.valueOf(iA002), enumC110885Ia2.toString(), null, "FCM", strName);
                        C207929ts c207929ts = c57204Sim.A08;
                        ((C5RE) C273418w.A0D(c207929ts.A01)).A01(null, "sendIntent", null);
                        C1ZI c1ziA00 = ((C1ZH) C273418w.A0D(c207929ts.A03)).A00("notification_instance");
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Received push and sending intent from: ");
                        sbA0k.append(enumC110885Ia2);
                        sbA0k.append(", priorityDiff: ");
                        c1ziA00.Bet("notif_processing", AbstractC93734aB.A1A(sbA0k, iA002));
                        C0Js c0Js = (C0Js) C273418w.A0D(c207929ts.A02);
                        Intent intent = new Intent();
                        intent.putExtra("push_content", string3);
                        intent.putExtra("push_source", "C2DM");
                        intent.putExtra("extra_notification_sender", (String) null);
                        intent.putExtra("extra_notification_id", (String) null);
                        intent.putExtra("push_arrived_timestamp", c0Js.now());
                        intent.putExtra("priority_diff", iA002);
                        intent.putExtra("push_infra_meta_data", pushInfraMetaDataA022);
                        intent.putExtra("notif_instance_key", numValueOf);
                        ((C208929wO) C273418w.A0D(c207929ts.A04)).A00(fbUserSessionA02, new RunnableC21641AUn(this, intent, fbUserSessionA02, c207929ts));
                    }
                }
                C02M.A00(-124961870);
            } catch (Throwable th) {
                C02M.A00(777532061);
                throw th;
            }
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void A07(String str) {
        C24750yX.A0G(str, 0);
        AbstractC33001b8.A00(this);
        if (!((C5JC) C273418w.A0D(this.A01)).BbZ()) {
            AbstractC58892l4.A00();
            return;
        }
        ((C5JD) C273418w.A0D(this.A03)).A04(C18P.A0K(), "refresh");
        AbstractC58892l4.A02();
    }

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A07.A00(obj);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A07.A01(obj, obj2);
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 1466331173);
        int iA04 = C0DX.A04(-1288502878);
        super.onCreate();
        AbstractC33001b8.A00(this);
        C0DX.A0A(519230818, iA04);
        AbstractC07770Ce.A02(910138534, iA00);
    }
}
