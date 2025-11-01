package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.logging.LoggingContext;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LLC extends C09Z implements InterfaceC50543OXt, OV6 {
    public static final String __redex_internal_original_name = "AuthContainerFragment";
    public View A00;
    public OXA A01;
    public OV7 A02;
    public C45044LLm A03;
    public InterfaceC50543OXt A04;

    @Override // p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setOnKeyListener(new DialogInterfaceOnKeyListenerC42108Jvb(this, 3));
        return dialogA0y;
    }

    @Override // p000X.OV6
    public void AUg(Bundle bundle, C48643NDz c48643NDz, Throwable th) {
        OXA oxa = this.A01;
        if (oxa != null) {
            if (th == null) {
                MT7 mt7 = new MT7();
                if (bundle == null) {
                    bundle = Bundle.EMPTY;
                }
                mt7.A00 = bundle;
                mt7.A01 = c48643NDz;
                mt7.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                oxa.BqV(mt7);
            } else {
                oxa.BqU(th);
            }
        }
        A10();
    }

    @Override // p000X.InterfaceC50543OXt
    public C48643NDz Avb() {
        return this.A04.Avb();
    }

    @Override // p000X.InterfaceC50543OXt
    public void C6M(Bundle bundle, C48643NDz c48643NDz) {
        this.A04.C6M(bundle, c48643NDz);
    }

    @Override // p000X.InterfaceC50543OXt
    public void C6N(Throwable th) {
        this.A04.C6N(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        O1V o1v;
        String str;
        Bundle bundle2;
        String str2;
        O1V o1v2;
        String strA00;
        int iA02 = C0DX.A02(-250985190);
        super.onCreate(bundle);
        A0q(2, C01942._name_removed__res_0x7f1f0118);
        ViewModelProvider viewModelProviderA00 = N3L.A00(this);
        this.A03 = (C45044LLm) viewModelProviderA00.get(C45044LLm.class);
        LLs lLs = (LLs) viewModelProviderA00.get(LLs.class);
        String strA002 = AbstractC48731NOc.A00(requireArguments());
        C45044LLm c45044LLm = this.A03;
        Bundle bundleRequireArguments = requireArguments();
        if ("PIN".equalsIgnoreCase(strA002) || "BIO_OR_PIN".equalsIgnoreCase(strA002)) {
            O1V o1v3 = new O1V();
            o1v3.A02 = c45044LLm;
            o1v3.A01 = lLs;
            Bundle bundle3 = new Bundle(bundleRequireArguments);
            o1v3.A00 = bundle3;
            if (!O1V.A04.contains(AbstractC48731NOc.A01(bundle3, 1))) {
                NPO.A04(c45044LLm.A03.A01(), LBf.A00(o1v3, 23));
            } else {
                bundle3.putBoolean("AUTH_FLOW_UTIL_PIN_FORGOT_VISIBLE", false);
                MPZ mpz = new MPZ();
                mpz.A00 = "ACTIVE";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                O1V.A00(o1v3, mpz);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o1v = o1v3;
        } else if ("CSC".equalsIgnoreCase(strA002) || "PAYPAL_ACCESS_TOKEN".equalsIgnoreCase(strA002)) {
            O1U o1u = new O1U();
            o1u.A01 = c45044LLm;
            o1u.A00 = bundleRequireArguments;
            if (!AbstractC48731NOc.A05("PAYPAL_ACCESS_TOKEN", bundleRequireArguments)) {
                str = AbstractC48731NOc.A05("CSC", bundleRequireArguments) ? "VERIFY_CVV" : "VERIFY_PAYPAL";
                ND8.A00(o1u.A01.A00, new C82663sU("PIN_RESET_BY_CVV_PAYPAL", new Bundle(o1u.A00)));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                o1v = o1u;
            }
            AbstractC48731NOc.A04(str, bundleRequireArguments);
            ND8.A00(o1u.A01.A00, new C82663sU("PIN_RESET_BY_CVV_PAYPAL", new Bundle(o1u.A00)));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o1v = o1u;
        } else {
            if ("THREE_DS".equalsIgnoreCase(strA002)) {
                O1S o1s = new O1S();
                o1s.A00 = c45044LLm;
                LoggingContext loggingContext = (LoggingContext) bundleRequireArguments.getParcelable("logging_context");
                if (loggingContext != null) {
                    strA00 = loggingContext.A02;
                } else {
                    strA00 = NHS.A00(bundleRequireArguments).A00();
                    C06D.A02(strA00);
                }
                LoggingContext loggingContext2 = (LoggingContext) bundleRequireArguments.getParcelable("logging_context");
                String strValueOf = loggingContext2 != null ? String.valueOf(loggingContext2.A00) : NHS.A00(bundleRequireArguments).A04;
                String str3 = C1CL.A00(C95914eP.A00().A01).mUserId;
                C24750yX.A0C(str3);
                C95914eP.A00();
                String strA0h = AbstractC44810L6p.A0h(bundleRequireArguments, "THREE_DS_URL");
                String strA0h2 = AbstractC44810L6p.A0h(bundleRequireArguments, "NONCE");
                String strA12 = AbstractC10760Rg.A12("{'user_id':'", str3, "','universe':'", "facebook", "'}");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("nonce=");
                sbA0k.append(strA0h2);
                sbA0k.append("&return_method=");
                sbA0k.append("app_url");
                sbA0k.append("&app_url=");
                sbA0k.append(Base64.encodeToString("https://www.ecpthreeds.com".getBytes(), 2).replaceAll(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, ""));
                sbA0k.append("&session_id=");
                sbA0k.append(strA00);
                sbA0k.append("&payment_type=");
                sbA0k.append("ecp");
                sbA0k.append("&context=");
                sbA0k.append(Base64.encodeToString(strA12.getBytes(), 2).replaceAll(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, ""));
                if (!TextUtils.isEmpty(strValueOf)) {
                    sbA0k.append("&product_id=");
                    sbA0k.append(strValueOf);
                }
                String string = sbA0k.toString();
                if (!TextUtils.isEmpty(string)) {
                    strA0h = AbstractC10760Rg.A0k(strA0h, "?", string);
                }
                bundleRequireArguments.putString("WEB_VIEW_URL", strA0h);
                bundleRequireArguments.putStringArray("WEB_VIEW_ALLOWED_INTERCEPT_URLS", new String[]{"https://www.ecpthreeds.com"});
                bundle2 = new Bundle(bundleRequireArguments);
                str2 = "AUTH_THREE_DS";
                o1v2 = o1s;
            } else {
                if (!"SDC".equalsIgnoreCase(strA002)) {
                    throw AbstractC10760Rg.A04("Not yet Impl! : ", strA002);
                }
                O1T o1t = new O1T();
                o1t.A00 = c45044LLm;
                bundle2 = new Bundle(bundleRequireArguments);
                str2 = "AUTH_USUP";
                o1v2 = o1t;
            }
            ND8.A00(c45044LLm.A00, new C82663sU(str2, bundle2));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            o1v = o1v2;
        }
        this.A04 = o1v;
        LBf.A03(this, this.A03.A02, LBf.A00(this, 24), 55);
        LBf.A03(this, this.A03.A01, LBf.A00(this, 25), 55);
        LBf.A03(this, lLs.A04, LBf.A00(this, 26), 55);
        C0DX.A08(1317670437, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1205870356);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0090);
        C0DX.A08(1036948479, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b122a);
        this.A00 = viewRequireViewById;
        viewRequireViewById.setVisibility(8);
        LBf.A03(this, this.A03.A00, LBf.A00(this, 27), 55);
    }
}
