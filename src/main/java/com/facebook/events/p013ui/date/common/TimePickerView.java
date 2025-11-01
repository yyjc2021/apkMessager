package com.facebook.events.p013ui.date.common;

import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.Time;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TimePicker;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbEditText;
import java.util.Calendar;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93734aB;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40669JNl;
import p000X.C41642Jky;
import p000X.C78543ks;
import p000X.DialogC37024HhJ;
import p000X.DialogC37897Hzn;
import p000X.DialogInterfaceOnClickListenerC42087JvG;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.InterfaceC44085Kqq;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class TimePickerView extends FbEditText implements View.OnClickListener, InterfaceC44085Kqq {
    public C40669JNl A00;
    public Calendar A01;
    public final C273418w A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = C273518x.A00(82004);
        setOnClickListener(this);
    }

    public static final Calendar A00(TimePickerView timePickerView, int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i);
        calendar.set(12, i2);
        timePickerView.A01 = calendar;
        String strA0U = ((C78543ks) C273418w.A0D(timePickerView.A02)).A0U(C0RG.A00, calendar.getTimeInMillis());
        C24750yX.A0C(strA0U);
        timePickerView.setText(AbstractC36435HSq.A0d(strA0U));
        return calendar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1038251690);
        Calendar calendar = this.A01;
        if (calendar == null) {
            calendar = Calendar.getInstance();
        }
        this.A01 = calendar;
        calendar.set(11, (calendar.get(11) + 1) % 24);
        calendar.set(12, 0);
        Time time = new Time();
        time.set(calendar.getTimeInMillis());
        Context contextA0B = AbstractC93734aB.A0B(this);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 4);
        DialogC37897Hzn dialogC37897Hzn = new DialogC37897Hzn(contextA0B, 0);
        dialogC37897Hzn.A03 = this;
        dialogC37897Hzn.A06 = num;
        dialogC37897Hzn.A05 = AbstractC36436HSr.A0f(contextA0B);
        dialogC37897Hzn.A04 = C273518x.A00(82004);
        dialogC37897Hzn.A01 = time;
        if (time.allDay) {
            Time time2 = new Time();
            time2.setToNow();
            Time time3 = new Time(time);
            dialogC37897Hzn.A00 = time3;
            time3.set(0, time2.minute, time2.hour, time.monthDay, time.month, time.year);
        } else {
            dialogC37897Hzn.A00 = time;
        }
        View viewInflate = LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e07af, (ViewGroup) null);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.widget.TimePicker");
        dialogC37897Hzn.A02 = (TimePicker) viewInflate;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        TimePicker timePicker = dialogC37897Hzn.A02;
        timePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(timePicker.getContext())));
        Time time4 = dialogC37897Hzn.A00;
        timePicker.setCurrentHour(Integer.valueOf(time4.hour));
        timePicker.setCurrentMinute(Integer.valueOf(time4.minute));
        timePicker.setOnTimeChangedListener(dialogC37897Hzn);
        timePicker.setLayoutParams(layoutParams);
        C41642Jky c41642Jky = ((DialogC37024HhJ) dialogC37897Hzn).A00;
        c41642Jky.A0F = timePicker;
        c41642Jky.A0V = false;
        dialogC37897Hzn.A03(-1, dialogC37897Hzn.getContext().getString(2132021612), DialogInterfaceOnClickListenerC42096JvP.A00(dialogC37897Hzn, 0));
        dialogC37897Hzn.A03(-2, dialogC37897Hzn.getContext().getString(2132022364), DialogInterfaceOnClickListenerC42087JvG.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dialogC37897Hzn.show();
        C0DX.A0B(-487874695, iA05);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = C273518x.A00(82004);
        setOnClickListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = C273518x.A00(82004);
        setOnClickListener(this);
    }
}
