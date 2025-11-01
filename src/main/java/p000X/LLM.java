package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.facebookpay.logging.FBPayLoggerData;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLM extends Fragment implements OVB {
    public static final String __redex_internal_original_name = "FBPayAuthCVVFragment";
    public C46909MVw A00;
    public LLr A01;
    public M77 A02;

    private void A01() {
        this.A00.A00.setVisibility(8);
        Bundle bundleRequireArguments = requireArguments();
        C06D.A02(bundleRequireArguments);
        if (!bundleRequireArguments.getBoolean("AUTH_FLOW_UTIL_SHOULD_OPEN_PAYPAL_LOGIN_DIRECTLY", false)) {
            this.A00.A0A.setVisibility(0);
        }
        Fragment fragmentA0a = getChildFragmentManager().A0a("FBPAY_AUTH_PAYPAL_FRAGMENT_TAG");
        if (fragmentA0a != null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            c0a7A0L.A0L(fragmentA0a);
            c0a7A0L.A07();
        }
    }

    public static void A02(LLM llm) {
        llm.A00.A00.setVisibility(0);
        llm.A00.A0A.setVisibility(4);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("WEB_FRAGMENT_LOAD_URL", AbstractC44810L6p.A0h(llm.A01.A01, "PAYPAL_LOGIN_URL"));
        bundleA0G.putStringArray("WEB_FRAGMENT_INTERCEPT_URLS", new String[]{"fb://paypal_connect_success/", "fb://paypal_connect_fail/", "fb-messenger://paypal_connect_success/", "fb-messenger://paypal_connect_fail/", "https://www.instagram.com/payments/paypal_connect_success", "https://www.instagram.com/payments/paypal_connect_fail"});
        Fragment fragmentA00 = C95914eP.A09().A08.A00(bundleA0G, "AUTH_WEB_VIEW");
        fragmentA00.setTargetFragment(null, 1111);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(llm);
        c0a7A0L.A0S(fragmentA00, "FBPAY_AUTH_PAYPAL_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b10f6);
        c0a7A0L.A06();
    }

    public static void A03(LLM llm, String str) {
        C95914eP.A09().A04.Beu(str, NHS.A02(llm.requireArguments()));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0063  */
    @Override // p000X.OVB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean C6o(Bundle bundle, int i, boolean z) {
        String string;
        if (i != 1111) {
            return false;
        }
        C06D.A02(bundle);
        String string2 = bundle.getString("WEB_FRAGMENT_INTERCEPTED_URL");
        String queryParameter = !TextUtils.isEmpty(string2) ? Uri.parse(string2).getQueryParameter("access_token") : null;
        A01();
        if (!TextUtils.isEmpty(queryParameter)) {
            LLr lLr = this.A01;
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            lLr.A09 = queryParameter;
            lLr.A04.postValue(null);
            LLr.A00(lLr);
            return false;
        }
        LLr lLr2 = this.A01;
        String string3 = bundle.getString("WEB_FRAGMENT_INTERCEPTED_URL", "");
        if (URLUtil.isValidUrl(string3)) {
            string = Uri.parse(string3).getQueryParameter("error_message");
            if (TextUtils.isEmpty(string)) {
                string = bundle.getString("ERROR_MESSAGE", "");
            }
        }
        lLr2.A04.postValue(AnonymousClass001.A0T(string));
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(910701201);
        super.onCreate(bundle);
        this.A02 = (M77) C95914eP.A09().A03(getActivity(), M77.class);
        C0DX.A08(-1720865477, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1976886797);
        M77 m77 = this.A02;
        OV8 ov8 = m77.A01;
        View viewA0C = ECF.A0C(((C49852O1e) ov8).A00, viewGroup, m77.A00);
        C24750yX.A0C(viewA0C);
        C0DX.A08(698431714, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(686483195);
        super.onDestroyView();
        N6Y.A00(this.A00.A03);
        this.A00 = null;
        C0DX.A08(-548785408, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C46909MVw c46909MVw = new C46909MVw();
        c46909MVw.A09 = (Toolbar) view.requireViewById(R.id._name_removed__res_0x7f0b1731);
        c46909MVw.A08 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1707);
        c46909MVw.A04 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b068e);
        c46909MVw.A01 = view.requireViewById(R.id._name_removed__res_0x7f0b122a);
        c46909MVw.A05 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b07da);
        c46909MVw.A03 = (EditText) view.requireViewById(R.id._name_removed__res_0x7f0b0631);
        c46909MVw.A07 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1691);
        c46909MVw.A02 = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b0194);
        c46909MVw.A06 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b0818);
        c46909MVw.A00 = view.requireViewById(R.id._name_removed__res_0x7f0b10f6);
        c46909MVw.A0A = (Group) view.requireViewById(R.id._name_removed__res_0x7f0b10f8);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46909MVw;
        ViewModelProvider viewModelProviderA00 = N3L.A00(this);
        LLr lLr = (LLr) viewModelProviderA00.get(LLr.class);
        this.A01 = lLr;
        lLr.A02(requireArguments());
        this.A00.A01.setVisibility(8);
        this.A00.A09.A0P(ViewOnClickListenerC48815NbS.A00(this, 74));
        Drawable drawableA0E = this.A00.A09.A0E();
        if (drawableA0E != null) {
            this.A00.A09.A0O(C95914eP.A04().A04(requireActivity(), drawableA0E));
        }
        this.A00.A03.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.A01.A01())});
        this.A00.A03.setInputType(18);
        C48778Naq.A00(this.A00.A03, this, 34);
        ViewOnClickListenerC48815NbS.A01(this.A00.A02, this, 73);
        LBf.A02(this, this.A01.A04, 28);
        LBf.A02(this, this.A01.A02, 29);
        LBf.A03(this, this.A01.A03, LBf.A00(this, 30), 55);
        this.A00.A01.setVisibility(0);
        C45046LLo c45046LLo = (C45046LLo) viewModelProviderA00.get(C45046LLo.class);
        FBPayLoggerData fBPayLoggerDataA00 = NHS.A00(requireArguments());
        C24750yX.A0G(fBPayLoggerDataA00, 0);
        c45046LLo.A01 = fBPayLoggerDataA00;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData liveDataSwitchMap = Transformations.switchMap(this.A01.A05, new C50239OHz(c45046LLo, this, 6));
        mediatorLiveData.addSource(this.A01.A04, new C48884Ncg(2, mediatorLiveData, liveDataSwitchMap, this));
        mediatorLiveData.addSource(liveDataSwitchMap, new C48897Nct(mediatorLiveData, this, 8));
        LBf.A02(this, mediatorLiveData, 31);
        A01();
        boolean zA03 = this.A01.A03();
        TextView textView = this.A00.A07;
        int i = zA03 ? 8 : 0;
        textView.setVisibility(i);
        this.A00.A03.setVisibility(i);
        A03(this, this.A01.A03() ? "fbpay_verify_paypal_display" : "fbpay_verify_cvv_display");
        Bundle bundleRequireArguments = requireArguments();
        C06D.A02(bundleRequireArguments);
        if (bundleRequireArguments.getBoolean("AUTH_FLOW_UTIL_SHOULD_OPEN_PAYPAL_LOGIN_DIRECTLY", false)) {
            A02(this);
        }
    }
}
