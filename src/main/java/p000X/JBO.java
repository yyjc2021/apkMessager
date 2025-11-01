package p000X;

import android.app.TimePickerDialog;
import android.content.Context;
import android.text.format.DateFormat;
import com.facebook.orca.R$style.C01942;
import java.util.Calendar;

/* loaded from: classes8.dex */
public abstract class JBO {
    public static void A00(Context context, C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, Calendar calendar, boolean z) {
        int i = C01942._name_removed__res_0x7f1f00f3;
        if (z) {
            i = C01942._name_removed__res_0x7f1f00f2;
        }
        TimePickerDialog timePickerDialog = new TimePickerDialog(context, i, new DBO(0, c36624HaZ, interfaceC44543KyP, calendar), calendar.get(11), calendar.get(12), DateFormat.is24HourFormat(context));
        C24750yX.A0G(context, 0);
        timePickerDialog.setTitle(C18N.A0t(context, 2132034562));
        timePickerDialog.setButton(-1, C18N.A0t(context, 2132021337), timePickerDialog);
        if (interfaceC44543KyP2 != null) {
            timePickerDialog.setOnCancelListener(new NQU(0, c118825ig, c36624HaZ, interfaceC44543KyP2));
        }
        timePickerDialog.show();
    }
}
