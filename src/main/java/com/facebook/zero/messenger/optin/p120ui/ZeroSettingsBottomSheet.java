package com.facebook.zero.messenger.optin.p120ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC26051CPu;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41985JtG;
import p000X.AnonymousClass000;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C40844JUw;
import p000X.ECF;
import p000X.K07;
import p000X.ViewOnClickListenerC42235Jzs;

/* loaded from: classes8.dex */
public final class ZeroSettingsBottomSheet extends BaseMigBottomSheetDialogFragment {
    public static final C40844JUw A07 = new C40844JUw();
    public int A00;
    public String A01;
    public String A03;
    public final C273418w A04 = C273318u.A00(115150);
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = AbstractC165607oQ.A0L();
    public String A02 = "";

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public View A1R() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("layout_inflater") : null;
        C24750yX.A0K(systemService, AnonymousClass000.A00(141));
        View viewInflate = ((LayoutInflater) systemService).inflate(C01932._name_removed__res_0x7f1e0833, (ViewGroup) null);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(75);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(643678612);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A01 = bundle.getString("ARG_CARRIER_NAME");
        this.A03 = bundle.getString("ARG_OPTOUT_FLOW");
        this.A02 = bundle.getString("ARG_FEATURE_KEY");
        this.A00 = bundle.getInt("ARG_INSTANCE_KEY");
        C0DX.A08(-2043117656, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A01;
        if (str != null) {
            bundle.putString("ARG_CARRIER_NAME", str);
        }
        String str2 = this.A03;
        if (str2 != null) {
            bundle.putString("ARG_OPTOUT_FLOW", str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String strA0q;
        int i;
        TextView textViewA0D;
        String str;
        int i2;
        FragmentActivity activity;
        FragmentActivity activity2;
        String str2;
        String strA0q2;
        int i3;
        String str3;
        TextView textViewA0D2;
        String str4;
        int i4;
        TextView textViewA0D3;
        FragmentActivity activity3;
        String str5;
        String string;
        int i5;
        Context context;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TextView textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e2);
        C0M4 c0m4 = this.A05.A00;
        AbstractC22355AkG.A16(textViewA0D4, AbstractC22354AkF.A0i(c0m4));
        String str6 = this.A03;
        if (C24750yX.areEqual(str6, "OPT_OUT_MESSENGER")) {
            i = 2132032944;
        } else {
            if (!C24750yX.areEqual(str6, "OPT_OUT_TOS")) {
                strA0q = "";
                textViewA0D4.setText(strA0q);
                textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e4);
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a05);
                if (textViewA0D != null) {
                    AbstractC36439HSu.A1F(textViewA0D, c0m4);
                }
                str = this.A03;
                if (C24750yX.areEqual(str, "OPT_OUT_MESSENGER")) {
                    if (C24750yX.areEqual(str, "OPT_OUT_TOS")) {
                        if (textViewA0D != null) {
                            textViewA0D.setText(AbstractC22356AkH.A0q(this, this.A01, 2132032950));
                        }
                        i2 = C01903.star_cross;
                    }
                    activity = getActivity();
                    if (activity != null) {
                        C24750yX.A0F(appCompatImageView);
                        AbstractC41985JtG.A02(appCompatImageView, activity);
                    }
                    TextView textViewA0D5 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e5);
                    AbstractC36439HSu.A1F(textViewA0D5, c0m4);
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a06);
                    activity2 = getActivity();
                    if (activity2 != null) {
                        C24750yX.A0F(appCompatImageView2);
                        AbstractC41985JtG.A02(appCompatImageView2, activity2);
                    }
                    str2 = this.A03;
                    if (C24750yX.areEqual(str2, "OPT_OUT_MESSENGER")) {
                        i3 = 2132032946;
                    } else {
                        if (!C24750yX.areEqual(str2, "OPT_OUT_TOS")) {
                            strA0q2 = "";
                            textViewA0D5.setText(strA0q2);
                            View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b18e1);
                            TextView textViewA0D6 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e6);
                            AbstractC36439HSu.A1F(textViewA0D6, c0m4);
                            AppCompatImageView appCompatImageView3 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a07);
                            str3 = this.A03;
                            if (!C24750yX.areEqual(str3, "OPT_OUT_MESSENGER")) {
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(0);
                                }
                                textViewA0D6.setVisibility(0);
                                textViewA0D6.setText(AbstractC22356AkH.A0q(this, this.A01, 2132032947));
                                textViewA0D6.setGravity(8388611);
                                FragmentActivity activity4 = getActivity();
                                if (activity4 != null) {
                                    C24750yX.A0F(appCompatImageView3);
                                    AbstractC41985JtG.A02(appCompatImageView3, activity4);
                                }
                            } else if (C24750yX.areEqual(str3, "OPT_OUT_TOS")) {
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(4);
                                }
                                textViewA0D6.setVisibility(4);
                            }
                            textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b129e);
                            AbstractC36439HSu.A1F(textViewA0D2, c0m4);
                            str4 = this.A03;
                            i4 = 4;
                            if (!C24750yX.areEqual(str4, "OPT_OUT_MESSENGER") && C24750yX.areEqual(str4, "OPT_OUT_TOS")) {
                                i4 = 0;
                            }
                            textViewA0D2.setVisibility(i4);
                            if (textViewA0D2.getVisibility() == 0 && (context = getContext()) != null) {
                                AbstractC41985JtG.A01(context, textViewA0D2, AbstractC22354AkF.A0i(c0m4));
                            }
                            textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d2);
                            activity3 = getActivity();
                            if (activity3 == null) {
                                if (textViewA0D3 != null) {
                                    boolean zA04 = AbstractC41985JtG.A04(activity3);
                                    int i6 = C01903.button_primary_normal;
                                    if (zA04) {
                                        i6 = C01903.button_primary_normal_dark;
                                    }
                                    textViewA0D3.setBackground(activity3.getDrawable(i6));
                                    str5 = this.A03;
                                    if (!C24750yX.areEqual(str5, "OPT_OUT_MESSENGER")) {
                                        i5 = 2132032923;
                                    } else if (C24750yX.areEqual(str5, "OPT_OUT_TOS")) {
                                        i5 = 2132032922;
                                    } else {
                                        string = "";
                                        textViewA0D3.setText(string);
                                    }
                                    string = getString(i5);
                                    textViewA0D3.setText(string);
                                }
                            } else if (textViewA0D3 != null) {
                                str5 = this.A03;
                                if (!C24750yX.areEqual(str5, "OPT_OUT_MESSENGER")) {
                                }
                                string = getString(i5);
                                textViewA0D3.setText(string);
                            }
                            String str7 = !C24750yX.areEqual(this.A03, "OPT_OUT_MESSENGER") ? "messenger" : "fos_tos";
                            if (textViewA0D3 != null) {
                                textViewA0D3.setOnClickListener(new ViewOnClickListenerC42235Jzs(str7, this, 4));
                            }
                            TextView textViewA0D7 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d3);
                            textViewA0D7.setTextColor(AbstractC22354AkF.A0i(c0m4).B7L());
                            K07.A01(textViewA0D7, this, 76);
                        }
                        i3 = 2132032951;
                    }
                    strA0q2 = AbstractC22356AkH.A0q(this, this.A01, i3);
                    textViewA0D5.setText(strA0q2);
                    View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b18e1);
                    TextView textViewA0D62 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e6);
                    AbstractC36439HSu.A1F(textViewA0D62, c0m4);
                    AppCompatImageView appCompatImageView32 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a07);
                    str3 = this.A03;
                    if (!C24750yX.areEqual(str3, "OPT_OUT_MESSENGER")) {
                    }
                    textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b129e);
                    AbstractC36439HSu.A1F(textViewA0D2, c0m4);
                    str4 = this.A03;
                    i4 = 4;
                    if (!C24750yX.areEqual(str4, "OPT_OUT_MESSENGER")) {
                        i4 = 0;
                    }
                    textViewA0D2.setVisibility(i4);
                    if (textViewA0D2.getVisibility() == 0) {
                        AbstractC41985JtG.A01(context, textViewA0D2, AbstractC22354AkF.A0i(c0m4));
                    }
                    textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d2);
                    activity3 = getActivity();
                    if (activity3 == null) {
                    }
                    if (!C24750yX.areEqual(this.A03, "OPT_OUT_MESSENGER")) {
                    }
                    if (textViewA0D3 != null) {
                    }
                    TextView textViewA0D72 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d3);
                    textViewA0D72.setTextColor(AbstractC22354AkF.A0i(c0m4).B7L());
                    K07.A01(textViewA0D72, this, 76);
                }
                if (textViewA0D != null) {
                    textViewA0D.setText(AbstractC22356AkH.A0q(this, this.A01, 2132032945));
                }
                i2 = C01903.bar_chart;
                appCompatImageView.setImageResource(i2);
                activity = getActivity();
                if (activity != null) {
                }
                TextView textViewA0D52 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e5);
                AbstractC36439HSu.A1F(textViewA0D52, c0m4);
                AppCompatImageView appCompatImageView22 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a06);
                activity2 = getActivity();
                if (activity2 != null) {
                }
                str2 = this.A03;
                if (C24750yX.areEqual(str2, "OPT_OUT_MESSENGER")) {
                }
                strA0q2 = AbstractC22356AkH.A0q(this, this.A01, i3);
                textViewA0D52.setText(strA0q2);
                View viewFindViewById22 = view.findViewById(R.id._name_removed__res_0x7f0b18e1);
                TextView textViewA0D622 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e6);
                AbstractC36439HSu.A1F(textViewA0D622, c0m4);
                AppCompatImageView appCompatImageView322 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a07);
                str3 = this.A03;
                if (!C24750yX.areEqual(str3, "OPT_OUT_MESSENGER")) {
                }
                textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b129e);
                AbstractC36439HSu.A1F(textViewA0D2, c0m4);
                str4 = this.A03;
                i4 = 4;
                if (!C24750yX.areEqual(str4, "OPT_OUT_MESSENGER")) {
                }
                textViewA0D2.setVisibility(i4);
                if (textViewA0D2.getVisibility() == 0) {
                }
                textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d2);
                activity3 = getActivity();
                if (activity3 == null) {
                }
                if (!C24750yX.areEqual(this.A03, "OPT_OUT_MESSENGER")) {
                }
                if (textViewA0D3 != null) {
                }
                TextView textViewA0D722 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d3);
                textViewA0D722.setTextColor(AbstractC22354AkF.A0i(c0m4).B7L());
                K07.A01(textViewA0D722, this, 76);
            }
            i = 2132032949;
        }
        strA0q = AbstractC22356AkH.A0q(this, this.A01, i);
        textViewA0D4.setText(strA0q);
        textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e4);
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a05);
        if (textViewA0D != null) {
        }
        str = this.A03;
        if (C24750yX.areEqual(str, "OPT_OUT_MESSENGER")) {
        }
        appCompatImageView4.setImageResource(i2);
        activity = getActivity();
        if (activity != null) {
        }
        TextView textViewA0D522 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e5);
        AbstractC36439HSu.A1F(textViewA0D522, c0m4);
        AppCompatImageView appCompatImageView222 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a06);
        activity2 = getActivity();
        if (activity2 != null) {
        }
        str2 = this.A03;
        if (C24750yX.areEqual(str2, "OPT_OUT_MESSENGER")) {
        }
        strA0q2 = AbstractC22356AkH.A0q(this, this.A01, i3);
        textViewA0D522.setText(strA0q2);
        View viewFindViewById222 = view.findViewById(R.id._name_removed__res_0x7f0b18e1);
        TextView textViewA0D6222 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18e6);
        AbstractC36439HSu.A1F(textViewA0D6222, c0m4);
        AppCompatImageView appCompatImageView3222 = (AppCompatImageView) view.findViewById(R.id._name_removed__res_0x7f0b0a07);
        str3 = this.A03;
        if (!C24750yX.areEqual(str3, "OPT_OUT_MESSENGER")) {
        }
        textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b129e);
        AbstractC36439HSu.A1F(textViewA0D2, c0m4);
        str4 = this.A03;
        i4 = 4;
        if (!C24750yX.areEqual(str4, "OPT_OUT_MESSENGER")) {
        }
        textViewA0D2.setVisibility(i4);
        if (textViewA0D2.getVisibility() == 0) {
        }
        textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d2);
        activity3 = getActivity();
        if (activity3 == null) {
        }
        if (!C24750yX.areEqual(this.A03, "OPT_OUT_MESSENGER")) {
        }
        if (textViewA0D3 != null) {
        }
        TextView textViewA0D7222 = ECF.A0D(view, R.id._name_removed__res_0x7f0b18d3);
        textViewA0D7222.setTextColor(AbstractC22354AkF.A0i(c0m4).B7L());
        K07.A01(textViewA0D7222, this, 76);
    }
}
