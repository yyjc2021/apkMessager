package p000X;

import android.view.View;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;

/* renamed from: X.NbY */
/* loaded from: classes9.dex */
public final class ViewOnFocusChangeListenerC48821NbY implements View.OnFocusChangeListener {

    /* renamed from: $t */
    public final int f2839$t;
    public final Object A00;

    public ViewOnFocusChangeListenerC48821NbY(Object obj, int i) {
        this.f2839$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        LT1 lt1;
        AddressTypeAheadTextView addressTypeAheadTextView;
        switch (this.f2839$t) {
            case 0:
                if (z) {
                    NPb.A04(((LTH) this.A00).A0F, "payflows_field_focus");
                    break;
                }
                break;
            case 1:
                if (!z) {
                    ((LSu) this.A00).A1Y(!r1.A1Z());
                    break;
                }
                break;
            default:
                if (!z && (addressTypeAheadTextView = (lt1 = (LT1) this.A00).A00) != null && AbstractC29281Ij.A09(AbstractC22356AkH.A0p(addressTypeAheadTextView.A06))) {
                    LT1.A02(lt1);
                    break;
                }
                break;
        }
    }
}
