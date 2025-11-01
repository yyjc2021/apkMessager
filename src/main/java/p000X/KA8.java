package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.payments.confirmation.tetra.TetraConfirmationSubscriptionInfoRowView;

/* loaded from: classes8.dex */
public final class KA8 implements InterfaceC44259Ktg {
    public final /* synthetic */ TetraConfirmationSubscriptionInfoRowView A00;

    public KA8(TetraConfirmationSubscriptionInfoRowView tetraConfirmationSubscriptionInfoRowView) {
        this.A00 = tetraConfirmationSubscriptionInfoRowView;
    }

    @Override // p000X.InterfaceC44259Ktg
    public void C38(C58462jc c58462jc) {
        String strA0o = c58462jc.A0o();
        if (strA0o != null) {
            TetraConfirmationSubscriptionInfoRowView tetraConfirmationSubscriptionInfoRowView = this.A00;
            HQV hqv = tetraConfirmationSubscriptionInfoRowView.A02;
            Context context = tetraConfirmationSubscriptionInfoRowView.getContext();
            Intent intentAu1 = hqv.Au1(context, strA0o);
            if (intentAu1 != null) {
                AbstractC10200Or.A09(context, intentAu1);
            }
        }
    }
}
