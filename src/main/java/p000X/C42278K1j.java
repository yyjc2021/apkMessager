package p000X;

import android.widget.TimePicker;
import com.google.common.collect.ImmutableList;
import java.util.Calendar;

/* renamed from: X.K1j */
/* loaded from: classes8.dex */
public final class C42278K1j implements TimePicker.OnTimeChangedListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C37624Htx A01;

    public C42278K1j(C37624Htx c37624Htx, int i) {
        this.A01 = c37624Htx;
        this.A00 = i;
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i, int i2) {
        C37624Htx c37624Htx = this.A01;
        ImmutableList immutableList = C37624Htx.A0D;
        Calendar calendar = c37624Htx.A0A;
        calendar.set(11, i);
        calendar.set(12, i2);
        c37624Htx.A0J(this.A00, c37624Htx.A09.format(calendar.getTime()));
    }
}
