package p000X;

import android.app.TimePickerDialog;
import android.widget.TimePicker;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.Juz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42072Juz implements TimePickerDialog.OnTimeSetListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C41681s6 A03;

    public C42072Juz(C41681s6 c41681s6, int i, int i2, int i3) {
        this.A03 = c41681s6;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        C89744Gn c89744Gn;
        C41681s6 c41681s6 = this.A03;
        int i3 = this.A02;
        int i4 = this.A01;
        int i5 = this.A00;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i3, i4, i5, i, i2, 0);
        Date time = calendar.getTime();
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((IU8) c1gb).A02) == null) {
            return;
        }
        long time2 = time.getTime();
        C33803Fvy c33803Fvy = new C33803Fvy();
        c33803Fvy.A00 = time2;
        c89744Gn.A00(c33803Fvy);
    }
}
