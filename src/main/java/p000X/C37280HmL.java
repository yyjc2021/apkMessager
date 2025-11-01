package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateSelector;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.HmL */
/* loaded from: classes8.dex */
public final class C37280HmL extends BaseAdapter {
    public static final int A05 = AbstractC41945JsE.A02(null).getMaximum(4);
    public CalendarConstraints A00;
    public JUG A01;
    public DateSelector A02;
    public Month A03;
    public Collection A04;

    private void A00(TextView textView, long j) {
        JX3 jx3;
        if (textView != null) {
            if (this.A00.A03.BcR(j)) {
                textView.setEnabled(true);
                Iterator it = AbstractC36440HSv.A0l((SingleDateSelector) this.A02).iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (AbstractC36440HSv.A0D(j) == AbstractC36440HSv.A0D(ECI.A07(it))) {
                            jx3 = this.A01.A03;
                            break;
                        }
                    } else {
                        long timeInMillis = AbstractC41945JsE.A00().getTimeInMillis();
                        JUG jug = this.A01;
                        jx3 = timeInMillis == j ? jug.A05 : jug.A01;
                    }
                }
            } else {
                textView.setEnabled(false);
                jx3 = this.A01.A02;
            }
            jx3.A01(textView);
        }
    }

    public static void A01(MaterialCalendarGridView materialCalendarGridView, C37280HmL c37280HmL, long j) {
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        calendarA02.setTimeInMillis(j);
        Month month = new Month(calendarA02);
        Month month2 = c37280HmL.A03;
        if (month.equals(month2)) {
            Calendar calendarA01 = AbstractC41945JsE.A01(month2.A06);
            calendarA01.setTimeInMillis(j);
            c37280HmL.A00((TextView) AbstractC36440HSv.A0F(materialCalendarGridView, materialCalendarGridView.A00().A03.A01() + (calendarA01.get(5) - 1)), j);
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: A02 */
    public Long getItem(int i) {
        Month month = this.A03;
        if (i < month.A01() || i > AbstractC36440HSv.A09(this)) {
            return null;
        }
        int iA01 = (i - this.A03.A01()) + 1;
        Calendar calendarA01 = AbstractC41945JsE.A01(month.A06);
        calendarA01.set(5, iA01);
        return Long.valueOf(calendarA01.getTimeInMillis());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Month month = this.A03;
        return month.A01 + month.A01();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.A03.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.A01 == null) {
            this.A01 = new JUG(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e04ff, viewGroup, false);
        }
        int iA01 = i - this.A03.A01();
        if (iA01 >= 0) {
            Month month = this.A03;
            if (iA01 < month.A01) {
                int i2 = iA01 + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", AnonymousClass001.A1Z(i2)));
                Calendar calendarA01 = AbstractC41945JsE.A01(month.A06);
                calendarA01.set(5, i2);
                long timeInMillis = calendarA01.getTimeInMillis();
                int i3 = month.A04;
                int i4 = new Month(AbstractC41945JsE.A00()).A04;
                textView.setContentDescription(AbstractC36441HSw.A0F(i3 == i4 ? "MMMEd" : "yMMMEd", Locale.getDefault(), timeInMillis));
                textView.setVisibility(0);
                textView.setEnabled(true);
            } else {
                textView.setVisibility(8);
                textView.setEnabled(false);
            }
        }
        Long item = getItem(i);
        if (item != null) {
            A00(textView, item.longValue());
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }
}
