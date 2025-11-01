package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.facebook.orca.R;
import p000X.AbstractC17590kg;
import p000X.K1L;
import p000X.S8g;

/* loaded from: classes8.dex */
public class DropDownPreference extends ListPreference {
    public Spinner A00;
    public final Context A01;
    public final AdapterView.OnItemSelectedListener A02;
    public final ArrayAdapter A03;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr._name_removed__res_0x7f040336);
        this.A02 = new K1L(this, 2);
        this.A01 = context;
        ArrayAdapter arrayAdapter = new ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item);
        this.A03 = arrayAdapter;
        arrayAdapter.clear();
        CharSequence[] charSequenceArr = ((ListPreference) this).A01;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                arrayAdapter.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public void A08() {
        super.A08();
        ArrayAdapter arrayAdapter = this.A03;
        if (arrayAdapter != null) {
            AbstractC17590kg.A00(arrayAdapter, 1859630881);
        }
    }

    @Override // androidx.preference.Preference
    public void A0A() {
        this.A00.performClick();
    }

    @Override // androidx.preference.Preference
    public void A0G(S8g s8g) {
        int length;
        Spinner spinner = (Spinner) s8g.A0I.findViewById(R.id._name_removed__res_0x7f0b1506);
        this.A00 = spinner;
        spinner.setAdapter((SpinnerAdapter) this.A03);
        this.A00.setOnItemSelectedListener(this.A02);
        Spinner spinner2 = this.A00;
        String str = ((ListPreference) this).A00;
        CharSequence[] charSequenceArr = ((ListPreference) this).A02;
        if (str != null && charSequenceArr != null) {
            length = charSequenceArr.length;
            do {
                length--;
                if (length < 0) {
                    length = -1;
                    break;
                }
            } while (!TextUtils.equals(charSequenceArr[length].toString(), str));
        } else {
            length = -1;
            break;
        }
        spinner2.setSelection(length);
        super.A0G(s8g);
    }
}
