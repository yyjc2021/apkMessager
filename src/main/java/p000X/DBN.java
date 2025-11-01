package p000X;

import android.app.TimePickerDialog;
import android.widget.TimePicker;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DBN implements TimePickerDialog.OnTimeSetListener {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ Calendar A03;

    public DBN(C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, Calendar calendar) {
        this.A03 = calendar;
        this.A02 = interfaceC44543KyP;
        this.A00 = c118825ig;
        this.A01 = c36624HaZ;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        Calendar calendar = this.A03;
        calendar.set(11, i);
        calendar.set(12, i2);
        long jA07 = AbstractC93734aB.A07(calendar.getTimeInMillis());
        InterfaceC44543KyP interfaceC44543KyP = this.A02;
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(this.A00);
        c36443HSz.A03(Long.valueOf(jA07));
        AbstractC36680HbT.A00(this.A01, c36443HSz.A01(), interfaceC44543KyP);
    }
}
