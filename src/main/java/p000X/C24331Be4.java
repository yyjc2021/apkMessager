package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackFollowUpData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Be4 */
/* loaded from: classes6.dex */
public final class C24331Be4 extends C1H4 {
    public FbUserSession A00;
    public CustomerFeedbackFollowUpData A01;
    public E7K A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        CIW ciw;
        String str;
        MigColorScheme migColorScheme;
        E7K e7k;
        CustomerFeedbackFollowUpData customerFeedbackFollowUpData = this.A01;
        if (customerFeedbackFollowUpData == null || (ciw = customerFeedbackFollowUpData.A00) == null || ciw != CIW.A02 || (str = customerFeedbackFollowUpData.A01) == null || (migColorScheme = this.A03) == null || (e7k = this.A02) == null) {
            return null;
        }
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24332Be5 c24332Be5 = new C24332Be5();
        c24332Be5.A00 = fbUserSession;
        c24332Be5.A02 = migColorScheme;
        c24332Be5.A01 = e7k;
        c24332Be5.A03 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24332Be5;
    }
}
