package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GQK {
    public Context A00;
    public C135286Vy A01;
    public C33115FkE A02;
    public FRXParams A03;
    public C34298GHc A04;
    public GQ8 A05;
    public GE3 A06;
    public FeedbackReportFragment A07;
    public C32883Fdx A08;
    public ThreadKey A09;
    public UserKey A0A;

    public static final void A00(FbUserSession fbUserSession, GQK gqk, FLV flv, String str) {
        FeedbackReportFragment feedbackReportFragment = gqk.A07;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        String str2 = feedbackReportFragment.A0U;
        UserKey userKey = gqk.A0A;
        if (userKey == null || str2 == null) {
            return;
        }
        gqk.A06.A03("report_started");
        feedbackReportFragment.A1g(true);
        C35157GlX c35157GlX = new C35157GlX(fbUserSession, gqk, flv, str);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0e = AbstractC93764aE.A0e("evidenceType", hashSetA0x, hashSetA0x);
        C2N6.A07(str, "evidencePayload");
        GDX gdx = new GDX(flv, null, null, str, hashSetA0e);
        ThreadKey threadKey = gqk.A09;
        if (threadKey.A15()) {
            FeedbackReportFragment feedbackReportFragment2 = gqk.A07;
            ImmutableList immutableList = feedbackReportFragment2 != null ? feedbackReportFragment2.A0S : null;
            UserKey userKey2 = gqk.A0A;
            if (feedbackReportFragment2 != null && userKey2 != null && immutableList != null) {
                String str3 = userKey2.f3830id;
                GQ8 gq8 = gqk.A05;
                long j = threadKey.A01;
                C24750yX.A0F(str3);
                long j2 = Long.parseLong(str3);
                int i = flv.f1746id;
                C35650Gwz c35650Gwz = new C35650Gwz(gqk, flv, fbUserSession, str, 4);
                C35625Gwa c35625Gwa = new C35625Gwa(fbUserSession, gq8, new GxV(fbUserSession, gqk, flv, feedbackReportFragment2, str, str3, 0), str2, j2);
                gq8.A00 = c35625Gwa;
                ((C23K) C1C7.A02(null, fbUserSession, 66145)).A00(c35625Gwa);
                F7s f7s = (F7s) C1C7.A02(null, fbUserSession, 100148);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7s, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59076Thp(mailboxFutureImplA04, f7s, immutableList, str2, str, i, j, j2), false);
                mailboxFutureImplA04.Cwv(C273418w.A0E(gq8.A01)).D4A(c35650Gwz);
            }
        } else {
            UserKey userKey3 = gqk.A0A;
            if (userKey3 != null) {
                new C34215GCx(gqk.A00, fbUserSession, gqk.A03, userKey3.f3830id).A00(fbUserSession, c35157GlX, gdx, gqk.A09, userKey3.f3830id, str2);
            }
        }
        C135286Vy c135286Vy = gqk.A01;
        String str4 = userKey.f3830id;
        FRXParams fRXParams = gqk.A03;
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        C24750yX.A0C(enumC113335Tj);
        String str5 = userKey.f3830id;
        EnumC113315Th enumC113315Th = fRXParams.A09;
        C24750yX.A0C(enumC113315Th);
        c135286Vy.A0B(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, str4, str5);
    }

    public static final void A01(GQK gqk, FLV flv, String str, Throwable th) {
        gqk.A06.A04("report_failed", th != null ? th.getMessage() : "");
        FeedbackReportFragment feedbackReportFragment = gqk.A07;
        if (feedbackReportFragment != null) {
            feedbackReportFragment.A1g(false);
            C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(feedbackReportFragment, 100133);
            if (feedbackReportFragment.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            C34203GCg.A00(feedbackReportFragment.getContext(), new GTa(feedbackReportFragment, flv, str, 0), null, c34203GCg, 2132026241);
        }
    }

    public static final void A02(GQK gqk, FeedbackSubmissionResult feedbackSubmissionResult) {
        gqk.A06.A03("report_completed");
        FeedbackReportFragment feedbackReportFragment = gqk.A07;
        if (feedbackReportFragment != null) {
            String strA00 = gqk.A08.A00(feedbackReportFragment.A0Q, false);
            feedbackReportFragment.A0G = feedbackSubmissionResult;
            feedbackReportFragment.A0U = feedbackSubmissionResult.A06;
            FRXNavState fRXNavState = feedbackReportFragment.A0H;
            if (fRXNavState != null) {
                fRXNavState.A00.clear();
            }
            feedbackReportFragment.A1a(feedbackSubmissionResult, strA00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[PHI: r1
      0x0032: PHI (r1v2 com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt) = 
      (r1v1 com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt)
      (r1v6 com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt)
     binds: [B:26:0x0062, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(User user, String str) {
        FRXEvidencePrompt fRXEvidencePrompt;
        FeedbackReportFragment feedbackReportFragment = this.A07;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        this.A06.A03("victim_selected");
        InterfaceC36290HMq interfaceC36290HMq = feedbackReportFragment.A0D;
        if (interfaceC36290HMq != null) {
            FeedbackReportFragment.A0F(feedbackReportFragment);
            interfaceC36290HMq.C3l(user);
        } else {
            FeedbackSubmissionResult feedbackSubmissionResult = feedbackReportFragment.A0G;
            if (feedbackSubmissionResult == null) {
                FRXParams fRXParams = feedbackReportFragment.A0F;
                Boolean boolValueOf = null;
                if (fRXParams != null) {
                    boolValueOf = Boolean.valueOf(fRXParams.A0I);
                    fRXEvidencePrompt = fRXParams.A01;
                } else {
                    fRXEvidencePrompt = null;
                }
                if (AbstractC22359AkK.A1Y(boolValueOf) && fRXEvidencePrompt != null) {
                    String str2 = feedbackReportFragment.A0T;
                    if (str2 == null || str2.length() == 0) {
                        FeedbackReportFragment.A09(fRXEvidencePrompt, feedbackReportFragment, user, false);
                    } else {
                        C32927FfI c32927FfI = (C32927FfI) C273418w.A0D(feedbackReportFragment.A0o);
                        FbUserSession fbUserSession = feedbackReportFragment.A00;
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c32927FfI.A00(fbUserSession, new C35167Glh(fRXEvidencePrompt, feedbackReportFragment, user), AbstractC93734aB.A0y(C18N.A0a(feedbackReportFragment.A0T)), 30279694);
                    }
                }
            } else {
                fRXEvidencePrompt = feedbackSubmissionResult.A00;
                if (fRXEvidencePrompt != null) {
                }
            }
        }
        feedbackReportFragment.A0V = str;
    }
}
