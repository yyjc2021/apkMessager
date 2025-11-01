package com.facebook.distribgw.client.presence;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.presence.binding.DgwPresenceClient;
import com.facebook.distribgw.client.presence.stream.PresenceStreamSendCallback;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C1VO;
import p000X.C1VQ;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C47134Mcu;

/* loaded from: classes9.dex */
public final class DgwPresenceClientImpl {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(DgwPresenceClientImpl.class, "dgwClientProvider", "getDgwClientProvider()Lcom/facebook/distribgw/client/di/DGWClientProvider;"), new C072509z(DgwPresenceClientImpl.class, "dgwExecutorProvider", "getDgwExecutorProvider()Lcom/facebook/distribgw/client/di/DgwExecutorProvider;")};
    public final C273418w dgwClientProvider$delegate = C273518x.A00(65938);
    public final C273418w dgwExecutorProvider$delegate = C273518x.A00(65939);
    public final DgwPresenceClient dgwPresenceClient;

    public DgwPresenceClientImpl() {
        DgwPresenceClient dgwPresenceClient = new DgwPresenceClient();
        this.dgwPresenceClient = dgwPresenceClient;
        DGWClient dGWClientA00 = getDgwClientProvider().A00();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutorA00 = getDgwExecutorProvider().A00();
        C24750yX.A0C(scheduledThreadPoolExecutorA00);
        dgwPresenceClient.setHybridData(dGWClientA00, scheduledThreadPoolExecutorA00);
    }

    private final C1VO getDgwClientProvider() {
        return (C1VO) C273418w.A0D(this.dgwClientProvider$delegate);
    }

    private final C1VQ getDgwExecutorProvider() {
        return (C1VQ) C273418w.A0D(this.dgwExecutorProvider$delegate);
    }

    public final void establishStream(String str, String str2, int i, String str3, String str4, String str5, String str6, PresenceStreamHandler presenceStreamHandler, PresenceStreamSendCallback presenceStreamSendCallback) {
        C24750yX.A0I(str, str2);
        AbstractC22363AkO.A0u(3, str3, str4, str5, str6);
        AbstractC22360AkL.A1Q(presenceStreamHandler, presenceStreamSendCallback);
        DgwPresenceClient dgwPresenceClient = this.dgwPresenceClient;
        C47134Mcu c47134Mcu = DgwPresenceClient.Companion;
        dgwPresenceClient.establishStream(str, str2, i, str3, str4, str5, str6, presenceStreamHandler, presenceStreamSendCallback, DgwPresenceClient.defaultServiceId);
    }
}
