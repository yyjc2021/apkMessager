package p000X;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import com.facebook.bugreporter.activity.BugReportActivity;
import com.facebook.bugreporter.core.model.BugReport;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.base.Optional;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49931O4q implements C4LW {

    /* renamed from: $t */
    public final int f2999$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C49931O4q(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2999$t = i;
        this.A04 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
        this.A03 = obj4;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f2999$t != 0) {
            ((C34820Gfu) this.A02).DDQ();
            return;
        }
        C24750yX.A0G(th, 0);
        boolean z = th instanceof CancellationException;
        C52W c52w = (C52W) this.A04;
        if (z) {
            C52W.A01(c52w).A02(this.A00, "generate_report_cancelled");
        } else {
            C52W.A01(c52w).A04(this.A00, "generate_report_failed", th.toString());
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        MediaUploadResult mediaUploadResult;
        String str;
        if (this.f2999$t != 0) {
            C30333EIp c30333EIp = (C30333EIp) obj;
            if (c30333EIp == null || (mediaUploadResult = c30333EIp.A00) == null || (str = mediaUploadResult.A08) == null) {
                ((C34820Gfu) this.A02).DDQ();
            } else {
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A03;
                long j = this.A00;
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(anonymousClass473, 65699);
                long j2 = Long.parseLong(str);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28287DTh(0, j, j2, mailboxFeature, mailboxFutureImplA04), false);
                ((C22724AqU) AbstractC272018e.A05(83048)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), null, null, null, AbstractC22351AkC.A00(775), AbstractC22351AkC.A00(491), AbstractC22351AkC.A00(490), AbstractC22351AkC.A00(139), null, null));
            }
            ((C34820Gfu) this.A02).DDQ();
            return;
        }
        BugReport bugReport = (BugReport) obj;
        C52W c52w = (C52W) this.A04;
        Context context = (Context) this.A02;
        Optional optional = (Optional) this.A03;
        if (bugReport != null) {
            C0M4 c0m4 = c52w.A0C.A00;
            InterfaceC50562OYs interfaceC50562OYs = (InterfaceC50562OYs) c0m4.get();
            InterfaceC50562OYs interfaceC50562OYs2 = interfaceC50562OYs;
            if (optional.isPresent()) {
                InterfaceC50562OYs interfaceC50562OYs3 = (InterfaceC50562OYs) c0m4.get();
                Object obj2 = optional.get();
                C24750yX.A0C(obj2);
                long jA07 = AnonymousClass001.A07(obj2);
                C24750yX.A0G(interfaceC50562OYs3, 1);
                C49154Nhe c49154Nhe = new C49154Nhe();
                c49154Nhe.A01 = interfaceC50562OYs3;
                c49154Nhe.A00 = jA07;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50562OYs2 = c49154Nhe;
            } else if (interfaceC50562OYs == null) {
                throw AnonymousClass001.A0O();
            }
            Intent intentA1A = BugReportActivity.A1A(context, interfaceC50562OYs2, bugReport);
            intentA1A.putExtra(C18M.A00(7), AbstractC47086Mc4.A00(bugReport));
            if (AnonymousClass039.A00(context, Service.class) != null) {
                intentA1A.addFlags(268435456);
            }
            AbstractC10200Or.A09(context, intentA1A);
        }
    }
}
