package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;

/* renamed from: X.Gk4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35072Gk4 implements InterfaceC36286HMm {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterfaceC36265HLr A02;
    public final /* synthetic */ InterfaceC36290HMq A03;
    public final /* synthetic */ FRXParams A04;
    public final /* synthetic */ C6W0 A05;
    public final /* synthetic */ User A06;

    public C35072Gk4(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, FRXParams fRXParams, C6W0 c6w0, User user) {
        this.A05 = c6w0;
        this.A01 = fbUserSession;
        this.A04 = fRXParams;
        this.A06 = user;
        this.A00 = c0x0;
        this.A02 = interfaceC36265HLr;
        this.A03 = interfaceC36290HMq;
    }

    @Override // p000X.InterfaceC36286HMm
    public /* bridge */ /* synthetic */ void onResult(Object obj) {
        Long lA12;
        FeedbackReportFragment feedbackReportFragment;
        C6W0 c6w0 = this.A05;
        FRXParams fRXParams = this.A04;
        User user = this.A06;
        C0X0 c0x0 = this.A00;
        InterfaceC36265HLr interfaceC36265HLr = this.A02;
        InterfaceC36290HMq interfaceC36290HMq = this.A03;
        C2N6.A06(fRXParams);
        String str = fRXParams.A0C;
        boolean z = fRXParams.A0F;
        MigColorScheme migColorScheme = fRXParams.A06;
        EnumC113315Th enumC113315Th = fRXParams.A09;
        FRXEvidencePrompt fRXEvidencePrompt = fRXParams.A01;
        Integer num = fRXParams.A0B;
        boolean z2 = fRXParams.A0G;
        EnumC113335Tj enumC113335Tj = fRXParams.A00;
        Message message = fRXParams.A03;
        String str2 = fRXParams.A0D;
        UserKey userKey = fRXParams.A08;
        ProactiveWarningParams proactiveWarningParams = fRXParams.A02;
        boolean z3 = fRXParams.A0H;
        boolean z4 = fRXParams.A0I;
        boolean z5 = fRXParams.A0J;
        ThreadKey threadKey = fRXParams.A04;
        ThreadSummary threadSummary = fRXParams.A05;
        boolean z6 = fRXParams.A0K;
        HashSet hashSetA0y = C18N.A0y(fRXParams.A0E);
        FRXParams fRXParams2 = new FRXParams();
        fRXParams2.A0C = str;
        fRXParams2.A0F = z;
        C2N6.A07(migColorScheme, "colorScheme");
        fRXParams2.A06 = migColorScheme;
        C2N6.A07(enumC113315Th, "fRXEntryPoint");
        fRXParams2.A09 = enumC113315Th;
        fRXParams2.A01 = fRXEvidencePrompt;
        fRXParams2.A0B = num;
        fRXParams2.A0A = (ImmutableList) obj;
        fRXParams2.A0G = z2;
        C2N6.A07(enumC113335Tj, "location");
        fRXParams2.A00 = enumC113335Tj;
        fRXParams2.A03 = message;
        C2N6.A07(str2, "objectId");
        fRXParams2.A0D = str2;
        fRXParams2.A07 = user;
        fRXParams2.A08 = userKey;
        fRXParams2.A02 = proactiveWarningParams;
        fRXParams2.A0H = z3;
        fRXParams2.A0I = z4;
        fRXParams2.A0J = z5;
        fRXParams2.A04 = threadKey;
        fRXParams2.A05 = threadSummary;
        fRXParams2.A0K = z6;
        fRXParams2.A0E = Collections.unmodifiableSet(hashSetA0y);
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("frx_params_key", fRXParams2);
        FeedbackReportFragment feedbackReportFragment2 = new FeedbackReportFragment();
        feedbackReportFragment2.setArguments(bundleA07);
        c6w0.A00 = feedbackReportFragment2;
        String strA00 = C03T.A00(feedbackReportFragment2.getClass());
        C24750yX.A0C(strA00);
        if (interfaceC36290HMq != null && (feedbackReportFragment = c6w0.A00) != null) {
            feedbackReportFragment.A0D = interfaceC36290HMq;
        }
        FeedbackReportFragment feedbackReportFragment3 = c6w0.A00;
        if (interfaceC36265HLr != null) {
            if (feedbackReportFragment3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            feedbackReportFragment3.A01 = interfaceC36265HLr;
            ((MSGBloksActivity) interfaceC36265HLr).A00.DA5(feedbackReportFragment3, strA00);
        } else if (feedbackReportFragment3 != null) {
            feedbackReportFragment3.A0x(c0x0, strA00);
        }
        ThreadKey threadKey2 = fRXParams.A04;
        if (threadKey2 != null && (lA12 = AbstractC165607oQ.A12(threadKey2)) != null) {
            C35162Glc c35162Glc = new C35162Glc(lA12, c6w0, 0);
            FeedbackReportFragment feedbackReportFragment4 = c6w0.A00;
            if (feedbackReportFragment4 != null) {
                feedbackReportFragment4.A0w.add(c35162Glc);
            }
            if (c6w0.A00 == null) {
                C18960nH.A0G("FRXFragmentLauncher", AbstractC93724aA.A00(609));
            }
        }
        c6w0.A01 = false;
    }
}
