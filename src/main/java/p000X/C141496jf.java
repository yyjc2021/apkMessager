package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.6jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141496jf {
    public boolean A00;
    public final long A01;
    public final long A02;
    public final FbUserSession A03;
    public final UserFlowLogger A04;
    public final /* synthetic */ C141486je A05;

    public C141496jf(FbUserSession fbUserSession, C141486je c141486je, UserFlowLogger userFlowLogger, long j) {
        C24750yX.A0G(userFlowLogger, 4);
        this.A05 = c141486je;
        this.A03 = fbUserSession;
        this.A02 = j;
        this.A04 = userFlowLogger;
        this.A01 = userFlowLogger.generateNewFlowId(574169863);
    }

    private final boolean A00() {
        C141486je c141486je = this.A05;
        c141486je.A00.A00.get();
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342158070098961835L)) {
            return false;
        }
        long j = this.A02;
        Map map = c141486je.A02;
        synchronized (map) {
            WeakReference weakReference = (WeakReference) map.get(Long.valueOf(j));
            if (weakReference != null) {
                return C24750yX.areEqual(weakReference.get(), this);
            }
            return false;
        }
    }

    @NeverInline
    public final void A01() {
        if (A00() && this.A00) {
            UserFlowLogger userFlowLogger = this.A04;
            long j = this.A01;
            userFlowLogger.flowMarkPoint(j, "left_thread");
            userFlowLogger.flowEndCancel(j, CancelReason.USER_CANCELLED);
        }
        C141486je.A00(this.A05, this.A02);
    }

    public final void A02(EnumC1721782i enumC1721782i, boolean z) {
        C24750yX.A0G(enumC1721782i, 2);
        if (A00() && this.A00) {
            UserFlowLogger userFlowLogger = this.A04;
            if (z) {
                long j = this.A01;
                userFlowLogger.flowMarkPoint(j, "fetch_finished");
                userFlowLogger.flowAnnotate(j, "banner_type", AbstractC93754aD.A0u(Locale.ROOT, enumC1721782i.name()));
                return;
            }
            long j2 = this.A01;
            userFlowLogger.flowMarkPoint(j2, "fetch_finished_no_banner");
            userFlowLogger.flowEndCancel(j2, CancelReason.LOGIC_CONSTRAINT);
        }
        C141486je.A00(this.A05, this.A02);
    }

    public final void A03(Integer num) {
        C24750yX.A0G(num, 0);
        if (A00()) {
            A04(num);
            A02(EnumC1721782i.A06, false);
        }
    }

    public final void A04(Integer num) {
        C24750yX.A0G(num, 0);
        if (!A00() || this.A00) {
            return;
        }
        UserFlowLogger userFlowLogger = this.A04;
        long j = this.A01;
        Locale locale = Locale.ROOT;
        C24750yX.A0D(locale);
        String lowerCase = "OPEN_THREAD".toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        userFlowLogger.flowStartIfNotOngoing(j, new UserFlowConfig(lowerCase, false));
        userFlowLogger.flowMarkPoint(j, "fetch_started");
        this.A00 = true;
    }

    public final void A05(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        if (A00() && this.A00) {
            UserFlowLogger userFlowLogger = this.A04;
            long j = this.A01;
            userFlowLogger.flowMarkPoint(j, "on_action");
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 0:
                    str = "AFFIRMATIVE";
                    break;
                case 1:
                    str = "NEGATIVE";
                    break;
                default:
                    str = "DISMISS";
                    break;
            }
            userFlowLogger.flowAnnotate(j, "action", AbstractC93754aD.A0u(Locale.ROOT, str));
            if (iIntValue == 1) {
                userFlowLogger.flowEndSuccess(j);
            } else {
                userFlowLogger.flowEndCancel(j, CancelReason.USER_CANCELLED);
            }
            C141486je.A00(this.A05, this.A02);
        }
    }
}
