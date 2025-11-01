package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.base.Function;

/* renamed from: X.2PF */
/* loaded from: classes2.dex */
public final class C2PF {
    public final C273418w A00 = C273518x.A00(131160);
    public static final Function A02 = C2PG.A00;
    public static final Function A01 = C2PH.A00;

    public static final boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey == null || !threadKey.A1C()) {
            return false;
        }
        return C5T5.A04(threadSummary, ((FbUserSessionImpl) fbUserSession).A00);
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKey;
        ThreadRtcCallInfoData threadRtcCallInfoDataBJ5;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null && (threadRtcCallInfoDataBJ5 = threadSummary.BJ5()) != null && (((str = threadRtcCallInfoDataBJ5.A01) == "AUDIO_GROUP_CALL" || str == "VIDEO_GROUP_CALL" || str == "VIDEO_1_TO_1_CALL" || str == "AUDIO_1_TO_1_CALL") && (threadKey.A1L() || threadKey.A11() || ThreadKey.A0q(threadKey) || threadKey.A12()))) {
            boolean zA1C = threadKey.A1C();
            long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(zA1C ? 72623606303098291L : 72623606303032754L) * 1000;
            Long l = threadRtcCallInfoDataBJ5.A00;
            if (AbstractC79973nY.A00() != null || l == null) {
                return true;
            }
            long jLongValue = l.longValue();
            if (jLongValue <= 0 || jAxI <= 0 || jLongValue + jAxI >= C273418w.A00(this.A00) || !C18N.A1X(C1CO.A03(), 72342131326525724L)) {
                return true;
            }
        }
        return false;
    }
}
