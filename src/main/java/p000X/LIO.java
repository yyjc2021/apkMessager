package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.EditTextPreference;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class LIO extends EditTextPreference {
    public int A00;
    public C0M4 A01;
    public C28051Cd A02;
    public C46986MZh A03;
    public FbImageButton A04;
    public boolean A05;
    public boolean A06;
    public int A07;

    public LIO(Context context) {
        super(context);
        this.A01 = AbstractC93744aC.A0F();
        this.A03 = ((HTL) AbstractC93744aC.A0a(391)).A1D(this);
        this.A07 = context.getResources().getDimensionPixelSize(2132344832);
        setDialogLayoutResource(C01932._name_removed__res_0x7f1e0663);
        this.A00 = 4;
        this.A06 = true;
        FbImageButton fbImageButton = new FbImageButton(getContext());
        this.A04 = fbImageButton;
        fbImageButton.setImageResource(C01903.fb_ic_cross_16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        this.A04.setLayoutParams(layoutParams);
        ViewOnClickListenerC48815NbS.A01(this.A04, this, 65);
        this.A04.setVisibility(8);
        C48778Naq.A00(getEditText(), this, 33);
    }

    public void A00(ViewGroup viewGroup, String str) {
        FbButton fbButton = new FbButton(getEditText().getContext(), null, R.attr._name_removed__res_0x7f040143);
        fbButton.setText(str);
        fbButton.setGravity(1);
        fbButton.setOnClickListener(new ViewOnClickListenerC48798NbB(str, this, 5));
        LinearLayout.LayoutParams layoutParamsA0X = AbstractC36438HSt.A0X();
        int i = this.A07;
        layoutParamsA0X.setMargins(0, i, 0, i);
        viewGroup.addView(fbButton, layoutParamsA0X);
    }

    public void A01(C28051Cd c28051Cd) {
        setKey(c28051Cd.A01());
        this.A02 = C18N.A0S(c28051Cd, "history");
    }

    public void A02(String str) {
        String strA00 = this.A03.A00("");
        if (TextUtils.isEmpty(strA00)) {
            strA00 = str;
        }
        setSummary(strA00);
        setOnPreferenceChangeListener(new C48762NaX(this, str));
    }

    @Override // android.preference.Preference
    public String getPersistedString(String str) {
        return this.A03.A00(str);
    }

    @Override // android.preference.Preference
    public SharedPreferences getSharedPreferences() {
        return this.A03.A02;
    }

    @Override // android.preference.EditTextPreference
    public void onAddEditTextToDialogView(View view, EditText editText) {
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b0753);
        if (viewGroup != null) {
            viewGroup.addView(editText, -1, -2);
        } else {
            super.onAddEditTextToDialogView(view, editText);
        }
    }

    @Override // android.preference.EditTextPreference, android.preference.DialogPreference
    public void onBindDialogView(View view) {
        ViewGroup viewGroup;
        FbImageButton fbImageButton;
        ViewParent parent;
        super.onBindDialogView(view);
        if (view != null && this.A05 && (viewGroup = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b0753)) != null && (parent = (fbImageButton = this.A04).getParent()) != viewGroup) {
            if (parent != null) {
                ((ViewGroup) parent).removeView(fbImageButton);
            }
            viewGroup.addView(fbImageButton);
        }
        if (this.A06) {
            AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b0de4).setText(2132023565);
        }
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id._name_removed__res_0x7f0b09e9);
        if (viewGroup2 != null) {
            Iterator it = (this.A02 == null ? AnonymousClass001.A0t() : AbstractC29301Ir.A03(C18N.A0Q(this.A01).BGI(this.A02, "").split("[,]"))).iterator();
            while (it.hasNext()) {
                A00(viewGroup2, AnonymousClass001.A0h(it));
            }
        }
    }

    @Override // android.preference.Preference
    public boolean persistString(String str) {
        ArrayList arrayListA0t = this.A02 == null ? AnonymousClass001.A0t() : AbstractC29301Ir.A03(C18N.A0Q(this.A01).BGI(this.A02, "").split("[,]"));
        arrayListA0t.add(0, str);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22359AkK.A1T(it.next(), arrayListA0t2);
        }
        int size = arrayListA0t2.size();
        int i = this.A00;
        Collection collectionSubList = arrayListA0t2;
        if (size > i) {
            collectionSubList = arrayListA0t2.subList(0, i);
        }
        if (this.A02 != null) {
            C48c c48cA0V = C18P.A0V(this.A01);
            c48cA0V.CkF(this.A02, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, collectionSubList));
            c48cA0V.commit();
        }
        return this.A03.A02(str);
    }
}
