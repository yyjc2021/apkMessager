package p000X;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.orca.R;
import com.google.android.material.datepicker.MaterialCalendarGridView;

/* renamed from: X.HtY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37599HtY extends C44C {
    public final TextView A00;
    public final MaterialCalendarGridView A01;

    public C37599HtY(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textViewA0D = ECF.A0D(linearLayout, R.id._name_removed__res_0x7f0b0eca);
        this.A00 = textViewA0D;
        C0AH.A0I(textViewA0D, true);
        this.A01 = (MaterialCalendarGridView) linearLayout.findViewById(R.id._name_removed__res_0x7f0b0ec5);
        if (z) {
            return;
        }
        textViewA0D.setVisibility(8);
    }
}
