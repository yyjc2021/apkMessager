package com.facebook.events.p013ui.date.common;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.DatePicker;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbEditText;
import java.util.Calendar;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C209899yk;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C37784HxQ;
import p000X.C40665JNh;
import p000X.C40668JNk;
import p000X.C78543ks;
import p000X.DatePickerDialogC37017HhC;

/* loaded from: classes8.dex */
public class DatePickerView extends FbEditText implements View.OnClickListener, DialogInterface.OnDismissListener, DatePickerDialog.OnDateSetListener {
    public long A00;
    public C40668JNk A01;
    public Calendar A02;
    public final C273418w A03;
    public final Integer A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C0RG.A0B;
        this.A03 = C273518x.A00(82004);
        setOnClickListener(this);
    }

    public static final Calendar A00(DatePickerView datePickerView, int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2, i3);
        datePickerView.setText(((C78543ks) C273418w.A0D(datePickerView.A03)).A0U(datePickerView.A04, calendar.getTimeInMillis()));
        datePickerView.A02 = calendar;
        return calendar;
    }

    public static final void A01(DatePickerView datePickerView, Calendar calendar) {
        C40665JNh c40665JNh;
        C40668JNk c40668JNk = datePickerView.A01;
        if (c40668JNk == null || (c40665JNh = c40668JNk.A00.A00) == null) {
            return;
        }
        C37784HxQ c37784HxQ = c40665JNh.A00;
        AnonymousClass066.A00(c37784HxQ.A01);
        C209899yk.A00(c37784HxQ.A05, "services_request_appointment_date_changed", c37784HxQ.A06);
        c37784HxQ.A07 = calendar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1567180782);
        Calendar calendar = this.A02;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        this.A02 = calendar;
        DatePickerDialogC37017HhC datePickerDialogC37017HhC = new DatePickerDialogC37017HhC(new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f0105), 0, this, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerDialogC37017HhC.setOnDismissListener(this);
        if (this.A00 != 0) {
            datePickerDialogC37017HhC.getDatePicker().setMinDate(this.A00);
        }
        datePickerDialogC37017HhC.show();
        C0DX.A0B(1043269190, iA05);
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        if (this.A02 != null) {
            Calendar calendarA00 = A00(this, i, i2, i3);
            this.A02 = calendarA00;
            A01(this, calendarA00);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Calendar calendar = this.A02;
        if (calendar != null) {
            A00(this, calendar.get(1), calendar.get(2), calendar.get(5));
            A01(this, calendar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = C0RG.A0B;
        this.A03 = C273518x.A00(82004);
        setOnClickListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = C0RG.A0B;
        this.A03 = C273518x.A00(82004);
        setOnClickListener(this);
    }
}
