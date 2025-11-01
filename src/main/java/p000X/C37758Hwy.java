package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.events.p013ui.date.common.DatePickerView;
import com.facebook.events.p013ui.date.common.TimePickerView;
import com.facebook.messaging.professionalservices.appointmentreminder.shared.AppointmentReminderExtensionParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Calendar;

/* renamed from: X.Hwy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37758Hwy extends C62082rd {
    public static final String __redex_internal_original_name = "AppointmentReminderFragment";
    public C40665JNh A00;
    public String A01;
    public String A02;
    public Calendar A03;
    public Calendar A04;
    public boolean A05;
    public AppointmentReminderExtensionParams A06;
    public final C0M4 A07 = AbstractC93744aC.A0H();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A06 = (AppointmentReminderExtensionParams) bundle2.getParcelable("arg_appointment_reminder_params");
            bundle2.getString("arg_reminder_alert_text");
            this.A05 = this.A06.A07;
            this.A01 = bundle2.getString("arg_appointment_reminder_title");
            this.A03 = (Calendar) bundle2.getSerializable("arg_default_date");
            this.A04 = (Calendar) bundle2.getSerializable("arg_default_time");
            this.A02 = bundle2.getString("arg_other_user_name");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(366412130);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0070);
        C0DX.A08(-674207762, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Context context = getContext();
        TextView textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0136);
        String str = this.A02;
        if (str != null && context != null) {
            AbstractC36438HSt.A13(context, textView, str, 2132018680);
        }
        TextView textView2 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0140);
        textView2.setText(this.A01);
        C42131JyC.A00(textView2, this, 8);
        TextView textView3 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b013c);
        String str2 = this.A02;
        if (str2 != null && context != null) {
            textView3.setHint(C18O.A0f(context, str2, 2132018684));
        }
        C42131JyC.A00(textView3, this, 9);
        DatePickerView datePickerView = (DatePickerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0139);
        TimePickerView timePickerView = (TimePickerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b013f);
        datePickerView.A00 = C18P.A0D(this.A07);
        Calendar calendar = this.A03;
        C24750yX.A0G(calendar, 0);
        DatePickerView.A00(datePickerView, calendar.get(1), calendar.get(2), calendar.get(5));
        datePickerView.A01 = new C40668JNk(this);
        Calendar calendar2 = this.A04;
        C24750yX.A0G(calendar2, 0);
        TimePickerView.A00(timePickerView, calendar2.get(11), calendar2.get(12));
        timePickerView.A00 = new C40669JNl(this);
        TextView textView4 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0138);
        if (this.A05) {
            textView4.setText(getString(2132018683));
        }
        K09.A01(textView4, this, 111);
        if (this.A05) {
            View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b013a);
            viewA07.setVisibility(0);
            K09.A01(viewA07, this, 112);
        }
    }
}
