package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FRXReportConfirmationPrompt;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.payments.mca.MailboxPaymentsJNI;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class GxV implements MailboxCallback {

    /* renamed from: $t */
    public final int f1984$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public GxV(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        this.f1984$t = i;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A01 = obj;
        this.A05 = str;
        this.A00 = obj3;
        this.A04 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs;
        FeedbackSubmissionResult feedbackSubmissionResult;
        switch (this.f1984$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (ecs = (ECS) mailboxNullable.value) != null) {
                    int integer = ecs.mResultSet.getInteger(0, 0);
                    if (integer == 1) {
                        GQK gqk = (GQK) this.A03;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        GQK.A01(gqk, (FLV) this.A00, this.A05, null);
                        C135286Vy c135286Vy = gqk.A01;
                        ThreadKey threadKey = gqk.A09;
                        FRXParams fRXParams = gqk.A03;
                        EnumC113335Tj enumC113335Tj = fRXParams.A00;
                        C24750yX.A0C(enumC113335Tj);
                        String str = this.A04;
                        EnumC113315Th enumC113315Th = fRXParams.A09;
                        C24750yX.A0C(enumC113315Th);
                        c135286Vy.A0A(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, "Submit Impersonation Report failure", str);
                        break;
                    } else if (integer == 2 && (feedbackSubmissionResult = ((FeedbackReportFragment) this.A02).A0G) != null) {
                        ImmutableList immutableList = feedbackSubmissionResult.A03;
                        FRXEvidencePrompt fRXEvidencePrompt = feedbackSubmissionResult.A00;
                        FRXReportConfirmationPrompt fRXReportConfirmationPrompt = feedbackSubmissionResult.A01;
                        String str2 = feedbackSubmissionResult.A05;
                        ImmutableList immutableList2 = feedbackSubmissionResult.A04;
                        String str3 = feedbackSubmissionResult.A06;
                        String str4 = feedbackSubmissionResult.A07;
                        String str5 = feedbackSubmissionResult.A08;
                        String str6 = feedbackSubmissionResult.A09;
                        String str7 = feedbackSubmissionResult.A0A;
                        GQK gqk2 = (GQK) this.A03;
                        ImmutableList immutableList3 = feedbackSubmissionResult.A02;
                        C24750yX.A0C(immutableList3);
                        ImmutableList immutableListA00 = C34298GHc.A00(immutableList3, (FLF[]) Arrays.copyOf(new FLF[]{FLF.A07}, 1), false);
                        C2N6.A07(immutableListA00, "additionalActions");
                        GQK.A02(gqk2, new FeedbackSubmissionResult(fRXEvidencePrompt, fRXReportConfirmationPrompt, immutableListA00, immutableList, immutableList2, str2, str3, str4, str5, str6, str7));
                        break;
                    }
                }
                break;
            case 1:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C46264LvG.A00, 30);
                NotificationScope notificationScopeA00 = ECO.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 9);
                ECF.A1U(notificationScopeA00, this.A01, strA1G);
                MailboxPaymentsJNI.dispatchVOOOOOOOOO(0, accountSession, this.A02, null, this.A04, this.A03, null, this.A05, null, notificationScopeA00);
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, null, (PrivacyContext) this.A02, "MCAMailboxRanking", "IssueRankingScore", ECV.A02(this, 154));
                break;
        }
    }
}
