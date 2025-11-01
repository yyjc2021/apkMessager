package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class CZQ {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC30129E9p A04;
    public DeleteThreadDialogFragment A05;

    public final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, ThreadKey threadKey, String str, String str2, String str3) {
        EnumC28011By enumC28011By2 = enumC28011By;
        C24750yX.A0G(str3, 7);
        if (enumC28011By == null) {
            enumC28011By2 = EnumC28011By.A0S;
        }
        ((EN0) C273418w.A0D(this.A03)).A05(enumC28011By2, threadKey, str2, 8);
        C273418w c273418wA00 = C27791Ba.A00(context, 49309);
        C34114G6i c34114G6i = DeleteThreadDialogFragment.A0L;
        boolean zA1W = C18O.A1W(enumC28011By2, EnumC28011By.A0T);
        Resources resources = context.getResources();
        String string = zA1W ? resources.getString(2132033306) : AbstractC22360AkL.A0r(resources, 1, R.plurals._name_removed__res_0x7f12007e);
        C24750yX.A0F(string);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(threadKey);
        C24750yX.A0G(string, 0);
        DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = c34114G6i.A00(new C34103G5k(immutableListA0y, null, null, null, null, AbstractC93744aC.A0k(context.getResources(), 2132025930), "MessageRequestsActionHelper", null, AbstractC93744aC.A0k(context.getResources(), 2132025932), null, string));
        this.A05 = deleteThreadDialogFragmentA00;
        DP3 dp3 = new DP3(fbUserSession, c273418wA00, enumC28011By2, threadKey, this, str2, str, str3);
        deleteThreadDialogFragmentA00.A05 = dp3;
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        C1C7.A03(interfaceC76673fl, fbUserSession, 68377);
        if (C18N.A1X(C1CO.A03(), 72341826383650554L)) {
            C27759D2u c27759D2u = (C27759D2u) AbstractC272018e.A09(interfaceC76673fl, 83273);
            DeleteThreadDialogFragment deleteThreadDialogFragment = this.A05;
            if (deleteThreadDialogFragment != null) {
                AbstractC42681u7.A02(null, null, new C36187HIj(context, c0x0, fbUserSession, C273318u.A01(context, 99300), threadKey, dp3, deleteThreadDialogFragment, c27759D2u, "delete_message_request_dialog", null), AbstractC93754aD.A10(), 3);
                return;
            }
        } else {
            DeleteThreadDialogFragment deleteThreadDialogFragment2 = this.A05;
            if (deleteThreadDialogFragment2 != null) {
                deleteThreadDialogFragment2.A0x(c0x0, "delete_message_request_dialog");
                return;
            }
        }
        C24750yX.A0O("deleteThreadDialogFragment");
        throw C0RU.createAndThrow();
    }

    public final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, String str, String str2) {
        String strA15;
        ParticipantInfo participantInfo;
        AbstractC165637oT.A1P(c0x0, context, str2);
        C24750yX.A0G(fbUserSession, 5);
        ThreadParticipant threadParticipantA02 = C2P5.A02(threadSummary);
        if (threadParticipantA02 == null || (participantInfo = threadParticipantA02.A05) == null || (strA15 = participantInfo.A0G.f3830id) == null) {
            strA15 = AbstractC93734aB.A15(threadSummary.A0i);
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null) {
            enumC28011By = EnumC28011By.A0S;
        }
        A00(context, c0x0, fbUserSession, enumC28011By, threadKeyA0b, str, str2, strA15);
    }

    @NeverInline
    public final void A02(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) throws Resources.NotFoundException {
        ((C34678GdW) AbstractC93744aC.A0f(this.A00, 100157)).A02(c0x0, fbUserSession, new C28135DNk(fbUserSession, threadSummary, this), threadSummary, null);
    }

    public final void A03(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(num, 1);
        ((C122585pq) AbstractC93754aD.A0m(this.A00, fbUserSession, 82433)).A00(1 - num.intValue() != 0 ? 2 : 1);
    }
}
