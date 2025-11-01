package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.realtime.pulsar.Pulsar;
import com.facebook.realtime.pulsar.PulsarAppJob;
import com.facebook.realtime.requeststream.RequestStreamClientProvider;
import com.facebook.realtime.requeststream.network.NetworkDetailedStateGetter;

/* renamed from: X.HEo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36098HEo implements Runnable {
    public static final String __redex_internal_original_name = "PulsarAppJob$createRegularPulsarRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ PulsarAppJob A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC36098HEo(FbUserSession fbUserSession, PulsarAppJob pulsarAppJob, String str, String str2) {
        this.A00 = fbUserSession;
        this.A01 = pulsarAppJob;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSession = this.A00;
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        RequestStreamClientProvider requestStreamClientProvider = (RequestStreamClientProvider) AbstractC29061Hl.A06(fbUserSession, 69564);
        PulsarAppJob pulsarAppJob = this.A01;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        Pulsar.startRegularPulsarTest(requestStreamClientProvider, ((InterfaceC873644t) C273418w.A0D(pulsarAppJob.A03)).BP9(), AbstractC93754aD.A0z(pulsarAppJob.A01), (NetworkDetailedStateGetter) C273418w.A0D(pulsarAppJob.A02), AbstractC22355AkG.A06(fbUserSession), this.A03, this.A02, mobileConfigUnsafeContext.AxI(36595097047009920L), mobileConfigUnsafeContext.Ac4(2342156631284456944L));
    }
}
