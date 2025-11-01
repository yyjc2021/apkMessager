package p000X;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.advancedcryptotransport.ACTRegistrationDeviceIdProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.crypto.module.LoggedInUserCrypto;
import com.facebook.crypto.module.SecureMessageDEKConfigureSetter;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.mediamessagingsdk.MediaMessagingSDK;
import com.facebook.messenger.msys.filemanager.implementations.FileEncryptionProviderImpl;
import com.facebook.messenger.platform_logger.ttrclistener.TTRCMsysListeners;
import com.facebook.messenger.tal.applifetime.AppLifetime;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.System;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.DatabaseHealthMonitorFatalErrorCallback;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NotificationCenter;
import com.facebook.ohai.OhaiPlugin;
import com.facebook.orca.OrcaDasmConfigCreator;
import com.facebook.orca.msys.OrcaTableToProcedureNameMapRegisterer;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.BuildConfig;
import com.meta.common.appcontext.AppContext;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Pn */
/* loaded from: classes2.dex */
public final class C30761Pn {
    public C31361Sl A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C30771Po A0F;
    public final C48T A0G;
    public final C0M4 A0H;

    public C30761Pn(FbUserSession fbUserSession) {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A0D = new C271818c(68201);
        this.A0C = C273518x.A00(131090);
        this.A07 = new C271818c(67424);
        this.A0B = new C271818c(67816);
        this.A0A = new C271818c(67814);
        this.A08 = new C271818c(131140);
        this.A0H = new C271818c(65663);
        this.A09 = new C271818c(65728);
        this.A06 = new C271818c(65867);
        this.A0E = new C271918d(67523);
        this.A03 = new C271818c(65933);
        this.A04 = new C271818c(68031);
        this.A0F = (C30771Po) AbstractC272018e.A05(98403);
        this.A02 = fbUserSession;
        Integer num = C1C7.A00;
        this.A05 = new C29931Lm(fbUserSession, 68050);
        this.A0G = new C48T() { // from class: X.1Pq
            public /* synthetic */ C30791Pq() {
            }

            @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
            public final void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
                C30761Pn c30761Pn = this.A00;
                C18960nH.A0F("MessengerMsysMailboxConfig", "Received invalid access token notification. Triggering app logout.");
                C1VM.A00().removeObserver(c30761Pn.A0G, "MCINetworkAccessTokenInvalidNotification", null);
                c30761Pn.A0F.A00();
            }
        };
    }

    public static int A00(String str, float f) {
        String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        int length = strArrSplit.length;
        if (length != 0) {
            Integer num = null;
            int i = 0;
            do {
                Integer numA03 = C1TD.A03(strArrSplit[i]);
                if (numA03 != null && (num == null || Math.abs(f - numA03.intValue()) < Math.abs(f - num.intValue()))) {
                    num = numA03;
                }
                i++;
            } while (i < length);
            if (num != null) {
                return num.intValue();
            }
        }
        return (int) f;
    }

    public static void A01(C30761Pn c30761Pn, Mailbox mailbox) {
        if (((FbSharedPreferences) c30761Pn.A0H.get()).Ac7(AbstractC29191Ia.A0i, true)) {
            OhaiPlugin ohaiPlugin = (OhaiPlugin) C272118f.A01(66108);
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            c30761Pn.A08.get();
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            ohaiPlugin.register(mailbox, "256002347743983", mobileConfigUnsafeContext.AkJ(37166752899138247L), mobileConfigUnsafeContext.AkJ(37166752899203784L), mobileConfigUnsafeContext.Ac4(36322327969155905L), mobileConfigUnsafeContext.AkJ(37166752899334857L), mobileConfigUnsafeContext.Ac4(36322327969286978L), mobileConfigUnsafeContext.BGD(36885277922756179L), mobileConfigUnsafeContext.Ac4(36322327968893759L), mobileConfigUnsafeContext.BGD(36885277922887252L), mobileConfigUnsafeContext.AkJ(37166752899662538L), true, mobileConfigUnsafeContext.Ac4(36324947898947611L));
        }
    }

    public synchronized C31361Sl A02() {
        C31361Sl c31361Sl;
        c31361Sl = this.A00;
        if (c31361Sl == null) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            final int i = 17;
            AbstractC63242ta abstractC63242ta = new AbstractC63242ta(this, i) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30801Pr c30801Pr = new AbstractC63242ta() { // from class: X.1Pr
                public C30801Pr() {
                }

                @Override // p000X.AbstractC63242ta
                public /* bridge */ /* synthetic */ Object A00() {
                    return ((C1D3) C272118f.A01(16469)).A04().toString();
                }
            };
            C30811Ps c30811Ps = new AbstractC63242ta("24768832572773976") { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            FbUserSession fbUserSession = this.A02;
            C1SV c1svA00 = ((C30821Pt) C1C7.A04(fbUserSession, 16600)).A00();
            C30811Ps c30811Ps2 = null;
            C30811Ps c30811Ps3 = null;
            C30811Ps c30811Ps4 = null;
            C30811Ps c30811Ps5 = null;
            C30811Ps c30811Ps6 = null;
            C30811Ps c30811Ps7 = null;
            final int i2 = 0;
            final int i3 = 16;
            AbstractC63242ta abstractC63242ta2 = new AbstractC63242ta(this, i3) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i3;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i4 = 15;
            AbstractC63242ta abstractC63242ta3 = new AbstractC63242ta(this, i4) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i4;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i5 = 1;
            C30811Ps c30811Ps8 = new AbstractC63242ta(true) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            final int i6 = 5;
            C62632sX c62632sX = new C62632sX(interfaceC90164IoA08, this, 5);
            final int i7 = 4;
            C62632sX c62632sX2 = new C62632sX(interfaceC90164IoA08, this, 4);
            final int i8 = 2;
            C62632sX c62632sX3 = new C62632sX(interfaceC90164IoA08, this, 2);
            final int i9 = 14;
            AbstractC63242ta abstractC63242ta4 = new AbstractC63242ta(this, i9) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i9;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30811Ps c30811Ps9 = new AbstractC63242ta(new C31261Sa(this, C1CO.A08())) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps10 = new AbstractC63242ta(new Database.OpenCallback() { // from class: X.1Sb
                public C31271Sb() {
                }

                @Override // com.facebook.msys.mci.Database.OpenCallback
                public void onOpen(boolean z, Throwable th) {
                    if (Execution.getExecutionContext() != 1) {
                        C1RM.A01(false);
                        throw C0RU.createAndThrow();
                    }
                    if (th != null) {
                        throw AnonymousClass001.A0U(th);
                    }
                    if (z) {
                        C30761Pn c30761Pn = this.A00;
                        C31461Sv c31461Sv = (C31461Sv) c30761Pn.A0B.get();
                        FbUserSession fbUserSession2 = c30761Pn.A02;
                        synchronized (c31461Sv) {
                            boolean z2 = c31461Sv.A04;
                            boolean z3 = c31461Sv.A05;
                            if (z2 && z3) {
                                C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_msys_database_created");
                                C31461Sv.A00(c31461Sv).markerAnnotate(729359638, "did_create_database", z);
                            }
                        }
                        ((AbstractC63092tJ) c30761Pn.A0A.get()).A0X("did_create_msys_db", true);
                        if (c30761Pn.A00 != null) {
                            C0M4 c0m4 = c30761Pn.A0E;
                            c0m4.get();
                            if (C30341Nf.A0C(fbUserSession2)) {
                                C1XQ c1xq = (C1XQ) c30761Pn.A05.get();
                                AccountSession accountSession = c30761Pn.A00.A00.A02;
                                c0m4.get();
                                c1xq.A00(accountSession, C30341Nf.A03());
                            }
                        }
                    }
                }
            }) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            final int i10 = 13;
            AbstractC63242ta abstractC63242ta5 = new AbstractC63242ta(this, i10) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i10;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30811Ps c30811Ps11 = new AbstractC63242ta(false) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            final int i11 = 19;
            C30811Ps c30811Ps12 = new AbstractC63242ta(new C62232rt(this, 19)) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            final int i12 = 12;
            AbstractC63242ta abstractC63242ta6 = new AbstractC63242ta(this, i12) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i12;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i13 = 11;
            AbstractC63242ta abstractC63242ta7 = new AbstractC63242ta(this, i13) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i13;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30811Ps c30811Ps13 = new AbstractC63242ta(false) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            final int i14 = 10;
            AbstractC63242ta abstractC63242ta8 = new AbstractC63242ta(this, i14) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i14;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i15 = 9;
            AbstractC63242ta abstractC63242ta9 = new AbstractC63242ta(this, i15) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i15;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i16 = 8;
            AbstractC63242ta abstractC63242ta10 = new AbstractC63242ta(this, i16) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i16;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i17 = 7;
            AbstractC63242ta abstractC63242ta11 = new AbstractC63242ta(this, i17) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i17;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            AbstractC63242ta abstractC63242ta12 = new AbstractC63242ta(this, i6) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i6;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30811Ps c30811Ps14 = new AbstractC63242ta("image/gif") { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            AbstractC63242ta abstractC63242ta13 = new AbstractC63242ta(this, i7) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i7;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i18 = 3;
            AbstractC63242ta abstractC63242ta14 = new AbstractC63242ta(this, i18) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i18;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            AbstractC63242ta abstractC63242ta15 = new AbstractC63242ta(this, i8) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i8;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C62632sX c62632sX4 = new C62632sX(interfaceC90164IoA08, this, 1);
            C30811Ps c30811Ps15 = new AbstractC63242ta(new Runnable() { // from class: X.1Sd
                public static final String __redex_internal_original_name = "MessengerMsysMailboxConfig$14";

                public RunnableC31291Sd() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    C1ZY c1zy = (C1ZY) C272118f.A01(67822);
                    FbUserSession fbUserSession2 = this.A00.A02;
                    AccountSession accountSession = ((C30821Pt) C1C7.A04(fbUserSession2, 16600)).A00().A02;
                    NotificationCenter notificationCenterA00 = C1VM.A00();
                    ArrayList arrayListA00 = AbstractC32721aZ.A00();
                    C24750yX.A0G(fbUserSession2, 0);
                    TTRCMsysListeners tTRCMsysListeners = c1zy.ttrcListener;
                    if (tTRCMsysListeners != null) {
                        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166711573369414L);
                        boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166711573434951L);
                        boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342166711573500488L);
                        tTRCMsysListeners.mNativeHolder = TTRCMsysListeners.initNativeHolder(arrayListA00);
                        TTRCMsysListeners.registerNotificationCenter(notificationCenterA00, accountSession, true, false, false, 0L, zAc4, zAc42, zAc43);
                    }
                }
            }) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps16 = new AbstractC63242ta(new Runnable() { // from class: X.1Se
                public static final String __redex_internal_original_name = "MessengerMsysMailboxConfig$13";

                public RunnableC31301Se() {
                }

                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    int i19;
                    int i20;
                    int i21;
                    SecureMessageDEKConfigureSetter secureMessageDEKConfigureSetter;
                    if (Execution.getExecutionContext() != 1) {
                        C1RM.A01(false);
                        throw C0RU.createAndThrow();
                    }
                    C2KX c2kx = (C2KX) C272118f.A01(68376);
                    C30761Pn c30761Pn = this.A00;
                    FbUserSession fbUserSession2 = c30761Pn.A02;
                    C24750yX.A0G(fbUserSession2, 0);
                    C02M.A05("MessengerMsysBootstrapHelper.preFullBootstrap", -482255180);
                    try {
                        C0M4 c0m4 = c2kx.A04.A00;
                        C30391Nn c30391Nn = (C30391Nn) ((C1Nm) c0m4.get()).A00.A00.get();
                        Integer num = C0RG.A00;
                        if (c30391Nn.A03(num)) {
                            ((FileEncryptionProviderImpl) c2kx.A01.A00.get()).initialize(fbUserSession2);
                        }
                        C02M.A00(-1816207070);
                        C02M.A05("MessengerMsysBootstrapHelper.preFullBootstrapAct", -2130286624);
                        try {
                            C02M.A05("MessengerMsysBootstrapHelper.startTal", -143987616);
                            try {
                                C1LI c1li = (C1LI) AbstractC272018e.A05(16562);
                                String str = Build.MODEL;
                                String str2 = Build.VERSION.RELEASE;
                                System system = System.getInstance();
                                if (str == null) {
                                    str = "Unknown";
                                }
                                if (str2 == null) {
                                    str2 = "Unknown";
                                }
                                c1li.A00.get();
                                String strValueOf = String.valueOf(c1li.A00());
                                String strA01 = c1li.A01();
                                String strValueOf2 = String.valueOf(BuildConstants.A01());
                                if (!AppLifetime.isStarted) {
                                    AppLifetime.isStarted = true;
                                    AppLifetime.appStartNative(system, str, "Android", str2, BuildConfig.VERSION_NAME, strValueOf, strA01, strValueOf2);
                                }
                                C02M.A00(-18888417);
                                C02M.A05("MessengerMsysBootstrapHelper.maybeHandleUserCryptoConfigure", -171646596);
                            } catch (Throwable th) {
                                th = th;
                                i20 = -674468442;
                            }
                            try {
                                if (((C30391Nn) ((C1Nm) c0m4.get()).A00.A00.get()).A03(num)) {
                                    try {
                                        LoggedInUserCrypto loggedInUserCrypto = (LoggedInUserCrypto) c2kx.A02.A00.get();
                                        synchronized (SecureMessageDEKConfigureSetter.class) {
                                            secureMessageDEKConfigureSetter = SecureMessageDEKConfigureSetter.A00;
                                            if (secureMessageDEKConfigureSetter == null) {
                                                secureMessageDEKConfigureSetter = new SecureMessageDEKConfigureSetter();
                                                SecureMessageDEKConfigureSetter.A00 = secureMessageDEKConfigureSetter;
                                            }
                                        }
                                        loggedInUserCrypto.A02(secureMessageDEKConfigureSetter);
                                    } catch (C79153m3 | C79163m4 e) {
                                        C18960nH.A0H("MessengerMsysBootstrapHelper", "Failed to configure DEK.", e);
                                    }
                                    i21 = 636631438;
                                } else {
                                    i21 = -1157601626;
                                }
                                C02M.A00(i21);
                                C50512Kk c50512Kk = (C50512Kk) c2kx.A03.A00.get();
                                if (!((C28601Fl) ((C30841Pv) c50512Kk.A01.A00.get()).A01.A00.get()).A07()) {
                                    c50512Kk.A00.A00(fbUserSession2);
                                }
                                C02M.A00(241340881);
                                C31361Sl c31361Sl2 = c30761Pn.A00;
                                if (c31361Sl2 != null) {
                                    c31361Sl2.A00.A02.getSessionedNotificationCenter().addObserver(new C62412sB(c30761Pn, 6), "MEMContextReadyNotification", 1, null);
                                }
                                if (c30761Pn.A00 != null) {
                                    C0M4 c0m42 = c30761Pn.A0E;
                                    c0m42.get();
                                    if (C30341Nf.A0C(fbUserSession2)) {
                                        C1XQ c1xq = (C1XQ) c30761Pn.A05.get();
                                        AccountSession accountSession = c30761Pn.A00.A00.A02;
                                        c0m42.get();
                                        c1xq.A00(accountSession, C30341Nf.A03());
                                    }
                                }
                                c30761Pn.A0E.get();
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325875611949888L)) {
                                    C1VM.A00().addObserver(c30761Pn.A0G, "MCINetworkAccessTokenInvalidNotification", 1, null);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i20 = -1473502282;
                                C02M.A00(i20);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i19 = -1978190632;
                            C02M.A00(i19);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        i19 = 1990998597;
                    }
                }
            }) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps17 = new AbstractC63242ta(new Runnable() { // from class: X.1Sf
                public static final String __redex_internal_original_name = "MessengerMsysMailboxConfig$12";

                public C1Sf() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (Execution.getExecutionContext() != 1) {
                        C1RM.A01(false);
                        throw C0RU.createAndThrow();
                    }
                    C30761Pn c30761Pn = this.A00;
                    C0M4 c0m4 = c30761Pn.A0E;
                    c0m4.get();
                    if (C30341Nf.A06()) {
                        C1RM.A00(c30761Pn.A00);
                        C55462dr c55462dr = new C55462dr(new C55442dp(c30761Pn.A00.A00.A02));
                        C0M4 c0m42 = c30761Pn.A08;
                        c0m42.get();
                        c30761Pn.A03.get();
                        C32771ae c32771ae = new C32771ae(BuildConfig.VERSION_NAME, C0RG.A00, ((C02S) c0m42.get()).A00.toString());
                        c0m4.get();
                        boolean zA0A = C30341Nf.A0A();
                        if (zA0A) {
                            C1XW.A00(c30761Pn.A02);
                        }
                        FbUserSession fbUserSession2 = c30761Pn.A02;
                        C0M4 c0m43 = c30761Pn.A04;
                        ((C1S1) c0m43.get()).A01();
                        ((C1S1) c0m43.get()).A01();
                        c0m4.get();
                        C24750yX.A0G(fbUserSession2, 0);
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        C1DO c1do = C1DO.A07;
                        ((MobileConfigUnsafeContext) interfaceC90164IoA082).AcD(c1do, 36315022229710170L);
                        c0m4.get();
                        ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36877972183188327L);
                        c0m4.get();
                        boolean zA01 = C30341Nf.A01();
                        c0m4.get();
                        C30341Nf.A03();
                        c0m4.get();
                        C30341Nf.A04();
                        boolean zA0E = ((C30341Nf) c0m4.get()).A0E();
                        c0m4.get();
                        boolean zA0B = C30341Nf.A0B();
                        c0m4.get();
                        ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36313789589495500L);
                        c0m4.get();
                        C30341Nf.A06();
                        ACTRegistrationDeviceIdProvider.initialize(AppContext.A01());
                        List list = c32771ae.A02;
                        String str = c32771ae.A01;
                        String str2 = Build.MANUFACTURER;
                        String str3 = XplatRemoteAsset.UNKNOWN;
                        if (str2 == null) {
                            str2 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str4 = Build.MODEL;
                        if (str4 == null) {
                            str4 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str5 = Build.DISPLAY;
                        if (str5 == null) {
                            str5 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str6 = Build.BOARD;
                        if (str6 == null) {
                            str6 = XplatRemoteAsset.UNKNOWN;
                        }
                        String str7 = Build.VERSION.RELEASE;
                        if (str7 != null) {
                            str3 = str7;
                        }
                        Locale locale = Locale.getDefault();
                        if (locale == null) {
                            locale = AbstractC69243Ex.A00;
                        }
                        String country = locale.getCountry();
                        Locale locale2 = Locale.getDefault();
                        if (locale2 == null) {
                            locale2 = AbstractC69243Ex.A00;
                        }
                        String language = locale2.getLanguage();
                        boolean zA07 = BackgroundStartupDetector.Companion.A07();
                        c0m4.get();
                        boolean zAcD = ((MobileConfigUnsafeContext) C1CO.A08()).AcD(c1do, 36315022229710170L);
                        c0m4.get();
                        String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(c1do, 36877972183188327L);
                        Integer numValueOf = Integer.valueOf(C17890lF.A00().A05() ? 0 : 4);
                        C62232rt c62232rt = new C62232rt(c30761Pn, 20);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c55462dr.mMailboxApiHandleMetaProvider.ARm(2);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        mailboxFutureImpl.D4A(c62232rt);
                        if (!interfaceExecutorC879147rARm.CtE(new C55482dt(c55462dr, mailboxFutureImpl, 9, 0L, numValueOf, 30L, str, str2, str4, str5, str6, str3, country, language, strBGU, list, zA07, zA0E, zA01, zAcD, zA0B, zA0A))) {
                            mailboxFutureImpl.cancel(false);
                        }
                    }
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343089104037387L)) {
                        ((MediaMessagingSDK) C272118f.A01(99155)).selfInjectIntoAccountSession(((C30821Pt) C1C7.A04(c30761Pn.A02, 16600)).A00().A02);
                    }
                }
            }) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps18 = new AbstractC63242ta(Long.valueOf(SystemClock.uptimeMillis() - C19510oB.A00())) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            AbstractC63242ta abstractC63242ta16 = new AbstractC63242ta(this, i5) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i5;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            AbstractC63242ta abstractC63242ta17 = new AbstractC63242ta(this, i2) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i2;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            final int i19 = 20;
            AbstractC63242ta abstractC63242ta18 = new AbstractC63242ta(this, i19) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i19;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            AbstractC63242ta abstractC63242ta19 = new AbstractC63242ta(this, i11) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i11;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C30811Ps c30811Ps19 = new AbstractC63242ta(new C31311Sg(this, interfaceC90164IoA08)) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps20 = new AbstractC63242ta(new C31321Sh(this)) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C30811Ps c30811Ps21 = new AbstractC63242ta(new C31341Sj(this)) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            };
            C62632sX c62632sX5 = new C62632sX(interfaceC90164IoA08, this, 9);
            C62632sX c62632sX6 = new C62632sX(interfaceC90164IoA08, this, 8);
            C62632sX c62632sX7 = new C62632sX(interfaceC90164IoA08, this, 7);
            final int i20 = 6;
            C62632sX c62632sX8 = new C62632sX(interfaceC90164IoA08, this, 6);
            final int i21 = 18;
            AbstractC63242ta abstractC63242ta20 = new AbstractC63242ta(this, i21) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i21;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            C62632sX c62632sX9 = new C62632sX(interfaceC90164IoA08, this, 3);
            AbstractC63242ta abstractC63242ta21 = new AbstractC63242ta(this, i20) { // from class: X.2ry

                /* renamed from: $t */
                public final int f148$t;
                public final Object A00;

                {
                    this.f148$t = i20;
                    this.A00 = this;
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
                @Override // p000X.AbstractC63242ta
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A00() throws JSONException, IOException {
                    boolean z;
                    InterfaceC90164Io interfaceC90164IoA082;
                    long j;
                    JSONObject jSONObjectA15;
                    switch (this.f148$t) {
                        case 0:
                            C30761Pn c30761Pn = (C30761Pn) this.A00;
                            c30761Pn.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738830992136L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                    z = true;
                                }
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            return -10000;
                        case 2:
                            return false;
                        case 3:
                            C272118f.A01(68348);
                            C24750yX.A0G(((C30761Pn) this.A00).A02, 0);
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) || EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
                                return null;
                            }
                            return C272118f.A01(65798);
                        case 4:
                            C30761Pn c30761Pn2 = (C30761Pn) this.A00;
                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326489792207993L)) {
                                try {
                                    try {
                                        InputStream inputStreamOpen = c30761Pn2.A01.getAssets().open(AbstractC10760Rg.A0Z("modularsync-minimal-android", "_client_persist_ids.json"));
                                        byte[] bArr = new byte[inputStreamOpen.available()];
                                        inputStreamOpen.read(bArr);
                                        inputStreamOpen.close();
                                        jSONObjectA15 = C18N.A18(new String(bArr, "UTF-8"));
                                    } catch (IOException e) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e);
                                        jSONObjectA15 = AnonymousClass001.A15();
                                    }
                                    String strA00 = AbstractC44809L6o.A00(105);
                                    try {
                                        JSONObject jSONObject = jSONObjectA15.getJSONObject("MessengerInboxUQPPDeltas");
                                        if (jSONObject != null) {
                                            return jSONObject.getString(strA00);
                                        }
                                    } catch (JSONException e2) {
                                        Log.w("com.facebook.graphql.query.JSONPersistedQueryProvider", e2);
                                        return null;
                                    }
                                } catch (IOException | JSONException e3) {
                                    C18960nH.A0H("MessengerMsysMailboxConfig", "Failed to get MDCore Graphql doc id", e3);
                                    return null;
                                }
                            }
                            return null;
                        case 5:
                            return "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093";
                        case 6:
                            C08600Gd c08600Gd = C08600Gd.A00;
                            return c08600Gd.A0B != null ? c08600Gd.A0B : StrictModeDI.empty;
                        case 7:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A00();
                        case 8:
                            return ((C50332Jo) C1C7.A04(((C30761Pn) this.A00).A02, 68384)).A01();
                        case 9:
                        case 18:
                        default:
                            return true;
                        case 10:
                            return Integer.valueOf(!BackgroundStartupDetector.Companion.A07() ? 1 : 0);
                        case 11:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 100.0f));
                        case 12:
                            return Integer.valueOf(C30761Pn.A00(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36876589203587843L), ((C30761Pn) this.A00).A01.getResources().getDisplayMetrics().density * 60.0f));
                        case 13:
                            return Boolean.valueOf(((C31951Xi) C272118f.A01(83206)).A07());
                        case 14:
                            return Long.valueOf(C18N.A0B(C18N.A0N(((C30761Pn) this.A00).A0C), 18582596913401455L));
                        case 15:
                            return AbstractC272018e.A05(68338);
                        case 16:
                            return new OrcaTableToProcedureNameMapRegisterer();
                        case 17:
                            return OrcaDasmConfigCreator.getInstance();
                        case 19:
                            C30761Pn c30761Pn3 = (C30761Pn) this.A00;
                            c30761Pn3.A07.get();
                            C24750yX.A0G(c30761Pn3.A02, 0);
                            return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325390280644947L));
                        case 20:
                            C30761Pn c30761Pn4 = (C30761Pn) this.A00;
                            c30761Pn4.A07.get();
                            z = false;
                            C24750yX.A0G(c30761Pn4.A02, 0);
                            if (!BackgroundStartupDetector.Companion.A07()) {
                                interfaceC90164IoA082 = C1CO.A08();
                                j = 36320738831057673L;
                                if (((MobileConfigUnsafeContext) interfaceC90164IoA082).Ac4(j)) {
                                }
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
            C30811Ps c30811Ps22 = mobileConfigUnsafeContext.Ac4(36315803914479902L) ? new AbstractC63242ta(new DatabaseHealthMonitorFatalErrorCallback() { // from class: X.34T
                @Override // com.facebook.msys.mci.DatabaseHealthMonitorFatalErrorCallback
                public void onError(Throwable th) {
                    C18960nH.A0P("DatabaseHealthMonitor.FatalErrorCallback", "Sqlite error %s", th.getMessage());
                }
            }) { // from class: X.1Ps
                public final Object A00;

                public C30811Ps(Object obj) {
                    this.A00 = obj;
                }

                @Override // p000X.AbstractC63242ta
                public Object A00() {
                    return this.A00;
                }
            } : null;
            if ((EndToEnd.A05() || EndToEnd.A04()) && mobileConfigUnsafeContext.Ac4(36316985029570494L)) {
                c30811Ps4 = new AbstractC63242ta(true) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
                c30811Ps3 = new AbstractC63242ta(true) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
                c30811Ps6 = new AbstractC63242ta(36598460006404668L) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
                c30811Ps2 = new AbstractC63242ta(true) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
                c30811Ps5 = new AbstractC63242ta(36598460006339131L) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
            }
            if (mobileConfigUnsafeContext.Ac4(36319145398189067L)) {
                ImmutableList.Builder builder = ImmutableList.builder();
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                builder.add((Object) 39);
                builder.add((Object) 5);
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA082;
                if (mobileConfigUnsafeContext2.AcD(C1DO.A0A, 36319145399172110L)) {
                    this.A0D.get();
                    C24750yX.A0G(fbUserSession, 0);
                    builder.add((Object) Integer.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321507630859925L) ? 51 : 34));
                }
                if (mobileConfigUnsafeContext2.Ac4(36325540605155923L)) {
                    C1C4.A03(builder, 55);
                }
                builder.add((Object) 56);
                builder.add((Object) 57);
                c30811Ps7 = new AbstractC63242ta(builder.build()) { // from class: X.1Ps
                    public final Object A00;

                    public C30811Ps(Object obj) {
                        this.A00 = obj;
                    }

                    @Override // p000X.AbstractC63242ta
                    public Object A00() {
                        return this.A00;
                    }
                };
            }
            c31361Sl = new C31361Sl(c1svA00, c62632sX7, abstractC63242ta12, abstractC63242ta16, c30811Ps8, abstractC63242ta, c30811Ps9, abstractC63242ta4, c30811Ps22, c30811Ps10, abstractC63242ta3, abstractC63242ta2, abstractC63242ta17, abstractC63242ta11, abstractC63242ta18, c62632sX3, c62632sX6, abstractC63242ta19, c62632sX8, c30811Ps2, c30811Ps3, c30811Ps4, abstractC63242ta20, c62632sX2, c62632sX9, c62632sX4, c62632sX, abstractC63242ta15, abstractC63242ta5, c30811Ps11, c30811Ps13, c62632sX5, c30811Ps14, c30811Ps5, c30811Ps6, abstractC63242ta8, abstractC63242ta21, abstractC63242ta9, c30801Pr, c30811Ps12, abstractC63242ta13, abstractC63242ta14, c30811Ps17, c30811Ps15, c30811Ps16, abstractC63242ta7, abstractC63242ta6, c30811Ps7, c30811Ps20, c30811Ps19, c30811Ps21, abstractC63242ta10, c30811Ps, c30811Ps18, false, false, false, false);
            this.A00 = c31361Sl;
        }
        return c31361Sl;
    }
}
