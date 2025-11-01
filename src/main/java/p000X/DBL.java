package p000X;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import android.widget.DatePicker;
import android.widget.TextView;
import com.facebook.orca.R$style.C01942;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DBL implements DatePickerDialog.OnDateSetListener {

    /* renamed from: $t */
    public final int f1149$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DBL(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1149$t = i;
        this.A01 = obj2;
        this.A02 = obj;
        this.A03 = obj4;
        this.A00 = obj3;
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        if (this.f1149$t != 0) {
            Calendar calendar = (Calendar) this.A01;
            calendar.set(i, i2, i3);
            C118825ig c118825ig = (C118825ig) this.A00;
            InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
            C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
            Context context = c118825ig.A00;
            C24750yX.A0C(context);
            new TimePickerDialog(context, C01942._name_removed__res_0x7f1f0344, new DBN(c118825ig, c36624HaZ, interfaceC44543KyP, calendar), calendar.get(11), calendar.get(12), DateFormat.is24HourFormat(context)).show();
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(i, i2, i3);
        ((C27087Coe) this.A01).A01 = true;
        TextView textView = (TextView) this.A02;
        textView.setFocusable(false);
        textView.setText(java.text.DateFormat.getDateInstance().format(calendar2.getTime()));
        textView.setFocusable(true);
        HTZ htz = (HTZ) this.A03;
        if (htz.AnO(41) != null) {
            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(41);
            C36443HSz c36443HSz = new C36443HSz();
            c36443HSz.A04(htz, 0);
            c36443HSz.A04(DateFormat.format("yyyy-MM-dd", calendar2), 1);
            AbstractC36766Hcw.A01(htz, (C118825ig) this.A00, c36443HSz.A01(), interfaceC44543KyPAnO);
        }
    }
}
