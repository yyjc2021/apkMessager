package p000X;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.SingleDateSelector;
import com.google.android.material.textfield.TextInputLayout;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: X.Imj */
/* loaded from: classes8.dex */
public final class C39311Imj extends AbstractC37435Hqb {
    public static final String __redex_internal_original_name = "MaterialTextInputPicker";
    public int A00;
    public CalendarConstraints A01;
    public DateSelector A02;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1169167578);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = this.mArguments;
        }
        this.A00 = bundle.getInt("THEME_RES_ID_KEY");
        this.A02 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.A01 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        C0DX.A08(718966735, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int iA02 = C0DX.A02(-925414375);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.A00));
        DateSelector dateSelector = this.A02;
        CalendarConstraints calendarConstraints = this.A01;
        C39310Imi c39310Imi = new C39310Imi(this);
        SingleDateSelector singleDateSelector = (SingleDateSelector) dateSelector;
        View viewInflate = layoutInflaterCloneInContext.inflate(C01932._name_removed__res_0x7f1e0511, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f14);
        EditText editText = textInputLayout.A0V;
        String lowerCase = Build.MANUFACTURER.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals("lge") || lowerCase.equals(AnonymousClass000.A00(262))) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatA0k = AbstractC36440HSv.A0k(((SimpleDateFormat) DateFormat.getDateInstance(3, Locale.getDefault())).toLocalizedPattern().replaceAll("\\s+", ""));
        simpleDateFormatA0k.setTimeZone(TimeZone.getTimeZone("UTC"));
        simpleDateFormatA0k.setLenient(false);
        Resources resources = viewInflate.getResources();
        String localizedPattern = simpleDateFormatA0k.toLocalizedPattern();
        String strReplaceAll = localizedPattern.replaceAll("d", resources.getString(2132028761)).replaceAll("M", resources.getString(2132028762)).replaceAll("y", resources.getString(2132028763));
        textInputLayout.A0a(strReplaceAll);
        Long l = singleDateSelector.A00;
        if (l != null) {
            editText.setText(simpleDateFormatA0k.format(l));
        }
        editText.addTextChangedListener(new C39315Imo(calendarConstraints, c39310Imi, singleDateSelector, textInputLayout, strReplaceAll, simpleDateFormatA0k));
        editText.requestFocus();
        editText.post(new RunnableC42978KTe(editText));
        C0DX.A08(-1185997067, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.A00);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.A02);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.A01);
    }
}
