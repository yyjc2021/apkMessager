package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GTR implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1754$t;
    public final Object A00;
    public final String A01;

    public GTR(String str, Object obj, int i) {
        this.f1754$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        ThreadSummary threadSummary;
        C34106G5n c34106G5n;
        ReachabilitySetting reachabilitySetting;
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        switch (this.f1754$t) {
            case 0:
                GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = (GroupCreateAskToUnblockDialog) this.A00;
                String str4 = this.A01;
                FbUserSession fbUserSession = groupCreateAskToUnblockDialog.A00;
                Preconditions.checkNotNull(fbUserSession);
                GLE gle = (GLE) ECG.A0r(groupCreateAskToUnblockDialog, fbUserSession, 82105);
                C31762EsC c31762EsCA00 = AbstractC33420FpL.A00(null, FNA.A0F, str4, false);
                C34820Gfu c34820GfuA01 = ((GDQ) groupCreateAskToUnblockDialog.A05.get()).A01(groupCreateAskToUnblockDialog.getContext(), 2132034810);
                c34820GfuA01.ABM();
                FbUserSession fbUserSession2 = groupCreateAskToUnblockDialog.A00;
                Preconditions.checkNotNull(fbUserSession2);
                gle.A05(fbUserSession2, c31762EsCA00, new GvW(c34820GfuA01, groupCreateAskToUnblockDialog, 1));
                return;
            case 1:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A00;
                C32827Fcu c32827Fcu = feedbackReportFragment.A0C;
                if (c32827Fcu == null) {
                    throw AnonymousClass001.A0O();
                }
                ArrayList arrayList = feedbackReportFragment.A0W;
                String str5 = this.A01;
                if (!arrayList.contains(str5)) {
                    feedbackReportFragment.A0W.add(str5);
                }
                c32827Fcu.A07.A03("report_started");
                ThreadKey threadKey = c32827Fcu.A0A;
                if (threadKey.A11()) {
                    FeedbackReportFragment feedbackReportFragment2 = c32827Fcu.A08;
                    if (feedbackReportFragment2 != null) {
                        String str6 = feedbackReportFragment2.A0U;
                        ImmutableList immutableList = feedbackReportFragment2.A0S;
                        if (str6 == null || immutableList == null || (threadSummary = c32827Fcu.A0B) == null || threadSummary.A1B == null) {
                            return;
                        }
                        GQ8 gq8 = c32827Fcu.A06;
                        FbUserSession fbUserSession3 = c32827Fcu.A01;
                        gq8.A02(fbUserSession3, ECr.A00(c32827Fcu, 33), new C35640Gwp(feedbackReportFragment2, c32827Fcu, str5, 5), immutableList, null, str6, feedbackReportFragment2.A0V, C18N.A08(C1CO.A0B(fbUserSession3, 0), 36596351177854135L), Long.parseLong(AbstractC93744aC.A0n(threadKey)), Long.parseLong(str5));
                        return;
                    }
                    return;
                }
                FeedbackReportFragment feedbackReportFragment3 = c32827Fcu.A08;
                if (feedbackReportFragment3 == null) {
                    throw AnonymousClass001.A0O();
                }
                String str7 = feedbackReportFragment3.A0U;
                if (str7 != null) {
                    C35156GlW c35156GlW = new C35156GlW(c32827Fcu, 1);
                    FbUserSession fbUserSession4 = c32827Fcu.A01;
                    Context context = c32827Fcu.A00;
                    FRXParams fRXParams = c32827Fcu.A05;
                    C34215GCx c34215GCx = new C34215GCx(context, fbUserSession4, fRXParams, null);
                    ThreadKey threadKey2 = c32827Fcu.A0A;
                    c34215GCx.A01(fbUserSession4, c35156GlW, threadKey2, str5, str7);
                    feedbackReportFragment3.A1U();
                    C135286Vy c135286Vy = c32827Fcu.A03;
                    EnumC113335Tj enumC113335Tj = fRXParams.A00;
                    C24750yX.A0C(enumC113335Tj);
                    EnumC113315Th enumC113315Th = fRXParams.A09;
                    C24750yX.A0C(enumC113315Th);
                    c135286Vy.A0B(fbUserSession4, enumC113335Tj, threadKey2, enumC113315Th, str5, null);
                    return;
                }
                return;
            case 2:
                F4F f4f = (F4F) this.A00;
                c34106G5n = f4f.A04;
                if (c34106G5n != null) {
                    reachabilitySetting = f4f.A05;
                    if (reachabilitySetting != null) {
                        str = f4f.A08;
                        str2 = this.A01;
                        z = true;
                        z2 = true;
                        C34106G5n.A00(c34106G5n, reachabilitySetting, str, str2, z, z2);
                        return;
                    }
                    str3 = "reachabilitySetting";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str3 = "presenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            default:
                F4F f4f2 = (F4F) this.A00;
                c34106G5n = f4f2.A04;
                if (c34106G5n != null) {
                    reachabilitySetting = f4f2.A05;
                    if (reachabilitySetting != null) {
                        str = f4f2.A08;
                        str2 = this.A01;
                        z2 = false;
                        z = true;
                        C34106G5n.A00(c34106G5n, reachabilitySetting, str, str2, z, z2);
                        return;
                    }
                    str3 = "reachabilitySetting";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str3 = "presenter";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }
}
