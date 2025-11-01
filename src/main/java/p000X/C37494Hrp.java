package p000X;

import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.datepicker.SingleDateSelector;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hrp */
/* loaded from: classes8.dex */
public final class C37494Hrp extends C4K7 {
    public C39312Imk A00;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        int i2 = this.A00.A04.A05.A04 + i;
        TextView textView = ((C37585HtJ) c44c).A00;
        String string = textView.getContext().getString(2132028758);
        Locale locale = Locale.getDefault();
        Integer numValueOf = Integer.valueOf(i2);
        textView.setText(String.format(locale, "%d", numValueOf));
        textView.setContentDescription(String.format(string, numValueOf));
        C39312Imk c39312Imk = this.A00;
        JUG jug = c39312Imk.A05;
        Calendar calendarA00 = AbstractC41945JsE.A00();
        JX3 jx3 = calendarA00.get(1) == i2 ? jug.A06 : jug.A07;
        Iterator it = AbstractC36440HSv.A0l((SingleDateSelector) c39312Imk.A06).iterator();
        while (it.hasNext()) {
            calendarA00.setTimeInMillis(ECI.A07(it));
            if (calendarA00.get(1) == i2) {
                jx3 = jug.A04;
            }
        }
        jx3.A01(textView);
        textView.setOnClickListener(new ViewOnClickListenerC42234Jzr(i2, 2, this));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        TextView textView = (TextView) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0508);
        C37585HtJ c37585HtJ = new C37585HtJ(textView);
        c37585HtJ.A00 = textView;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37585HtJ;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.A04.A02;
    }
}
