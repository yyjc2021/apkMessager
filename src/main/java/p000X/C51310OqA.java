package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi;
import com.facebook.rsys.datachannel.gen.DataApi;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.intf.CallStartInfo;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeDataChannelHost;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OqA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51310OqA implements IHeraCallEngineStateListener.ICallStateListener {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;

    public C51310OqA(HeraMessengerPluginImplementation heraMessengerPluginImplementation) {
        this.A00 = heraMessengerPluginImplementation;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICallStateListener
    public Object onCallEnd(String str, InterfaceC09350Kg interfaceC09350Kg) {
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        heraMessengerPluginImplementation.A0Q.AO7(str);
        InterfaceC880948m interfaceC880948m = heraMessengerPluginImplementation.A0D;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        heraMessengerPluginImplementation.A0D = null;
        heraMessengerPluginImplementation.A0B = null;
        NativeDataChannelHost nativeDataChannelHost = heraMessengerPluginImplementation.A07;
        if (nativeDataChannelHost != null) {
            nativeDataChannelHost.onProviderUnavailable(str);
        }
        AbstractC20710qO abstractC20710qO = C20800qY.A00;
        ReportFieldString reportFieldString = AbstractC19630oQ.AAg;
        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
        abstractC20710qO.A01(reportFieldString, enumC20320pd);
        C20800qY.A00.A01(AbstractC19630oQ.AAh, enumC20320pd);
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICallStateListener
    public Object onCallStart(String str, CallStartInfo callStartInfo, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC186928qq interfaceC186928qq;
        InterfaceC186928qq interfaceC186928qq2;
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        heraMessengerPluginImplementation.A0Q.AAa(str);
        heraMessengerPluginImplementation.A0B = str;
        Object objAZE = null;
        heraMessengerPluginImplementation.A0D = AbstractC42681u7.A02(null, null, new C22411AlB(heraMessengerPluginImplementation, null, 49), heraMessengerPluginImplementation.A0c, 3);
        if (callStartInfo.startWithVideo) {
            AppLinksTransportProvider appLinksTransportProvider = heraMessengerPluginImplementation.A03;
            if (appLinksTransportProvider != null) {
                appLinksTransportProvider.maybeRequestLinkSwitchToWifiDirectForPeerVideo();
            }
            Transport transport = heraMessengerPluginImplementation.A09;
            if (transport != null) {
                transport.A09();
            }
        }
        if (C18N.A1X(C4e7.A00(), 36320949288518655L) && heraMessengerPluginImplementation.A00 != null) {
            C24750yX.A0G(str, 0);
            Function1 function1 = C8S7.A01;
            Function1 function12 = C8S7.A00;
            if ((!C24750yX.areEqual(function1, function12)) && (interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str)) != null) {
                InterfaceC881448s interfaceC881448s = DataApi.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                Object objAZE2 = interfaceC186928qq.AZE(interfaceC881448s);
                if (objAZE2 != null) {
                    C51311OqC c51311OqC = new C51311OqC(heraMessengerPluginImplementation);
                    NativeDataChannelHost nativeDataChannelHost = heraMessengerPluginImplementation.A07;
                    if (nativeDataChannelHost == null) {
                        nativeDataChannelHost = new NativeDataChannelHost(c51311OqC);
                        heraMessengerPluginImplementation.A07 = nativeDataChannelHost;
                    }
                    if (heraMessengerPluginImplementation.A00 != null && (!C24750yX.areEqual(C8S7.A01, function12)) && (interfaceC186928qq2 = (InterfaceC186928qq) C8S7.A01.invoke(str)) != null) {
                        InterfaceC881448s interfaceC881448s2 = CodecavatarstatesyncApi.CONVERTER;
                        C24750yX.A0D(interfaceC881448s2);
                        objAZE = interfaceC186928qq2.AZE(interfaceC881448s2);
                    }
                    nativeDataChannelHost.onProviderAvailable(str, objAZE2, objAZE);
                }
            }
        }
        C51240OoF c51240OoF = (C51240OoF) heraMessengerPluginImplementation.A0a.getValue();
        if (c51240OoF != null) {
            c51240OoF.A01 = null;
        }
        C24750yX.A0G(str, 0);
        C20800qY.A00.A02(AbstractC19630oQ.AAg, EnumC20320pd.CRITICAL_REPORT, str);
        return C0Es.A00;
    }
}
