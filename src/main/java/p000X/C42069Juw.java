package p000X;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.widget.DatePicker;
import java.util.Calendar;

/* renamed from: X.Juw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42069Juw implements DatePickerDialog.OnDateSetListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ Calendar A02;

    public C42069Juw(C41681s6 c41681s6, Calendar calendar, int i) {
        this.A01 = c41681s6;
        this.A02 = calendar;
        this.A00 = i;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        C41681s6 c41681s6 = this.A01;
        Calendar calendar = this.A02;
        C24750yX.A0F(calendar);
        TimePickerDialog timePickerDialog = new TimePickerDialog(C41681s6.A00(c41681s6), this.A00, new C42072Juz(c41681s6, i, i2, i3), calendar.get(11), calendar.get(12), false);
        C5ET.A00(timePickerDialog);
        timePickerDialog.show();
    }
}
