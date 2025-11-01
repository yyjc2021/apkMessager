package p000X;

import android.app.TimePickerDialog;
import android.widget.TimePicker;
import java.text.DateFormat;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DBO implements TimePickerDialog.OnTimeSetListener {

    /* renamed from: $t */
    public final int f1150$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DBO(int i, Object obj, Object obj2, Object obj3) {
        this.f1150$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        int i3 = this.f1150$t;
        Calendar calendar = (Calendar) this.A00;
        if (i3 == 0) {
            C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
            calendar.set(11, i);
            calendar.set(12, i2);
            AbstractC36680HbT.A00(c36624HaZ, AbstractC22355AkG.A0k(String.valueOf(AbstractC93734aB.A07(calendar.getTimeInMillis()))).A01(), interfaceC44543KyP);
            return;
        }
        calendar.add(11, i);
        calendar.add(12, i2);
        C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A01);
        C25138Br5 c25138Br5 = (C25138Br5) this.A02;
        C57162hE c57162hE = c25138Br5.A02;
        String strA12 = AbstractC22357AkI.A12(DateFormat.getDateTimeInstance(2, 3), calendar.getTimeInMillis());
        if (strA12 == null) {
            strA12 = "";
        }
        C25503Bxf.A07(c41681s6A0R, c57162hE, strA12);
        c25138Br5.A04.Bza(calendar);
    }
}
