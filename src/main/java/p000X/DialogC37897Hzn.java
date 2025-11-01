package p000X;

import android.os.Bundle;
import android.text.format.Time;
import android.widget.TimePicker;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Hzn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogC37897Hzn extends DialogC37024HhJ implements TimePicker.OnTimeChangedListener {
    public Time A00;
    public Time A01;
    public TimePicker A02;
    public InterfaceC44085Kqq A03;
    public C273418w A04;
    public C273418w A05;
    public Integer A06;

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onRestoreInstanceState(bundle);
        boolean z = bundle.getBoolean("is24Hour");
        int i = bundle.getInt("hour");
        int i2 = bundle.getInt("minute");
        TimePicker timePicker = this.A02;
        timePicker.setIs24HourView(Boolean.valueOf(z));
        timePicker.setCurrentHour(Integer.valueOf(i));
        timePicker.setCurrentMinute(Integer.valueOf(i2));
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        C24750yX.A0C(bundleOnSaveInstanceState);
        TimePicker timePicker = this.A02;
        bundleOnSaveInstanceState.putBoolean("is24Hour", timePicker.is24HourView());
        Integer currentHour = timePicker.getCurrentHour();
        C24750yX.A0C(currentHour);
        bundleOnSaveInstanceState.putInt("hour", currentHour.intValue());
        Integer currentMinute = timePicker.getCurrentMinute();
        C24750yX.A0C(currentMinute);
        bundleOnSaveInstanceState.putInt("minute", currentMinute.intValue());
        return bundleOnSaveInstanceState;
    }

    @Override // android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i, int i2) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A05);
        Time time = this.A00;
        C24750yX.A0G(time, 0);
        Time time2 = new Time(time);
        time2.set(0, i2, i, time.monthDay, time.month, time.year);
        setTitle(((C78543ks) C273418w.A0D(this.A04)).A0U(this.A06, time2.toMillis(true)));
    }
}
