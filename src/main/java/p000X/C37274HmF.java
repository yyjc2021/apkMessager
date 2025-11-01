package p000X;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;

/* renamed from: X.HmF */
/* loaded from: classes8.dex */
public final class C37274HmF extends ArrayAdapter {
    public final /* synthetic */ IY7 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37274HmF(Context context, IY7 iy7) {
        super(context, 0);
        this.A00 = iy7;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        IY7 iy7 = this.A00;
        Filter filter = iy7.A00;
        if (filter != null) {
            return filter;
        }
        C37294Hmg c37294Hmg = new C37294Hmg(this);
        iy7.A00 = c37294Hmg;
        return c37294Hmg;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C39208IjE c39208IjE;
        if (view == null) {
            c39208IjE = new C39208IjE(getContext());
            c39208IjE.A0E(C01932._name_removed__res_0x7f1e009e);
            c39208IjE.A00 = AbstractC36436HSr.A0P(c39208IjE, R.id._name_removed__res_0x7f0b01fc);
            c39208IjE.A01 = AbstractC93764aE.A0P(c39208IjE, R.id._name_removed__res_0x7f0b01fd);
        } else {
            c39208IjE = (C39208IjE) view;
        }
        SendPaymentBankDetails sendPaymentBankDetails = (SendPaymentBankDetails) getItem(i);
        if (sendPaymentBankDetails != null) {
            byte[] bArrDecode = Base64.decode(sendPaymentBankDetails.A04, 0);
            c39208IjE.A00.setImageBitmap(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            c39208IjE.A01.setText(sendPaymentBankDetails.A05);
        }
        return c39208IjE;
    }
}
