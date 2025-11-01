package p000X;

import android.preference.Preference;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.LIc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44991LIc extends Preference {
    public J8T A00;

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        AbstractC44811L6q.A0s(getContext(), AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b070b), C01872._name_removed__res_0x7f180075);
        this.A00.A00((TextView) view.findViewById(R.id._name_removed__res_0x7f0b070d), "[[contact_us_link]]", getContext().getResources().getString(2132021820), "https://m.facebook.com/help/contact/223254857690713", 2132021821);
    }
}
