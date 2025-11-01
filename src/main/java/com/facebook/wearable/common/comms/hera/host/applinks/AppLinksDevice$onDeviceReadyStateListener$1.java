package com.facebook.wearable.common.comms.hera.host.applinks;

import java.util.UUID;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0Es;
import p000X.C0RQ;
import p000X.C24750yX;
import p000X.C39706Itb;
import p000X.C53914QiW;
import p000X.EnumC39776Iuj;
import p000X.EnumC39789Iuw;
import p000X.J1K;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AppLinksDevice$onDeviceReadyStateListener$1 extends C0RQ implements Function2 {
    public final /* synthetic */ AppLinksDeviceConfig $config;
    public final /* synthetic */ AppLinksDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppLinksDevice$onDeviceReadyStateListener$1(AppLinksDeviceConfig appLinksDeviceConfig, AppLinksDevice appLinksDevice) {
        super(2);
        this.$config = appLinksDeviceConfig;
        this.this$0 = appLinksDevice;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void invoke(C53914QiW c53914QiW, boolean z) {
        boolean z2;
        boolean z3;
        C39706Itb c39706Itb;
        C24750yX.A0G(c53914QiW, 0);
        UUID uuid = c53914QiW.A0B;
        if (!C24750yX.areEqual(uuid, this.$config.serviceUUID)) {
            AppLinksDevice appLinksDevice = this.this$0;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Ignoring device: ");
            sbA0k.append(uuid);
            sbA0k.append(", expected: ");
            appLinksDevice.logTracing(AnonymousClass001.A0b(this.$config.serviceUUID, sbA0k));
            return;
        }
        EnumC39776Iuj enumC39776IujA02 = c53914QiW.A02();
        AppLinksDevice appLinksDevice2 = this.this$0;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("Got device: ");
        sbA0k2.append(uuid);
        sbA0k2.append(" with transportType: ");
        sbA0k2.append(enumC39776IujA02);
        sbA0k2.append(", isReady: ");
        sbA0k2.append(z);
        appLinksDevice2.logTracing(sbA0k2.toString());
        this.this$0.linkSwitchSemaphore.release();
        if (enumC39776IujA02 != null && enumC39776IujA02 == EnumC39776Iuj.A04) {
            z2 = true;
            J1K j1k = this.this$0.state;
            EnumC39789Iuw enumC39789Iuw = null;
            if ((j1k instanceof C39706Itb) && (c39706Itb = (C39706Itb) j1k) != null) {
                enumC39789Iuw = c39706Itb.A00;
            }
            z3 = true;
            if (enumC39789Iuw != EnumC39789Iuw.A02) {
            }
            if (z) {
                if (!z3) {
                    String strA0Z = AnonymousClass001.A0Z(enumC39776IujA02, "Device became unready, transportType: ", AnonymousClass001.A0k());
                    this.this$0.logErrorAndRetry(strA0Z, strA0Z, null, false);
                    return;
                } else {
                    this.this$0.logTracing("Wi-Fi Direct link switch failed. Remaining on BTC.");
                    AppLinksDevice appLinksDevice3 = this.this$0;
                    appLinksDevice3.onDebugStats.invoke("Wi-Fi Direct link switch failed. Remaining on BTC.", appLinksDevice3);
                    return;
                }
            }
            AppLinksDevice appLinksDevice4 = this.this$0;
            appLinksDevice4.device = c53914QiW;
            boolean z4 = appLinksDevice4.isAppLinksConnected;
            appLinksDevice4.isAppLinksConnected = true;
            if (z2) {
                appLinksDevice4.pendingWifiLinkSwitch.set(false);
                this.this$0.logTracing("Wifi Direct link switch successful!");
                AppLinksDevice appLinksDevice5 = this.this$0;
                appLinksDevice5.onDebugStats.invoke("Wi-Fi Direct Link Ready", appLinksDevice5);
                AppLinksDevice appLinksDevice6 = this.this$0;
                Integer num = appLinksDevice6.remoteNodeId;
                if (num != null) {
                    int iIntValue = num.intValue();
                    EnumC39789Iuw enumC39789Iuw2 = EnumC39789Iuw.A04;
                    C39706Itb c39706Itb2 = new C39706Itb();
                    c39706Itb2.A00 = enumC39789Iuw2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    appLinksDevice6.setState(c39706Itb2);
                    appLinksDevice6.onRemoteAvailability.invoke(Integer.valueOf(iIntValue), true, appLinksDevice6, enumC39789Iuw2);
                }
            } else if (appLinksDevice4.remoteNodeId != null) {
                EnumC39789Iuw enumC39789Iuw3 = EnumC39789Iuw.A02;
                C39706Itb c39706Itb3 = new C39706Itb();
                c39706Itb3.A00 = enumC39789Iuw3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                appLinksDevice4.setState(c39706Itb3);
            }
            if (z4) {
                return;
            }
            AppLinksDevice appLinksDevice7 = this.this$0;
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            sbA0k3.append("Link type: ");
            sbA0k3.append(enumC39776IujA02);
            sbA0k3.append(" connection is ready, deviceType: ");
            appLinksDevice7.logAppLinksConnectedEvent(true, AnonymousClass001.A0b(this.$config.deviceType, sbA0k3));
            this.this$0.handleLinkedDeviceReady();
            return;
        }
        z2 = false;
        z3 = false;
        if (z) {
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C53914QiW) obj, AnonymousClass001.A1U(obj2));
        return C0Es.A00;
    }
}
