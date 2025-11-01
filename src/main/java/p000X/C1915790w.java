package p000X;

import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.rsys.callintent.gen.CallIntent;
import com.facebook.rsys.callintent.gen.IncomingCallInfo;

/* renamed from: X.90w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1915790w {
    public final /* synthetic */ OrcaRsysSdk A00;

    public C1915790w(OrcaRsysSdk orcaRsysSdk) {
        this.A00 = orcaRsysSdk;
    }

    public void A00(CallIntent callIntent) {
        String str;
        IncomingCallInfo incomingCallInfo = callIntent.incomingCallInfo;
        if (incomingCallInfo != null && (str = incomingCallInfo.sharedCallIdentifier) != null) {
            OrcaRsysSdk orcaRsysSdk = this.A00;
            ((C191158zE) C273418w.A0D(orcaRsysSdk.A05)).A07(str, AbstractC76793hO.A00(171), 4, true);
            ((C191158zE) C273418w.A0D(orcaRsysSdk.A05)).A06(str, 16, false);
        }
        OrcaRsysSdk.A01(this.A00, callIntent, null, true);
    }
}
