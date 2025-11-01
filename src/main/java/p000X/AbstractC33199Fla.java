package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;

/* renamed from: X.Fla, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33199Fla {
    public static final void A00(Long l, String str, long j) {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "AdvancedCrypto");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        if (l != null && str == null) {
            C18960nH.A0E("ArmadilloThreadSendAttemptLoggerPluginSpec", "Empty offlineThreadingId for the thread.");
        }
        Long lA0s = ECI.A0s();
        Long lValueOf = Long.valueOf(j);
        Long lA0Z = C18O.A0Z();
        GHB.A00(privacyContextNewPrivacyContextWithTransportKeyNative, null, lA0s, null, l, lValueOf, lA0Z, null, lA0Z, 3L, str, null, null, 1L, 4L, 1L);
    }
}
