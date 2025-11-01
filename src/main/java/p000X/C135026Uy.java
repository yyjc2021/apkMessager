package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.6Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135026Uy implements InterfaceC21986Adj {
    public final Context A00;
    public final InterfaceC163717ku A01;
    public final InterfaceC1519378y A02;
    public final InterfaceC12750aj A03;

    public C135026Uy(Context context, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        this.A00 = context;
        this.A03 = new C187298rX(context, 27);
        this.A01 = interfaceC163717ku;
        this.A02 = interfaceC1519378y;
    }

    @Override // p000X.InterfaceC21986Adj
    public void Bs9(FbUserSession fbUserSession, C181488gO c181488gO) {
        C121885oW c121885oW;
        CallToAction callToActionA00;
        C24750yX.A0I(fbUserSession, c181488gO);
        Message message = c181488gO.A03;
        C58462jc c58462jcA00 = C8ZG.A00(message);
        if (c58462jcA00 == null || (c121885oW = (C121885oW) c58462jcA00.A0L(322316244, C121885oW.class, 423528630)) == null || (callToActionA00 = AbstractC121895oX.A00(c121885oW)) == null) {
            return;
        }
        GJL gjl = new GJL();
        gjl.A01 = this.A01.getChildFragmentManager();
        InterfaceC1519378y interfaceC1519378y = this.A02;
        gjl.A06 = interfaceC1519378y.BIw();
        ThreadSummary threadSummaryBJ8 = interfaceC1519378y.BJ8();
        C24750yX.A0F(threadSummaryBJ8);
        gjl.A07 = threadSummaryBJ8;
        gjl.A05 = message;
        gjl.A08 = NavigationTrigger.A03("breadcrumb");
        gjl.A03 = EnumC32459FLb.A05;
        ((C34411GQb) this.A03.get()).A03(fbUserSession, new CallToActionContextParams(gjl), callToActionA00);
    }
}
