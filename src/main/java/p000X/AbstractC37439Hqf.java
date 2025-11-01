package p000X;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqf */
/* loaded from: classes8.dex */
public abstract class AbstractC37439Hqf extends Fragment {
    public static final LinearLayout.LayoutParams A03;
    public static final String __redex_internal_original_name = "DebugFragment";
    public int A00;
    public Toolbar A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new HZH(this, 33));

    static {
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        layoutParamsA0X.setMargins(4, 2, 4, 2);
        A03 = layoutParamsA0X;
    }

    private final LinearLayout A08(int i) {
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setLayoutParams(A03);
        linearLayout.setOrientation(0);
        if (i > 0) {
            Space space = new Space(requireContext());
            AbstractC36437HSs.A1J(space, (int) (i * AbstractC93744aC.A05(this).getDimension(2132344837)), -1);
            linearLayout.addView(space);
        }
        return linearLayout;
    }

    public static final LinearLayout A09(C41795Jni c41795Jni, AbstractC37439Hqf abstractC37439Hqf, int i) throws Resources.NotFoundException {
        int i2;
        LinearLayout linearLayout = new LinearLayout(abstractC37439Hqf.requireContext());
        ViewGroup.LayoutParams layoutParams = A03;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        int i3 = c41795Jni.A02;
        if (i3 > 0) {
            linearLayout.setTag(Integer.valueOf(i3));
        }
        LinearLayout linearLayoutA08 = abstractC37439Hqf.A08(i);
        String str = c41795Jni.A03;
        if (str.length() > 0) {
            TextView textView = new TextView(abstractC37439Hqf.requireContext());
            textView.setText(str);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            textView.setTextSize(AbstractC93744aC.A05(abstractC37439Hqf).getDimension(C01882._name_removed__res_0x7f190141));
            linearLayoutA08.addView(textView);
        }
        linearLayout.addView(linearLayoutA08);
        Iterator itA12 = AnonymousClass001.A12(c41795Jni.A05);
        while (true) {
            i2 = 0;
            if (!itA12.hasNext()) {
                break;
            }
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            String strA0i = AnonymousClass001.A0i(entryA13);
            LinearLayout linearLayoutA082 = abstractC37439Hqf.A08(i);
            TextView textView2 = new TextView(abstractC37439Hqf.requireContext());
            if (!C24750yX.areEqual(key, "NULL")) {
                strA0i = abstractC37439Hqf.getString(2132021325, key, strA0i);
                C24750yX.A0C(strA0i);
            }
            textView2.setText(strA0i);
            textView2.setLayoutParams(layoutParams);
            linearLayoutA082.addView(textView2);
            linearLayout.addView(linearLayoutA082);
        }
        List<C41795Jni> list = c41795Jni.A04;
        for (C41795Jni c41795Jni2 : list) {
            int i4 = i2 + 1;
            int i5 = i + 1;
            LinearLayout linearLayoutA083 = abstractC37439Hqf.A08(i5);
            linearLayoutA083.addView(A09(c41795Jni2, abstractC37439Hqf, i5));
            linearLayout.addView(linearLayoutA083);
            if (i2 < AbstractC22353AkE.A05(list, 1)) {
                View view = new View(abstractC37439Hqf.requireContext());
                AbstractC36437HSs.A1J(view, -1, 4);
                C18Q.A0L(abstractC37439Hqf.requireContext(), view, C01872._name_removed__res_0x7f180105);
                linearLayout.addView(view);
            }
            i2 = i4;
        }
        JRA jra = c41795Jni.A01;
        if (jra != null) {
            Button button = new Button(abstractC37439Hqf.requireContext());
            button.setText(jra.A00);
            K07.A01(button, jra, 105);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 1;
            int dimensionPixelSize = AbstractC93744aC.A05(abstractC37439Hqf).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
            layoutParams2.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            int iA0A = AbstractC36436HSr.A0A(AbstractC93744aC.A05(abstractC37439Hqf));
            button.setPadding(iA0A, iA0A, iA0A, iA0A);
            button.setLayoutParams(layoutParams2);
            AbstractC36439HSu.A0z(abstractC37439Hqf.requireContext(), button, R.color.black);
            int color = abstractC37439Hqf.requireContext().getColor(C01872._name_removed__res_0x7f18007e);
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            gradientDrawableA0c.setColor(color);
            gradientDrawableA0c.setCornerRadius(AbstractC93744aC.A05(abstractC37439Hqf).getDimension(2132344837));
            button.setBackground(gradientDrawableA0c);
            linearLayout.addView(button);
        }
        J5R j5r = c41795Jni.A00;
        if (j5r != null) {
            AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(abstractC37439Hqf.requireContext());
            autoCompleteTextView.setHint(j5r.A01);
            AbstractC36439HSu.A0z(abstractC37439Hqf.requireContext(), autoCompleteTextView, R.color.black);
            autoCompleteTextView.setAdapter(new ArrayAdapter(abstractC37439Hqf.requireContext(), R.layout.simple_dropdown_item_1line, j5r.A02));
            autoCompleteTextView.setOnFocusChangeListener(new HV2(autoCompleteTextView, 8));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            int dimensionPixelSize2 = AbstractC93744aC.A05(abstractC37439Hqf).getDimensionPixelSize(2132344837);
            layoutParams3.setMargins(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            autoCompleteTextView.setLayoutParams(layoutParams3);
            Button button2 = new Button(abstractC37439Hqf.requireContext());
            button2.setText(j5r.A00);
            K0A.A02(button2, j5r, autoCompleteTextView, 91);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 1;
            int dimensionPixelSize3 = AbstractC93744aC.A05(abstractC37439Hqf).getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
            layoutParams4.setMargins(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
            int iA0A2 = AbstractC36436HSr.A0A(AbstractC93744aC.A05(abstractC37439Hqf));
            button2.setPadding(iA0A2, iA0A2, iA0A2, iA0A2);
            button2.setLayoutParams(layoutParams4);
            AbstractC36439HSu.A0z(abstractC37439Hqf.requireContext(), button2, R.color.black);
            int color2 = abstractC37439Hqf.requireContext().getColor(C01872._name_removed__res_0x7f18007e);
            GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
            gradientDrawableA0c2.setColor(color2);
            gradientDrawableA0c2.setCornerRadius(AbstractC93744aC.A05(abstractC37439Hqf).getDimension(2132344837));
            button2.setBackground(gradientDrawableA0c2);
            linearLayout.addView(autoCompleteTextView);
            linearLayout.addView(button2);
        }
        return linearLayout;
    }

    public static C41795Jni A0A(J5R j5r, JRA jra) {
        return new C41795Jni("", new ArrayList(), new LinkedHashMap(), j5r, jra, 0);
    }

    public String A0B() {
        return this instanceof Kq7 ? "3P OAuth Debug Tool" : "XEPF Unified Launcher Debug Tool";
    }

    @NeverInline
    public final void A0C(String str) {
        C24750yX.A0G(str, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC43038KVm(str, this));
        }
    }

    public final void A0D(List list) throws Resources.NotFoundException {
        C0K4 c0k4 = this.A02;
        ((ViewGroup) C18N.A0q(c0k4)).removeAllViews();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewGroup) C18N.A0q(c0k4)).addView(A09((C41795Jni) it.next(), this, 0));
        }
    }

    @NeverInline
    public final void A0E(C41795Jni c41795Jni) {
        C24750yX.A0G(c41795Jni, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new RunnableC43037KVl(c41795Jni, this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1938440928);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0183, viewGroup, false);
        C24750yX.A0F(viewInflate);
        C24750yX.A0G(viewInflate, 0);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b1731);
        this.A01 = toolbar;
        if (toolbar != null) {
            toolbar.A0S(A0B());
        }
        try {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            C24750yX.A0K(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            Toolbar toolbar2 = this.A01;
            HZ0 hz0 = (HZ0) ((AppCompatActivity) fragmentActivityRequireActivity).A2e();
            Object obj = hz0.A0l;
            if (obj instanceof Activity) {
                HZ0.A0A(hz0);
                JB6 jb6 = hz0.A0E;
                if (jb6 instanceof C37355Hod) {
                    throw AnonymousClass001.A0P("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                }
                hz0.A07 = null;
                if (jb6 != null && (jb6 instanceof C37354Hoc)) {
                    C37354Hoc c37354Hoc = (C37354Hoc) jb6;
                    ((K27) c37354Hoc.A02).A09.removeCallbacks(c37354Hoc.A04);
                }
                hz0.A0E = null;
                if (toolbar2 != null) {
                    CharSequence title = ((Activity) obj).getTitle();
                    HZa hZa = hz0.A0F;
                    C37354Hoc c37354Hoc2 = new C37354Hoc();
                    c37354Hoc2.A05 = AnonymousClass001.A0t();
                    c37354Hoc2.A04 = new KQK(c37354Hoc2);
                    K2A k2a = new K2A(c37354Hoc2, 0);
                    c37354Hoc2.A03 = k2a;
                    K27 k27 = new K27(toolbar2, false);
                    c37354Hoc2.A02 = k27;
                    C06D.A02(hZa);
                    c37354Hoc2.A00 = hZa;
                    k27.A07 = hZa;
                    toolbar2.A0K = k2a;
                    k27.D6r(title);
                    C42283K1o c42283K1o = new C42283K1o(c37354Hoc2);
                    c37354Hoc2.A01 = c42283K1o;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    hz0.A0E = c37354Hoc2;
                    hz0.A0F.A00 = c42283K1o;
                    if (!toolbar2.A0P) {
                        toolbar2.A0P = true;
                        toolbar2.A0I();
                    }
                } else {
                    hz0.A0F.A00 = null;
                }
                hz0.A0J();
            }
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            C24750yX.A0K(fragmentActivityRequireActivity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            HZ0 hz02 = (HZ0) ((AppCompatActivity) fragmentActivityRequireActivity2).A2e();
            HZ0.A0A(hz02);
            JB6 jb62 = hz02.A0E;
            if (jb62 != null) {
                if (jb62 instanceof C37355Hod) {
                    jb62.A05(AbstractC36437HSs.A03(1), 4);
                } else {
                    jb62.A05(4, 4);
                }
            }
            Toolbar toolbar3 = this.A01;
            if (toolbar3 != null) {
                K07.A02(toolbar3, this, 106);
            }
        } catch (Exception e) {
            Log.e("DebugFragment", "Failed to set up toolbar, window probably has an action bar already", e);
            Toolbar toolbar4 = this.A01;
            if (toolbar4 != null) {
                toolbar4.setVisibility(4);
            }
        }
        C0DX.A08(-1381572101, iA02);
        return viewInflate;
    }
}
