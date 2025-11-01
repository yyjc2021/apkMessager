package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.facebookpay.logging.FBPayLoggerData;
import java.io.IOException;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLI extends Fragment {
    public static final String __redex_internal_original_name = "EditTextFragment";
    public C46910MVx A00;
    public LLt A01;
    public LHL A02;
    public M78 A03;
    public final JA4 A04 = C95914eP.A01();

    public static void A01(LLI lli, String str) {
        C95914eP.A09().A04.Beu(str, NHS.A02(lli.requireArguments()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A04.A01(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.A04.A02(AbstractC93744aC.A05(this));
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-2066164819);
        super.onCreate(bundle);
        this.A02 = new LHL(requireContext(), this.A04);
        this.A03 = (M78) C95914eP.A09().A03(this.A02, M78.class);
        C0DX.A08(-962646801, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2082763139);
        M78 m78 = this.A03;
        OV8 ov8 = m78.A01;
        View viewA0C = ECF.A0C(((C49852O1e) ov8).A00, viewGroup, m78.A00);
        C24750yX.A0C(viewA0C);
        C0DX.A08(-2039305757, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-714681413);
        super.onDestroyView();
        C46910MVx c46910MVx = this.A00;
        C06D.A02(c46910MVx);
        N6Y.A00(c46910MVx.A02);
        this.A00 = null;
        C0DX.A08(993306556, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1161161828);
        super.onResume();
        this.A04.A02(AbstractC93744aC.A05(this));
        C0DX.A08(1465883729, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ba  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        int i3;
        LiveData liveDataSwitchMap;
        int i4;
        C46910MVx c46910MVx = new C46910MVx();
        c46910MVx.A0A = (Toolbar) view.requireViewById(R.id._name_removed__res_0x7f0b1731);
        c46910MVx.A09 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1707);
        c46910MVx.A04 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b068e);
        c46910MVx.A00 = view.requireViewById(R.id._name_removed__res_0x7f0b122a);
        c46910MVx.A05 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b07da);
        c46910MVx.A02 = (EditText) view.requireViewById(R.id._name_removed__res_0x7f0b0631);
        c46910MVx.A03 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b0632);
        c46910MVx.A08 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1691);
        c46910MVx.A06 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b08e9);
        c46910MVx.A01 = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b10b5);
        c46910MVx.A07 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b08e5);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46910MVx;
        ViewModelProvider viewModelProviderA00 = N3L.A00(this);
        LLt lLt = (LLt) viewModelProviderA00.get(LLt.class);
        this.A01 = lLt;
        Bundle bundleRequireArguments = requireArguments();
        Fragment fragment = this.mParentFragment;
        lLt.A02(bundleRequireArguments, fragment instanceof InterfaceC50543OXt ? ((InterfaceC50543OXt) fragment).Avb() : null);
        A01(this, AbstractC44810L6p.A0h(requireArguments(), "FBPAY_AUTH_STEP_SCREEN_DISPLAY_LOG"));
        C46910MVx c46910MVx2 = this.A00;
        C06D.A02(c46910MVx2);
        c46910MVx2.A00.setVisibility(8);
        this.A00.A08.setText(this.A02.getString(2132018812));
        C46910MVx c46910MVx3 = this.A00;
        C06D.A02(c46910MVx3);
        c46910MVx3.A0A.A0P(ViewOnClickListenerC48815NbS.A00(this, 75));
        Drawable drawableA0E = this.A00.A0A.A0E();
        if (drawableA0E != null) {
            C46910MVx c46910MVx4 = this.A00;
            C06D.A02(c46910MVx4);
            c46910MVx4.A0A.A0O(C95914eP.A04().A04(requireActivity(), drawableA0E));
        }
        C40984JaE c40984JaEA04 = C95914eP.A04();
        requireActivity();
        C46910MVx c46910MVx5 = this.A00;
        C06D.A02(c46910MVx5);
        ImageView imageView = c46910MVx5.A03;
        C24750yX.A0G(imageView, 1);
        C45811zp c45811zp = C45801zo.A03;
        imageView.setColorFilter(C45811zp.A00(C40984JaE.A00(c40984JaEA04).B7P()));
        LLt lLt2 = this.A01;
        String strA02 = AbstractC48731NOc.A02(lLt2.A01, 2);
        String strA022 = AbstractC48731NOc.A02(lLt2.A01, 1);
        C06D.A02(strA022);
        boolean zIsEmpty = TextUtils.isEmpty(strA02);
        Set set = LLt.A0B;
        if (!zIsEmpty ? set.contains(strA02) : set.contains(strA022)) {
            i = 18;
            i2 = 4;
        } else {
            if (!(!TextUtils.isEmpty(strA02) ? "RECOVER_PIN".equalsIgnoreCase(strA02) : "RECOVER_PIN".equalsIgnoreCase(strA022))) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("not supported step by this screen", strA022, " second:", strA02));
            }
            i = 129;
            i2 = Integer.MAX_VALUE;
        }
        this.A00.A02.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i2)});
        this.A00.A02.setInputType(i);
        C48778Naq.A00(this.A00.A02, this, 35);
        int iA01 = AbstractC165627oS.A01(this.A01.A04() ? 1 : 0);
        C46910MVx c46910MVx6 = this.A00;
        C06D.A02(c46910MVx6);
        c46910MVx6.A01.setVisibility(iA01);
        this.A00.A07.setVisibility(iA01);
        ViewOnClickListenerC48815NbS.A01(this.A00.A01, this, 77);
        ViewOnClickListenerC48815NbS.A01(this.A00.A07, this, 78);
        LBf.A02(this, this.A01.A02, 35);
        LBf.A03(this, this.A01.A03, LBf.A00(this, 36), 55);
        LBf.A02(this, this.A01.A04, 37);
        C46910MVx c46910MVx7 = this.A00;
        C06D.A02(c46910MVx7);
        TextView textView = c46910MVx7.A06;
        LLt lLt3 = this.A01;
        if (lLt3.A05()) {
            i3 = lLt3.A01.getBoolean("AUTH_FLOW_UTIL_PIN_FORGOT_VISIBLE", true) ? 0 : 8;
        }
        textView.setVisibility(i3);
        ViewOnClickListenerC48815NbS.A01(this.A00.A06, this, 76);
        C46910MVx c46910MVx8 = this.A00;
        C06D.A02(c46910MVx8);
        c46910MVx8.A00.setVisibility(0);
        LLt lLt4 = this.A01;
        Bundle bundleRequireArguments2 = requireArguments();
        C45035LLd c45035LLd = new C45035LLd();
        c45035LLd.addSource(lLt4.A04, LBf.A00(c45035LLd, 42));
        if (lLt4.A04()) {
            C45046LLo c45046LLo = (C45046LLo) viewModelProviderA00.get(C45210LZu.class);
            FBPayLoggerData fBPayLoggerDataA00 = NHS.A00(bundleRequireArguments2);
            C24750yX.A0G(fBPayLoggerDataA00, 0);
            c45046LLo.A01 = fBPayLoggerDataA00;
            liveDataSwitchMap = Transformations.switchMap(lLt4.A05, new C50239OHz(c45046LLo, c45035LLd, 7));
            i4 = 43;
        } else {
            C45046LLo c45046LLo2 = (C45046LLo) viewModelProviderA00.get(C45211LZv.class);
            FBPayLoggerData fBPayLoggerDataA002 = NHS.A00(bundleRequireArguments2);
            C24750yX.A0G(fBPayLoggerDataA002, 0);
            c45046LLo2.A01 = fBPayLoggerDataA002;
            liveDataSwitchMap = Transformations.switchMap(lLt4.A05, new C50239OHz(c45046LLo2, c45035LLd, 8));
            i4 = 44;
        }
        c45035LLd.addSource(liveDataSwitchMap, LBf.A00(c45035LLd, i4));
        LBf.A02(this, c45035LLd, 38);
    }
}
