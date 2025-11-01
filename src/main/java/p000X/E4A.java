package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.business.feedback.model.BusinessResponseFeedbackParams;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4A extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1579$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4A(Object obj, Object obj2, String str, String str2, int i) {
        super(2);
        this.f1579$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f1579$t != 0) {
            C41681s6 c41681s6 = (C41681s6) obj;
            boolean zA1U = AnonymousClass001.A1U(obj2);
            C24750yX.A0G(c41681s6, 0);
            ThreadKey threadKey = (ThreadKey) this.A00;
            if (threadKey != null) {
                Context contextA00 = C41681s6.A00(c41681s6);
                C271918d c271918dA00 = C271918d.A00(98414);
                FbUserSession fbUserSession = ((BusinessResponseFeedbackGutterDecoration) this.A01).A00;
                BusinessResponseFeedbackParams businessResponseFeedbackParams = new BusinessResponseFeedbackParams(this.A02, zA1U ? C0RG.A00 : C0RG.A01, this.A03);
                C24750yX.A0G(fbUserSession, 0);
                ((G6J) c271918dA00.get()).A00(contextA00, fbUserSession, threadKey, businessResponseFeedbackParams, true);
            }
        } else {
            InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
            if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
                interfaceC10960Sg.DB8();
            } else {
                AbstractC57480SoD.A00(interfaceC10960Sg, (AbstractC26053CPw) this.A01, this.A03, this.A02, (InterfaceC60216UDy) this.A00, 0);
            }
        }
        return C0Es.A00;
    }
}
