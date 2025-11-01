package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.util.Collections;

/* renamed from: X.7Zj */
/* loaded from: classes4.dex */
public final class C157287Zj {
    public static final void A00(ThreadKey threadKey, Long l, String str, String str2, boolean z) {
        if (ThreadKey.A0r(threadKey)) {
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36316710151662963L)) {
                PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
                C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
                C08060Dl c08060Dl = new C08060Dl(1);
                Collections.addAll(c08060Dl, "");
                GHB.A00(privacyContextNewPrivacyContextWithTransportKeyNative, false, 1L, 0L, 1233456L, 1L, 0L, 0L, 0L, 3L, str2, str, c08060Dl, 0L, z ? 0L : 1L, l != null ? l.longValue() : 1L);
            }
        }
    }
}
