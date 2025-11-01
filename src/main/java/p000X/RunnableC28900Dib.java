package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Dib, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28900Dib implements Runnable {
    public static final String __redex_internal_original_name = "ProactiveWarningBannerCtaHandler$triggerFollowUpActionsScreen$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ EnumC113335Tj A02;
    public final /* synthetic */ CZC A03;
    public final /* synthetic */ ProactiveWarningInfo A04;
    public final /* synthetic */ ThreadSummary A05;

    public RunnableC28900Dib(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, CZC czc, ProactiveWarningInfo proactiveWarningInfo, ThreadSummary threadSummary) {
        this.A03 = czc;
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A05 = threadSummary;
        this.A04 = proactiveWarningInfo;
        this.A02 = enumC113335Tj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HRJ hrj = (HRJ) C273418w.A0D(this.A03.A01);
        FbUserSession fbUserSession = this.A01;
        C0X0 c0x0 = this.A00;
        ThreadSummary threadSummary = this.A05;
        ProactiveWarningInfo proactiveWarningInfo = this.A04;
        String str = proactiveWarningInfo.A02;
        C24750yX.A0C(str);
        String str2 = proactiveWarningInfo.A05;
        C24750yX.A0C(str2);
        hrj.D9m(c0x0, fbUserSession, this.A02, threadSummary, EnumC113315Th.A0H, str, str2, proactiveWarningInfo.A03);
    }
}
