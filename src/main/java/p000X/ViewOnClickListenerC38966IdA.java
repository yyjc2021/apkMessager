package p000X;

import android.app.DatePickerDialog;
import android.content.Context;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.DatePicker;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* renamed from: X.IdA */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC38966IdA extends AbstractViewOnFocusChangeListenerC38968IdE implements View.OnClickListener, DatePickerDialog.OnDateSetListener {
    public C0M4 A00;
    public SimpleDateFormat A01;
    public Calendar A02;

    @Override // p000X.InterfaceC44528KyA
    public /* bridge */ /* synthetic */ Object getValue() {
        Calendar calendar = this.A02;
        return calendar == null ? "" : this.A01.format(calendar.getTime());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-633925462);
        Context context = getContext();
        AbstractC93744aC.A17(context);
        AbstractC1072652a.A01(this);
        Calendar calendar = this.A02;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        DatePickerDialogC37017HhC datePickerDialogC37017HhC = new DatePickerDialogC37017HhC(context, 0, this, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialogC37017HhC.setOnDismissListener(new DialogInterfaceOnDismissListenerC42103JvW(this, 8));
        datePickerDialogC37017HhC.show();
        C0DX.A0B(-1636941669, iA05);
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        Context context = getContext();
        AbstractC93744aC.A17(context);
        this.A02 = calendar;
        A0l(DateUtils.formatDateTime(context, calendar.getTimeInMillis(), 20));
    }
}
