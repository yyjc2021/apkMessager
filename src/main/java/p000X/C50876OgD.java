package p000X;

import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.p135native.NativeLinkMultiplexer;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OgD */
/* loaded from: classes10.dex */
public final class C50876OgD extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f3061$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C50876OgD(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f3061$t = i;
        switch (i) {
            case 0:
            case 1:
                cls = C2BU.class;
                str = "shouldSampleWithSoftError()Z";
                i2 = 0;
                str2 = "shouldSampleWithSoftError";
                break;
            default:
                cls = HeraMessengerPluginImplementation.class;
                str = "getDebugStats()Ljava/lang/String;";
                i2 = 0;
                str2 = "getDebugStats";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String debugStats;
        String debugStats2;
        String strA0j;
        if (2 - this.f3061$t != 0) {
            return C18N.A0g();
        }
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.receiver;
        Transport transport = heraMessengerPluginImplementation.A09;
        if (transport != null) {
            String str = transport.A0J;
            Map map = transport.A07;
            synchronized (map) {
                strA0j = C18O.A0j("\n", map.entrySet(), C43979KoW.A00);
            }
            debugStats = AbstractC10760Rg.A0n("[ACDC] ", str, strA0j, '\n');
            if (debugStats == null) {
                debugStats = "ACDC not available";
            }
        } else {
            AppLinksTransportProvider appLinksTransportProvider = heraMessengerPluginImplementation.A03;
            if (appLinksTransportProvider != null) {
                debugStats = appLinksTransportProvider.getDebugStats();
                if (debugStats == null) {
                    debugStats = "App Links not available";
                }
            } else {
                debugStats = "Link not available";
            }
        }
        NativeLinkMultiplexer nativeLinkMultiplexer = heraMessengerPluginImplementation.A08;
        if (nativeLinkMultiplexer == null) {
            C24750yX.A0O("linkMux");
            throw C0RU.createAndThrow();
        }
        String debugStats3 = nativeLinkMultiplexer.getDebugStats();
        String str2 = "Hera Host not available";
        if (debugStats3 == null) {
            debugStats3 = "Hera Host not available";
        }
        IHeraHost iHeraHost = heraMessengerPluginImplementation.A05;
        if (iHeraHost != null && (debugStats2 = iHeraHost.getDebugStats()) != null) {
            str2 = debugStats2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Links: ");
        sbA0k.append(debugStats);
        sbA0k.append('\n');
        sbA0k.append(debugStats3);
        sbA0k.append('\n');
        return AnonymousClass001.A0e(str2, sbA0k);
    }
}
