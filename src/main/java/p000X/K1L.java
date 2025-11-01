package p000X;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.preference.ListPreference;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class K1L implements AdapterView.OnItemSelectedListener {

    /* renamed from: $t */
    public final int f2333$t;
    public final Object A00;

    public K1L(Object obj, int i) {
        this.f2333$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C37335Ho0 c37335Ho0;
        String str;
        switch (this.f2333$t) {
            case 0:
                if (i != -1 && (c37335Ho0 = ((K24) this.A00).A0A) != null) {
                    c37335Ho0.A08 = false;
                    break;
                }
                break;
            case 1:
                ((SearchView) this.A00).onItemSelected(i);
                break;
            case 2:
                if (i >= 0) {
                    ListPreference listPreference = (ListPreference) this.A00;
                    String string = listPreference.A02[i].toString();
                    if (!string.equals(listPreference.A00)) {
                        listPreference.A0T(string);
                        break;
                    }
                }
                break;
            default:
                C37348HoR c37348HoR = (C37348HoR) this.A00;
                String str2 = c37348HoR.getSelectedItem() == null ? "" : ((KQC) c37348HoR.getSelectedItem()).A02;
                if (c37348HoR.getSelectedItem() == null || (str = ((KQC) c37348HoR.getSelectedItem()).A00) == null) {
                    str = "";
                }
                TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b05d5);
                Preconditions.checkNotNull(textViewA0D);
                textViewA0D.setText(str);
                textViewA0D.setTextColor(c37348HoR.A01);
                C47742MnR c47742MnR = c37348HoR.A03;
                if (c47742MnR != null && str2 != null) {
                    c47742MnR.A00 = str2;
                }
                C89744Gn c89744Gn = c37348HoR.A02;
                if (c89744Gn != null) {
                    JLN jln = new JLN();
                    jln.A00 = str2;
                    c89744Gn.A00(jln);
                    break;
                }
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
        if (3 - this.f2333$t == 0) {
            throw AnonymousClass001.A0P("No country selected, should be impossible.");
        }
    }
}
