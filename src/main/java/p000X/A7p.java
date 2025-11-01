package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.payments.plugins.core.adminmessagewithlink.b2cescalation.B2CMessengerEscalationAdminMessageWithLink;

/* loaded from: classes5.dex */
public final class A7p implements View.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ B2CMessengerEscalationAdminMessageWithLink A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public A7p(Context context, B2CMessengerEscalationAdminMessageWithLink b2CMessengerEscalationAdminMessageWithLink, String str, String str2) {
        this.A02 = str;
        this.A03 = str2;
        this.A01 = b2CMessengerEscalationAdminMessageWithLink;
        this.A00 = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(-1924215546);
        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.fbpay.care.contact_support");
        n3iA0D.A02("invoice_id", this.A02);
        n3iA0D.A02("order_item_id", this.A03);
        C46106LqV c46106LqVA00 = n3iA0D.A00();
        C44827L7j c44827L7j = (C44827L7j) C273418w.A0D(this.A01.A01);
        Context context = this.A00;
        C24750yX.A0F(context);
        c44827L7j.A0B(context, c46106LqVA00);
        C0DX.A0B(1759750483, iA05);
    }
}
