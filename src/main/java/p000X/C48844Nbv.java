package p000X;

import android.content.Intent;
import android.location.Address;
import android.os.Parcelable;
import android.view.View;
import android.widget.AdapterView;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.facebook.bugreporter.activity.categorylist.CategoryListFragment;
import com.facebook.common.locale.Country;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.paymentmethods.model.NetBankingMethod;
import com.facebook.payments.paymentmethods.model.SendPaymentBankDetails;
import com.facebook.payments.shipping.model.ShippingCommonParams;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nbv */
/* loaded from: classes9.dex */
public final class C48844Nbv implements AdapterView.OnItemClickListener {

    /* renamed from: $t */
    public final int f2844$t;
    public final Object A00;

    public C48844Nbv(Object obj, int i) {
        this.f2844$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Country countryA00;
        CategoryInfo categoryInfo;
        switch (this.f2844$t) {
            case 0:
                AddressTypeAheadTextView addressTypeAheadTextView = (AddressTypeAheadTextView) this.A00;
                C47822Mop c47822Mop = addressTypeAheadTextView.A05;
                Address address = (Address) addressTypeAheadTextView.A03.A03.get(i);
                LTG ltg = c47822Mop.A00;
                NMB nmb = ltg.A0a;
                nmb.A07(((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData, "address_typeahead_suggestions", "button_name");
                nmb.A07(((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData, AbstractC47171Mdb.A00(C99214kJ.A00(ltg.A05, C0RG.A0C, null, null, false)), "fb_locational_service_status");
                nmb.A04(PaymentsFlowStep.A01, ((ShippingCommonParams) ltg.A0D).paymentsLoggingSessionData, "payflows_click");
                ltg.A02.A06.setText(address.getThoroughfare());
                ltg.A0F.A0l(address.getSubThoroughfare());
                ltg.A0H.A0l(address.getLocality());
                PaymentFormEditTextView paymentFormEditTextView = ltg.A0K;
                String adminArea = address.getAdminArea();
                if (adminArea != null && adminArea.length() > 2) {
                    adminArea = AbstractC165607oQ.A1A(AbstractC58277T7o.A00, adminArea);
                }
                paymentFormEditTextView.A0l(adminArea);
                ltg.A0G.A0l(address.getPostalCode());
                if (address.getCountryCode() != null) {
                    countryA00 = Country.A00(null, address.getCountryCode());
                } else {
                    Locale locale = address.getLocale();
                    Parcelable.Creator creator = Country.CREATOR;
                    countryA00 = Country.A00(null, locale.getCountry());
                }
                ltg.A08.A0l(countryA00.A00.getDisplayCountry());
                ltg.A0A.A1X();
                FbAutoCompleteTextView fbAutoCompleteTextView = ltg.A0G.A02;
                fbAutoCompleteTextView.setSelection(fbAutoCompleteTextView.length());
                break;
            case 1:
                CategoryListFragment categoryListFragment = (CategoryListFragment) this.A00;
                NNL nnl = categoryListFragment.A02;
                Preconditions.checkNotNull(nnl);
                nnl.A03(EnumC46610MHs.A0D);
                if (categoryListFragment.A00 != null) {
                    Intent intentA03 = AbstractC76803hP.A03();
                    LJN ljn = categoryListFragment.A01;
                    Preconditions.checkNotNull(ljn);
                    if (i < ljn.A00.size() && (categoryInfo = (CategoryInfo) ljn.A00.get(i)) != null) {
                        intentA03.putExtra("category_id", String.valueOf(categoryInfo.A00));
                    }
                    categoryListFragment.A00.C5p(intentA03, categoryListFragment);
                    break;
                }
                break;
            default:
                IY7 iy7 = (IY7) this.A00;
                ArrayList arrayList = iy7.A05;
                if (arrayList != null) {
                    String str = ((SendPaymentBankDetails) arrayList.get(i)).A00;
                    String str2 = ((SendPaymentBankDetails) arrayList.get(i)).A04;
                    String str3 = ((SendPaymentBankDetails) arrayList.get(i)).A06;
                    String str4 = ((SendPaymentBankDetails) arrayList.get(i)).A05;
                    NetBankingMethod netBankingMethod = new NetBankingMethod();
                    netBankingMethod.A00 = str;
                    netBankingMethod.A01 = str2;
                    netBankingMethod.A03 = str3;
                    netBankingMethod.A02 = str4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Intent intentA032 = AbstractC76803hP.A03();
                    intentA032.putExtra("selected_payment_method", netBankingMethod);
                    iy7.A1Q().setResult(-1, intentA032);
                }
                iy7.A1Q().finish();
                break;
        }
    }
}
