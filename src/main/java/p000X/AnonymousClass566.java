package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.566 */
/* loaded from: classes4.dex */
public final class AnonymousClass566 {
    public Set A00;
    public final C273418w A01;
    public final C273418w A02;

    public AnonymousClass566(FbUserSession fbUserSession) {
        HashSet hashSetA0x;
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = C273518x.A00(131091);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65831);
        if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).Ac4(36314008618147853L)) {
            String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02.A00.get())).BGD(36876958571627291L);
            C24750yX.A0C(strBGD);
            String[] strArr = (String[]) new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strBGD, 0).toArray(new String[0]);
            hashSetA0x = new HashSet(AbstractC16250gj.A1H(Arrays.copyOf(strArr, strArr.length)));
        } else {
            hashSetA0x = AnonymousClass001.A0x();
        }
        this.A00 = hashSetA0x;
    }
}
