package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* loaded from: classes9.dex */
public final class Nm8 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "TwoFacServiceHandler";
    public final C49449NoT A00 = (C49449NoT) AbstractC272018e.A05(131817);
    public final NoU A01 = (NoU) AbstractC272018e.A05(131802);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        String str = c1nl.A06;
        if ("check_approved_machine".equals(str)) {
            Parcelable parcelable = c1nl.A00.getParcelable("checkApprovedMachineParams");
            C1UK c1ukA0W = AbstractC44812L6r.A0W();
            return OperationResult.A05(AbstractC44810L6p.A0c(CallerContext.A06(Nm8.class), this.A00, c1ukA0W, parcelable));
        }
        if (!C18M.A00(471).equals(str)) {
            throw AbstractC10760Rg.A04("unknown operation type: ", str);
        }
        Parcelable parcelable2 = c1nl.A00.getParcelable("loginApprovalsResendCodeParams");
        AbstractC44812L6r.A0W().A06(CallerContext.A06(Nm8.class), this.A01, parcelable2);
        return OperationResult.A00;
    }
}
