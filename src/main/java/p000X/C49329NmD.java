package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.NmD */
/* loaded from: classes9.dex */
public final class C49329NmD implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "PostSurveyServiceHandler";
    public final C49473Not A00 = (C49473Not) AbstractC272018e.A05(131968);
    public final C49474Nou A01 = (C49474Nou) AbstractC272018e.A05(131967);

    public static final C49329NmD A00() {
        return new C49329NmD();
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        Parcelable parcelable;
        InterfaceC93664a3 interfaceC93664a3;
        String str = c1nl.A06;
        C1UK c1ukA0W = AbstractC44812L6r.A0W();
        if (C18M.A00(2013).equals(str)) {
            parcelable = c1nl.A00.getParcelable("postSurveyAnswersParams");
            interfaceC93664a3 = this.A00;
        } else {
            if (!C18M.A00(2014).equals(str)) {
                throw AbstractC10760Rg.A04("unknown operation type: ", str);
            }
            parcelable = c1nl.A00.getParcelable("postSurveyImpressionsParams");
            interfaceC93664a3 = this.A01;
        }
        c1ukA0W.A06(CallerContext.A06(C49329NmD.class), interfaceC93664a3, parcelable);
        return OperationResult.A00;
    }
}
