package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.facebook.orca.R$layout.C01932;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: X.HmI */
/* loaded from: classes8.dex */
public final class C37277HmI extends BaseAdapter {
    public final int A00;
    public final int A01;
    public final Calendar A02;

    public C37277HmI() {
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        this.A02 = calendarA02;
        this.A00 = calendarA02.getMaximum(7);
        this.A01 = calendarA02.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A00;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i) {
        int i2 = this.A00;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.A01;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0500, viewGroup, false);
        }
        Calendar calendar = this.A02;
        int i2 = i + this.A01;
        int i3 = this.A00;
        if (i2 > i3) {
            i2 -= i3;
        }
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(2132028754), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
