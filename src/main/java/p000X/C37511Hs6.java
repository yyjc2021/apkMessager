package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs6 */
/* loaded from: classes8.dex */
public final class C37511Hs6 extends C4K7 {
    public int A00;
    public Context A01;
    public CalendarConstraints A02;
    public DateSelector A03;
    public InterfaceC44148Krs A04;

    public int A0J(Month month) {
        Month month2 = this.A02.A05;
        if (month2.A06 instanceof GregorianCalendar) {
            return ((month.A04 - month2.A04) * 12) + (month.A03 - month2.A03);
        }
        throw AnonymousClass001.A0L("Only Gregorian calendars are supported.");
    }

    public Month A0K(int i) {
        Calendar calendarA01 = AbstractC41945JsE.A01(this.A02.A05.A06);
        calendarA01.add(2, i);
        return new Month(calendarA01);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C37599HtY c37599HtY = (C37599HtY) c44c;
        CalendarConstraints calendarConstraints = this.A02;
        Calendar calendarA01 = AbstractC41945JsE.A01(calendarConstraints.A05.A06);
        calendarA01.add(2, i);
        Month month = new Month(calendarA01);
        c37599HtY.A00.setText(month.A02(c37599HtY.A0I.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) c37599HtY.A01.findViewById(R.id._name_removed__res_0x7f0b0ec5);
        if (materialCalendarGridView.A00() == null || !month.equals(materialCalendarGridView.A00().A03)) {
            DateSelector dateSelector = this.A03;
            C37280HmL c37280HmL = new C37280HmL();
            c37280HmL.A03 = month;
            c37280HmL.A02 = dateSelector;
            c37280HmL.A00 = calendarConstraints;
            c37280HmL.A04 = AbstractC36440HSv.A0l((SingleDateSelector) dateSelector);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            materialCalendarGridView.setNumColumns(month.A02);
            materialCalendarGridView.setAdapter((ListAdapter) c37280HmL);
        } else {
            materialCalendarGridView.invalidate();
            C37280HmL c37280HmLA00 = materialCalendarGridView.A00();
            Iterator it = c37280HmLA00.A04.iterator();
            while (it.hasNext()) {
                C37280HmL.A01(materialCalendarGridView, c37280HmLA00, ECI.A07(it));
            }
            DateSelector dateSelector2 = c37280HmLA00.A02;
            if (dateSelector2 != null) {
                Iterator it2 = AbstractC36440HSv.A0l((SingleDateSelector) dateSelector2).iterator();
                while (it2.hasNext()) {
                    C37280HmL.A01(materialCalendarGridView, c37280HmLA00, ECI.A07(it2));
                }
                c37280HmLA00.A04 = AbstractC36440HSv.A0l((SingleDateSelector) dateSelector2);
            }
        }
        materialCalendarGridView.setOnItemClickListener(new K1J(this, materialCalendarGridView, 5));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        boolean z = false;
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0504, viewGroup, false);
        if (C37434Hqa.A08(context, android.R.attr.windowFullscreen)) {
            AbstractC36440HSv.A0y(linearLayout, -1, this.A00);
            z = true;
        }
        return new C37599HtY(linearLayout, z);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A02.A01;
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        Calendar calendarA01 = AbstractC41945JsE.A01(this.A02.A05.A06);
        calendarA01.add(2, i);
        return new Month(calendarA01).A06.getTimeInMillis();
    }
}
