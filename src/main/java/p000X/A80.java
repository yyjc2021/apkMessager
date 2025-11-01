package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.participation.participationcomposer.ParticipationComposerImplementation;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes5.dex */
public final class A80 implements View.OnClickListener {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C22724AqU A03;
    public final /* synthetic */ ParticipationComposerImplementation A04;
    public final /* synthetic */ Long A05;
    public final /* synthetic */ Long A06;
    public final /* synthetic */ Long A07;

    public A80(C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C22724AqU c22724AqU, ParticipationComposerImplementation participationComposerImplementation, Long l, Long l2, Long l3) {
        this.A07 = l;
        this.A06 = l2;
        this.A05 = l3;
        this.A03 = c22724AqU;
        this.A04 = participationComposerImplementation;
        this.A00 = c273418w;
        this.A02 = c273418w2;
        this.A01 = c273418w3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        int iA05 = C0DX.A05(815332967);
        Integer num = ParticipationComposerImplementation.A04;
        if (num == C0RG.A0C && (l3 = this.A07) != null && (l4 = this.A06) != null) {
            Long l5 = this.A05;
            String string = l5 != null ? l5.toString() : null;
            String string2 = l4.toString();
            String string3 = l3.toString();
            this.A03.A03(new CommunityMessagingLoggerModel(null, null, string, string2, string3, null, AbstractC76793hO.A00(545), "pending_review_bottom_sheet", "render_learn_more_bottom_sheet", null, null, null));
            C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(this.A00);
            ParticipationComposerImplementation participationComposerImplementation = this.A04;
            Context context = participationComposerImplementation.A00;
            C0X0 c0x0 = participationComposerImplementation.A01;
            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.messenger.groups.chats.participation.education");
            n3iA0D.A02("thread_id", string3);
            n3iA0D.A02("group_id", string2);
            c44827L7j.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 50, 100);
        } else if (num == C0RG.A01 && (l = this.A05) != null && (l2 = this.A07) != null) {
            String string4 = l.toString();
            Long l6 = this.A06;
            this.A03.A03(new CommunityMessagingLoggerModel(null, null, string4, l6 != null ? l6.toString() : null, l2.toString(), null, AbstractC22351AkC.A00(715), AbstractC22351AkC.A00(185), AbstractC22351AkC.A00(713), null, null, null));
            ParticipationComposerImplementation participationComposerImplementation2 = this.A04;
            Context context2 = participationComposerImplementation2.A00;
            C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context2, 82473)).A01(context2, 2132035326);
            c34820GfuA01.ABM();
            MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A02);
            long jLongValue = l.longValue();
            long jLongValue2 = l2.longValue();
            NsT nsT = new NsT(0, c34820GfuA01, this.A01, this.A00, participationComposerImplementation2, l, l2, l6);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, nsT);
            if (!interfaceExecutorC879147rA0P.CtE(new C59116TiT(2, jLongValue2, jLongValue, mailboxFutureImplA06, mailboxFeature, mailboxFutureImplA04))) {
                mailboxFutureImplA04.cancel(false);
                mailboxFutureImplA06.cancel(false);
            }
        }
        C0DX.A0B(-373141156, iA05);
    }
}
