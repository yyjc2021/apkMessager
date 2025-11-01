package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quickpromotion.chatentity.models.FeedbackOnQPMessageActionParam;
import redex.C$StoreFenceHelper;

/* renamed from: X.A6j */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnClickListenerC21085A6j implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f713$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DialogInterfaceOnClickListenerC21085A6j(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f713$t = i;
        this.A01 = obj2;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String strA0T;
        if (this.f713$t != 0) {
            C207139s6 c207139s6 = (C207139s6) this.A03;
            PfT pfT = (PfT) this.A01;
            ((C209249xD) AbstractC272018e.A05(69346)).A00(pfT.loggerEntryPointValue, C9ZZ.CONTINUE_BUTTON_CLICK);
            Context context = (Context) this.A00;
            FbUserSession fbUserSession = (FbUserSession) this.A02;
            C273418w.A0G(c207139s6.A00);
            C9z5.A00(fbUserSession, context);
            return;
        }
        FbUserSession fbUserSession2 = (FbUserSession) this.A01;
        boolean zA1O = AnonymousClass001.A1O(((C0CN) this.A02).element);
        C9KO c9ko = (C9KO) this.A03;
        String strValueOf = String.valueOf(c9ko.A02.A02);
        C24750yX.A0G(fbUserSession2, 1);
        FeedbackOnQPMessageActionParam feedbackOnQPMessageActionParam = new FeedbackOnQPMessageActionParam();
        feedbackOnQPMessageActionParam.A00 = fbUserSession2;
        feedbackOnQPMessageActionParam.positiveFeedback = zA1O;
        feedbackOnQPMessageActionParam.qpId = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            strA0T = C37991kY.A00().A0T(feedbackOnQPMessageActionParam);
        } catch (AbstractC79203mA e) {
            C18960nH.A0H("FeedbackOnQPMessageActionParam", "serialize FeedbackOnQPMessageActionParam data failed", e);
            strA0T = null;
        }
        C273418w c273418wA00 = C273518x.A00(16433);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 65707);
        C273418w.A0E(c273418wA00).execute(new AVA(AbstractC93734aB.A0W(), c273418wA02, C273318u.A00(66216), c9ko, strA0T));
        dialogInterface.dismiss();
    }
}
