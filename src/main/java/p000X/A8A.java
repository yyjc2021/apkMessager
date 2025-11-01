package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.games.plugins.botfeedback.adminmessage.InstantGamesBotFeedbackAdminMessageWithLink;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A8A implements View.OnClickListener {

    /* renamed from: $t */
    public final int f738$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public A8A(Context context, EnumC198309Yl enumC198309Yl, FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        this.f738$t = i;
        if (2 - i != 0) {
            this.A02 = enumC198309Yl;
            this.A00 = context;
            this.A03 = threadKey;
            this.A01 = fbUserSession;
        } else {
            this.A01 = fbUserSession;
            this.A00 = context;
            this.A03 = threadKey;
            this.A02 = enumC198309Yl;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f738$t) {
            case 0:
                iA05 = C0DX.A05(-2036143700);
                ((C208309uk) AbstractC165617oR.A0o(this.A03)).A00((Context) this.A00, (C0X0) this.A02, (FbUserSession) this.A01, "THREAD_SETTINGS");
                i = 820631964;
                break;
            case 1:
                iA05 = C0DX.A05(1193972172);
                HRJ hrj = (HRJ) C273418w.A0D(((InstantGamesBotFeedbackAdminMessageWithLink) this.A03).A00);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                hrj.DA0((C0X0) this.A00, fbUserSession, EnumC113335Tj.A12, (ThreadSummary) this.A02, EnumC113315Th.A0C);
                i = -27138602;
                break;
            case 2:
                iA05 = C0DX.A05(273501558);
                Context context = (Context) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                AbstractC202769jY.A00(C9ZY.LEAD_FORM_GET_QUOTE, threadKey);
                AbstractC272018e.A05(69330);
                C209779yY.A00(context, AbstractC93734aB.A15(threadKey), C24750yX.A03(this.A02), "messenger_thread_null_state");
                i = -217508371;
                break;
            case 3:
                iA05 = C0DX.A05(605641344);
                Object obj = this.A02;
                if (obj.equals(EnumC198309Yl.BOOK_NOW)) {
                    AbstractC272018e.A05(69330);
                    Context context2 = (Context) this.A00;
                    ThreadKey threadKey2 = (ThreadKey) this.A03;
                    C209779yY.A00(context2, AbstractC93734aB.A15(threadKey2), C24750yX.A03(obj), "messenger_thread_null_state");
                    AbstractC202769jY.A00(C9ZY.LEAD_FORM_BOOK_NOW, threadKey2);
                } else {
                    Context context3 = (Context) this.A00;
                    ThreadKey threadKey3 = (ThreadKey) this.A03;
                    AbstractC202769jY.A00(C9ZY.APPOINTMENT_REQUEST, threadKey3);
                    AbstractC272018e.A05(69330);
                    String strA15 = AbstractC93734aB.A15(threadKey3);
                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.lro.intent_classification.request_time");
                    n3iA0D.A02("page_id", strA15);
                    n3iA0D.A02("referrer_ui_component", "messenger_thread_null_state");
                    AbstractC165607oQ.A1F(context3, AbstractC76803hP.A06(), n3iA0D);
                }
                i = -1909347220;
                break;
            case 4:
                ((C208309uk) this.A00).A00((Context) this.A02, (C0X0) this.A03, (FbUserSession) this.A01, "NULL_STATE");
                return;
            case 5:
                iA05 = C0DX.A05(1689959187);
                GTB gtb = (GTB) AbstractC272018e.A05(101283);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A03;
                CHG chg = MigBottomSheetDialogFragment.A00;
                gtb.A0D(((C41681s6) this.A00).A0C, AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/329901696451149?ref=ipl"), baseMigBottomSheetDialogFragment.fbUserSession, EnumC93794aH.A0d);
                ThreadKey threadKey4 = (ThreadKey) this.A01;
                FbUserSession fbUserSession2 = baseMigBottomSheetDialogFragment.fbUserSession;
                C24750yX.A0I(fbUserSession2, threadKey4);
                A2F.A00(fbUserSession2, threadKey4, C0RG.A05);
                i = 227899299;
                break;
            default:
                iA05 = C0DX.A05(-2085811628);
                InterfaceC22008Ae5 interfaceC22008Ae5 = ((C9KB) this.A03).A01.A04;
                C41681s6 c41681s6 = ((C479229a) this.A02).A06;
                C24750yX.A0F(view);
                AnonymousClass834 anonymousClass834 = (AnonymousClass834) this.A01;
                C2JG c2jg = (C2JG) this.A00;
                C21254AEj c21254AEj = new C21254AEj();
                c21254AEj.A00 = c2jg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC22008Ae5.Bus(view, c41681s6, c21254AEj, anonymousClass834);
                i = 172647421;
                break;
        }
        C0DX.A0B(i, iA05);
    }

    public A8A(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f738$t = i;
        this.A01 = obj3;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = obj4;
    }
}
