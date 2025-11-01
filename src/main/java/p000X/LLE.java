package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.orca.R;
import com.facebookpay.logging.FBPayLoggerData;
import java.io.IOException;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class LLE extends Fragment {
    public static final String __redex_internal_original_name = "SettingsFragment";
    public M79 A00;
    public C45047LLp A01;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(-1289893173);
        super.onCreate(bundle);
        this.A00 = (M79) C95914eP.A09().A03(getActivity(), M79.class);
        C45047LLp c45047LLp = (C45047LLp) N3L.A00(this).get(C45047LLp.class);
        this.A01 = c45047LLp;
        Bundle bundleRequireArguments = requireArguments();
        c45047LLp.A00 = bundleRequireArguments;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("PAYMENT_TYPE", C45047LLp.A00(c45047LLp));
        bundleA0G.putParcelable("logger_data", bundleRequireArguments.getParcelable("logger_data"));
        N3L n3lA09 = C95914eP.A09();
        String string = bundleA0G.getString("PAYMENT_TYPE");
        FBPayLoggerData fBPayLoggerData = (FBPayLoggerData) bundleA0G.getParcelable("logger_data");
        if (!TextUtils.isEmpty(string) && fBPayLoggerData != null) {
            MXW mxw = n3lA09.A03;
            C06D.A02(string);
            mxw.A00(null, fBPayLoggerData, string);
        }
        N2K n2k = n3lA09.A07;
        n2k.A01();
        M7G m7g = n2k.A02.A01.A02;
        NKp.A02(m7g.A03.A00, m7g);
        C0DX.A08(-66663034, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1165451118);
        M79 m79 = this.A00;
        OV8 ov8 = m79.A01;
        View viewA0C = ECF.A0C(((C49852O1e) ov8).A00, viewGroup, m79.A00);
        C24750yX.A0C(viewA0C);
        C0DX.A08(1154918035, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        TextView textViewA0B = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1459);
        textViewA0B.setText(getString(2132022694));
        if (textViewA0B.getVisibility() == 0 && requireArguments().getBoolean("should_hide_title")) {
            textViewA0B.setVisibility(8);
        }
        C45047LLp c45047LLp = this.A01;
        TextView textViewA0B2 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1458);
        textViewA0B2.setText(2132022655);
        InterfaceC90164Io interfaceC90164IoA00 = NOo.A00();
        C1DO c1do = C1DO.A0A;
        if (C18N.A1V(c1do, interfaceC90164IoA00, 36321572054648525L)) {
            textViewA0B2.setText(AbstractC44814L6t.A0n(c1do, NOo.A00(), 36884522008118802L));
        }
        TextView textViewA0B3 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1192);
        if (C18N.A1V(c1do, NOo.A00(), 36321572054648525L)) {
            textViewA0B3.setText(AbstractC44814L6t.A0n(c1do, NOo.A00(), 36884522008184339L));
        } else {
            textViewA0B3.setText(2132022654);
        }
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b118f);
        LiveData liveData = c45047LLp.A01;
        LBf.A03(this, liveData, new C48897Nct(viewFindViewById, this, 11), 57);
        CompoundButton compoundButton = (CompoundButton) view.requireViewById(R.id._name_removed__res_0x7f0b1457);
        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b1456);
        LiveData liveDataA00 = C50238OHy.A00(liveData, this, 13);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(this, compoundButton, 48);
        AbstractC36437HSs.A1K(compoundButton, this, 9);
        liveDataA00.observe(this, new C48884Ncg(3, new C48845Nbx(viewOnClickListenerC48816NbT, compoundButton, liveDataA00, this), compoundButton, this));
        ViewOnClickListenerC48816NbT.A00(viewFindViewById2, this, viewOnClickListenerC48816NbT, 47);
        C45047LLp c45047LLp2 = this.A01;
        View viewFindViewById3 = view.findViewById(R.id._name_removed__res_0x7f0b1452);
        CompoundButton compoundButton2 = (CompoundButton) view.requireViewById(R.id._name_removed__res_0x7f0b1453);
        TextView textViewA0B4 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b1454);
        textViewA0B4.setText(2132022652);
        TextView textViewA0B5 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b022b);
        boolean zA1X = C18N.A1X(NOo.A00(), 36324728855680851L);
        boolean zA02 = NOo.A02();
        if (zA1X) {
            i = 2132022651;
            if (zA02) {
                i = 2132026870;
            }
        } else {
            i = 2132022650;
            if (zA02) {
                i = 2132026869;
            }
        }
        M79 m79 = this.A00;
        TypedValue typedValue = new TypedValue();
        int i2 = m79.A01.getContext().getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040a9f, typedValue, true) ? typedValue.resourceId : 0;
        Context context = m79.A01.getContext();
        textViewA0B5.setText(AbstractC22356AkH.A0q(this, i2 != 0 ? ECG.A0v(context, i2) : context.getResources().getString(2132026868), i));
        LiveData liveData2 = c45047LLp2.A06.A01;
        liveData2.observe(this, new C48888Nck(2, viewFindViewById3, textViewA0B4, this, compoundButton2, textViewA0B5));
        c45047LLp2.A01.observe(this, new C48897Nct(view.findViewById(R.id._name_removed__res_0x7f0b022a), this, 12));
        View viewFindViewById4 = view.findViewById(R.id._name_removed__res_0x7f0b1452);
        LiveData liveDataA002 = C50238OHy.A00(liveData2, this, 12);
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT2 = new ViewOnClickListenerC48816NbT(this, compoundButton2, 46);
        AbstractC36437HSs.A1K(compoundButton2, this, 9);
        liveDataA002.observe(this, new C48884Ncg(3, new C48845Nbx(viewOnClickListenerC48816NbT2, compoundButton2, liveDataA002, this), compoundButton2, this));
        ViewOnClickListenerC48816NbT.A00(viewFindViewById4, this, viewOnClickListenerC48816NbT2, 47);
        C45047LLp c45047LLp3 = this.A01;
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b0433);
        LBf.A03(this, c45047LLp3.A01, new C48886Nci(6, view.findViewById(R.id._name_removed__res_0x7f0b0431), view.findViewById(R.id._name_removed__res_0x7f0b0432), viewRequireViewById, this), 57);
        ViewOnClickListenerC48815NbS.A01(viewRequireViewById, this, 79);
        C95914eP.A09().A04.Beu("fbpay_security_page_display", NHS.A02(requireArguments()));
        View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b122a);
        LBf.A03(this, this.A01.A04, LBf.A00(this, 49), 55);
        LBf.A03(this, this.A01.A06.A04, LBf.A00(this, 50), 55);
        this.A01.A02.observe(this, new C48897Nct(viewRequireViewById2, this, 10));
        LBf.A03(this, this.A01.A05, LBf.A00(this, 51), 55);
        Bundle bundleRequireArguments = requireArguments();
        if (bundle == null && bundleRequireArguments.getBoolean("should_log_view_load_success")) {
            LinkedHashMap linkedHashMapA04 = AbstractC104534v3.A04(NHS.A00(bundleRequireArguments));
            linkedHashMapA04.put("view_name", "security_settings");
            C95914eP.A07().A00().Beu("client_load_view_success", linkedHashMapA04);
        }
    }
}
