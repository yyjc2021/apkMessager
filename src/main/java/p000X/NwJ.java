package p000X;

import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes9.dex */
public final class NwJ implements OXj {
    public final /* synthetic */ LT1 A00;
    public final /* synthetic */ PaymentFormEditTextView A01;
    public final /* synthetic */ String A02;

    public NwJ(LT1 lt1, PaymentFormEditTextView paymentFormEditTextView, String str) {
        this.A00 = lt1;
        this.A01 = paymentFormEditTextView;
        this.A02 = str;
    }

    @Override // p000X.OXj
    public OUY AtP() {
        return new C49759Nxn(AbstractC22356AkH.A0p(this.A01.A02));
    }

    @Override // p000X.OXj
    public void BuV() {
        char c;
        FbTextView fbTextView;
        LT1 lt1 = this.A00;
        String str = this.A02;
        switch (str.hashCode()) {
            case -1809289019:
                if (str.equals("name_input_controller_fragment_tag")) {
                    c = 0;
                    break;
                } else {
                    return;
                }
            case -559108585:
                if (str.equals("billing_zip_input_controller_fragment_tag")) {
                    c = 1;
                    break;
                } else {
                    return;
                }
            case -275321781:
                if (str.equals("state_input_controller_fragment_tag")) {
                    c = 2;
                    break;
                } else {
                    return;
                }
            case 1040861093:
                if (str.equals("city_input_controller_fragment_tag")) {
                    c = 3;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        switch (c) {
            case 0:
                fbTextView = lt1.A0P;
                break;
            case 1:
                fbTextView = lt1.A0R;
                break;
            case 2:
                fbTextView = lt1.A0Q;
                break;
            default:
                fbTextView = lt1.A0O;
                break;
        }
        if (fbTextView != null) {
            fbTextView.setVisibility(8);
        }
    }

    @Override // p000X.OXj
    public void CTr(String str) {
        FbTextView fbTextView;
        FbTextView fbTextView2;
        FbTextView fbTextView3;
        FbTextView fbTextView4;
        FbTextView fbTextView5;
        LT1 lt1 = this.A00;
        String str2 = this.A02;
        switch (str2.hashCode()) {
            case -1809289019:
                if (str2.equals("name_input_controller_fragment_tag") && (fbTextView5 = lt1.A0P) != null) {
                    fbTextView5.setText(str);
                    fbTextView2 = lt1.A0P;
                    break;
                } else {
                    return;
                }
                break;
            case -559108585:
                if (str2.equals("billing_zip_input_controller_fragment_tag") && (fbTextView4 = lt1.A0R) != null) {
                    fbTextView4.setText(str);
                    fbTextView2 = lt1.A0R;
                    break;
                } else {
                    return;
                }
            case -275321781:
                if (str2.equals("state_input_controller_fragment_tag") && (fbTextView3 = lt1.A0Q) != null) {
                    fbTextView3.setText(str);
                    fbTextView2 = lt1.A0Q;
                    break;
                } else {
                    return;
                }
                break;
            case 1040861093:
                if (str2.equals("city_input_controller_fragment_tag") && (fbTextView = lt1.A0O) != null) {
                    fbTextView.setText(str);
                    fbTextView2 = lt1.A0O;
                    break;
                } else {
                    return;
                }
                break;
            default:
                return;
        }
        fbTextView2.setVisibility(0);
    }
}
