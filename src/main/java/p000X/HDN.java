package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.realtime.pulsar.Pulsar;
import com.facebook.realtime.pulsar.PulsarAppJob;
import com.facebook.realtime.pulsar.PulsarOptions;
import com.facebook.realtime.requeststream.RequestStreamClientProvider;
import com.facebook.realtime.requeststream.network.NetworkDetailedStateGetter;
import com.facebook.xanalytics.XAnalyticsHolder;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes7.dex */
public final class HDN implements Runnable {
    public static final String __redex_internal_original_name = "PulsarAppJob$createScheduledQEPulsarRunnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ PulsarAppJob A01;

    public HDN(FbUserSession fbUserSession, PulsarAppJob pulsarAppJob) {
        this.A00 = fbUserSession;
        this.A01 = pulsarAppJob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        FbUserSession fbUserSession = this.A00;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        String strBGD = mobileConfigUnsafeContext.BGD(36876082402362067L);
        C24750yX.A0C(strBGD);
        Integer num = C0RG.A01;
        try {
            int length = strBGD.length() - (AbstractC22357AkI.A1Z(num) ? 1 : 0);
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                int i3 = length;
                if (!z) {
                    i3 = i2;
                }
                boolean zA1Z = ECH.A1Z(ECI.A05(strBGD, i3));
                if (z) {
                    if (!zA1Z) {
                        break;
                    } else {
                        length--;
                    }
                } else if (zA1Z) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(length, i2, strBGD);
            if (strA0o.equals(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID)) {
                num = C0RG.A00;
            } else if (!strA0o.equals(AbstractC93724aA.A00(269))) {
                if (!strA0o.equals("CLIENT_SYNC")) {
                    throw AnonymousClass001.A0L(strA0o);
                }
                num = C0RG.A0C;
            }
        } catch (IllegalArgumentException unused) {
        }
        RequestStreamClientProvider requestStreamClientProvider = (RequestStreamClientProvider) AbstractC29061Hl.A06(fbUserSession, 69564);
        PulsarAppJob pulsarAppJob = this.A01;
        XAnalyticsHolder xAnalyticsHolderBP9 = ((InterfaceC873644t) C273418w.A0D(pulsarAppJob.A03)).BP9();
        ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(pulsarAppJob.A01);
        NetworkDetailedStateGetter networkDetailedStateGetter = (NetworkDetailedStateGetter) C273418w.A0D(pulsarAppJob.A02);
        long jA06 = AbstractC22355AkG.A06(fbUserSession);
        switch (num.intValue()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            default:
                i = 2;
                break;
        }
        Pulsar.startPulsarTest(requestStreamClientProvider, xAnalyticsHolderBP9, scheduledExecutorServiceA0z, networkDetailedStateGetter, jA06, i, mobileConfigUnsafeContext.BGD(36876082398560976L), (PulsarOptions) C1C7.A05(fbUserSession, 99094), mobileConfigUnsafeContext.Ac4(2342156631284456944L));
    }
}
