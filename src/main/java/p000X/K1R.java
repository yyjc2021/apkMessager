package p000X;

import android.widget.DatePicker;
import com.google.common.collect.ImmutableList;
import java.util.Calendar;

/* loaded from: classes8.dex */
public final class K1R implements DatePicker.OnDateChangedListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C37624Htx A01;

    public K1R(C37624Htx c37624Htx, int i) {
        this.A01 = c37624Htx;
        this.A00 = i;
    }

    @Override // android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
        C37624Htx c37624Htx = this.A01;
        ImmutableList immutableList = C37624Htx.A0D;
        Calendar calendar = c37624Htx.A0A;
        calendar.set(i, i2, i3);
        c37624Htx.A0J(this.A00, c37624Htx.A08.format(calendar.getTime()));
    }
}
