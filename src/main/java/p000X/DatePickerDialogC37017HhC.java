package p000X;

import android.app.DatePickerDialog;
import android.content.Context;
import android.widget.DatePicker;
import java.util.Calendar;

@Deprecated
/* renamed from: X.HhC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DatePickerDialogC37017HhC extends DatePickerDialog {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public DatePicker A04;
    public final DatePickerDialog.OnDateSetListener A05;

    public DatePickerDialogC37017HhC(Context context, int i, DatePickerDialog.OnDateSetListener onDateSetListener, int i2, int i3, int i4) {
        super(context, i, null, i2, i3, i4);
        this.A02 = -3;
        this.A05 = onDateSetListener;
        this.A03 = i2;
        this.A01 = i3;
        this.A00 = i4;
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setButton(-1, context.getString(2132021612), DialogInterfaceOnClickListenerC42096JvP.A00(this, 40));
        setButton(-2, context.getString(2132021593), DialogInterfaceOnClickListenerC42096JvP.A00(this, 41));
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, i3, i4);
        setTitle(((C78543ks) C272118f.A01(82004)).A0U(C0RG.A0J, calendar.getTimeInMillis()));
    }

    @Override // android.app.DatePickerDialog, android.widget.DatePicker.OnDateChangedListener
    public void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
        DatePicker datePicker2;
        this.A04 = datePicker;
        this.A03 = i;
        this.A01 = i2;
        this.A00 = i3;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        setTitle(((C78543ks) C272118f.A01(82004)).A0U(C0RG.A0J, calendar.getTimeInMillis()));
        if (this.A02 == -1) {
            DatePickerDialog.OnDateSetListener onDateSetListener = this.A05;
            if (onDateSetListener != null && (datePicker2 = this.A04) != null) {
                onDateSetListener.onDateSet(datePicker2, this.A03, this.A01, this.A00);
            }
            this.A02 = -3;
        }
    }
}
