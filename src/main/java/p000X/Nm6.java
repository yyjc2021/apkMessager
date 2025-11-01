package p000X;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.api.negativefeedback.NegativeFeedbackActionMethod$Params;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* loaded from: classes9.dex */
public final class Nm6 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "NegativeFeedbackActionHandler";
    public final NoV A00 = (NoV) AbstractC272018e.A05(115379);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws Exception {
        C24750yX.A0G(c1nl, 0);
        int i = Build.VERSION.SDK_INT;
        String strA00 = AbstractC36434HSp.A00(357);
        Bundle bundle = c1nl.A00;
        ((C1UK) ECG.A0q()).A05(AbstractC93744aC.A0C(this), this.A00, null, AbstractC08260Ek.A01(NegativeFeedbackActionMethod$Params.CREATOR, i >= 33 ? (Parcelable) bundle.getParcelable(strA00, Parcelable.class) : bundle.getParcelable(strA00), NegativeFeedbackActionMethod$Params.class));
        OperationResult operationResult = OperationResult.A00;
        C24750yX.A0C(operationResult);
        return operationResult;
    }
}
