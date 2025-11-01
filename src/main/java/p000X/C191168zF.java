package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy;
import com.facebook.rtc.logging.connectfunnel.structuredlogger.StructuredAnalyticsLoggerConverter;
import com.facebook.xanalytics.XAnalyticsHolder;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.8zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191168zF extends ConnectFunnelProxy {
    public final InterfaceC873644t A00;
    public final String A01;

    @NeverInline
    public C191168zF(InterfaceC873644t interfaceC873644t, String str) {
        this.A00 = interfaceC873644t;
        this.A01 = str;
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public McfReference createStructuredLoggerPointer() {
        InterfaceC873644t interfaceC873644t = this.A00;
        if (interfaceC873644t == null) {
            return null;
        }
        C101704ot c101704ot = StructuredAnalyticsLoggerConverter.Companion;
        XAnalyticsHolder xAnalyticsHolderBP9 = interfaceC873644t.BP9();
        C24750yX.A0C(xAnalyticsHolderBP9);
        return new StructuredAnalyticsLoggerConverter(xAnalyticsHolderBP9).convertToMcfReference();
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public ArrayList createSubscribedEvents() {
        return null;
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public String diskCachingCreateDirectory() {
        return this.A01;
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public boolean diskCachingIsEnabled() {
        return this.A01 != null;
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public McfReference getPrivacyContext() {
        return null;
    }

    @Override // com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnelProxy
    public void handleFunnelEvent(int i, Map map, Map map2) {
    }
}
