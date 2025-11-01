package p000X;

import android.app.DatePickerDialog;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.EditText;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes9.dex */
public abstract class N7M {
    public static final Handler A00 = AnonymousClass001.A09();

    public static void A00(EditText editText, C27087Coe c27087Coe, C118825ig c118825ig, HTZ htz) {
        Date date;
        Date date2;
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(c118825ig.A00, new DBL(0, editText, c27087Coe, c118825ig, htz), calendar.get(1), calendar.get(2), calendar.get(5));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        try {
            String strA0H = htz.A0H();
            if (!TextUtils.isEmpty(strA0H) && (date2 = simpleDateFormat.parse(strA0H)) != null) {
                datePickerDialog.getDatePicker().setMinDate(date2.getTime());
            }
            String strA0G = htz.A0G();
            if (!TextUtils.isEmpty(strA0G) && (date = simpleDateFormat.parse(strA0G)) != null) {
                datePickerDialog.getDatePicker().setMaxDate(date.getTime());
            }
        } catch (ParseException unused) {
        }
        datePickerDialog.show();
    }
}
