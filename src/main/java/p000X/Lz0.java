package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.payments.shipping.form.ShippingAddressActivity;
import com.facebook.payments.shipping.model.ShippingParams;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class Lz0 extends PaymentsComponentViewGroup implements View.OnClickListener, InterfaceC50844OfG {
    public NxF A00;

    @Override // p000X.InterfaceC50844OfG
    public void Buc() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-562024156);
        Context context = getContext();
        ShippingParams shippingParams = this.A00.A00;
        Preconditions.checkNotNull(context);
        Intent intentA0E = C18N.A0E(context, ShippingAddressActivity.class);
        intentA0E.putExtra("extra_shipping_address_params", shippingParams);
        super.A00.A04(intentA0E, 101);
        C0DX.A0B(404227686, iA05);
    }
}
