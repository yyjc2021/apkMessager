package p000X;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.professionalservices.appointmentreminder.shared.AppointmentReminderExtensionParams;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Calendar;

/* renamed from: X.HxQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37784HxQ extends C62082rd implements InterfaceC44573Kyt, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "AppointmentReminderExtensionFragment";
    public long A00;
    public FbUserSession A01;
    public C0M4 A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public Calendar A07;
    public Calendar A08;
    public ProgressBar A09;
    public InterfaceC44599KzJ A0A;
    public ThreadKey A0B;
    public C209899yk A0C;
    public JET A0D;
    public AppointmentReminderExtensionParams A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public final C0M4 A0I = AbstractC93744aC.A0H();

    public static void A01(C37784HxQ c37784HxQ, String str) {
        Fragment c37749Hwp;
        if (!"appointment_reminder_view".equals(str)) {
            if ("alert_view".equals(str)) {
                c37749Hwp = new C37751Hwr();
                c37784HxQ.A02(c37784HxQ.getString(2132018690), true);
            } else {
                if (!"nux_view".equals(str)) {
                    return;
                }
                c37749Hwp = new C37749Hwp();
                c37784HxQ.A02(c37784HxQ.getString(2132018693), false);
            }
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c37784HxQ);
            c0a7A0L.A0T(c37749Hwp, str, R.id._name_removed__res_0x7f0b013b);
            c0a7A0L.A0X(null);
            c0a7A0L.A06();
            return;
        }
        AppointmentReminderExtensionParams appointmentReminderExtensionParams = c37784HxQ.A0E;
        String str2 = c37784HxQ.A03;
        String str3 = c37784HxQ.A04;
        Calendar calendar = c37784HxQ.A07;
        Calendar calendar2 = c37784HxQ.A08;
        String str4 = c37784HxQ.A0F;
        C37758Hwy c37758Hwy = new C37758Hwy();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_appointment_reminder_params", appointmentReminderExtensionParams);
        bundleA0G.putString("arg_reminder_alert_text", str2);
        bundleA0G.putString("arg_appointment_reminder_title", str3);
        bundleA0G.putSerializable("arg_default_date", calendar);
        bundleA0G.putSerializable("arg_default_time", calendar2);
        bundleA0G.putString("arg_other_user_name", str4);
        c37758Hwy.setArguments(bundleA0G);
        C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(c37784HxQ);
        c0a7A0L2.A0T(c37758Hwy, str, R.id._name_removed__res_0x7f0b013b);
        c0a7A0L2.A0X(null);
        c0a7A0L2.A06();
        c37784HxQ.A02(c37784HxQ.getString(c37784HxQ.A0G ? 2132018669 : 2132018693), false);
    }

    private void A02(String str, boolean z) {
        InterfaceC44599KzJ interfaceC44599KzJ = this.A0A;
        if (interfaceC44599KzJ != null) {
            interfaceC44599KzJ.D5a(str);
            this.A0A.D5u(z);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        int i;
        this.A01 = ECJ.A09(this);
        this.A02 = new C27801Bb(this, 49494);
        this.A0C = (C209899yk) AbstractC272018e.A05(115204);
        this.A0D = (JET) AbstractC272018e.A05(115205);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            AppointmentReminderExtensionParams appointmentReminderExtensionParams = (AppointmentReminderExtensionParams) bundle2.getParcelable("arg_appointment_reminder_params");
            this.A0E = appointmentReminderExtensionParams;
            this.A0B = appointmentReminderExtensionParams.A02;
            this.A07 = Calendar.getInstance();
            this.A08 = Calendar.getInstance();
            long j = this.A0E.A01;
            long jA0D = j != 0 ? j * 1000 : C18P.A0D(this.A0I);
            this.A07.setTimeInMillis(jA0D);
            this.A08.setTimeInMillis(jA0D);
            AppointmentReminderExtensionParams appointmentReminderExtensionParams2 = this.A0E;
            boolean z = appointmentReminderExtensionParams2.A07;
            this.A0G = z;
            this.A0H = appointmentReminderExtensionParams2.A08;
            this.A05 = String.valueOf(this.A0B.A02);
            this.A0F = appointmentReminderExtensionParams2.A04;
            this.A04 = appointmentReminderExtensionParams2.A03;
            this.A06 = appointmentReminderExtensionParams2.A05;
            this.A00 = 3600L;
            if (z) {
                this.A00 = appointmentReminderExtensionParams2.A00;
            }
        }
        this.A03 = getString(2132018674);
        if (this.A0G) {
            long j2 = this.A00;
            EnumC39924Ix7[] enumC39924Ix7ArrValues = EnumC39924Ix7.values();
            int length = enumC39924Ix7ArrValues.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i = -1;
                    break;
                }
                EnumC39924Ix7 enumC39924Ix7 = enumC39924Ix7ArrValues[i2];
                if (enumC39924Ix7.timeInSecond == j2) {
                    i = enumC39924Ix7.optionStringId;
                    break;
                }
                i2++;
            }
            this.A03 = getString(i);
        }
        C209899yk.A00(this.A05, this.A0H ? "services_request_appointment_open_popup_init" : "services_request_appointment_open_popup", this.A06);
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
        if (A1W()) {
            Activity activityA1Q = A1Q();
            AnonymousClass066.A00(activityA1Q);
            if (-1 != activityA1Q.getRequestedOrientation()) {
                Activity activityA1Q2 = A1Q();
                AnonymousClass066.A00(activityA1Q2);
                activityA1Q2.setRequestedOrientation(-1);
            }
        }
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
        if (A1W()) {
            Activity activityA1Q = A1Q();
            AnonymousClass066.A00(activityA1Q);
            if (1 != activityA1Q.getRequestedOrientation()) {
                Activity activityA1Q2 = A1Q();
                AnonymousClass066.A00(activityA1Q2);
                activityA1Q2.setRequestedOrientation(1);
            }
        }
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
        if (getChildFragmentManager().A0T() > 1) {
            getChildFragmentManager().A0v();
            A02(getString(2132018693), false);
        }
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        this.A0A = interfaceC44599KzJ;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof C37758Hwy) {
            ((C37758Hwy) fragment).A00 = new C40665JNh(this);
        } else if (fragment instanceof C37751Hwr) {
            ((C37751Hwr) fragment).A00 = new C40666JNi(this);
        } else if (fragment instanceof C37749Hwp) {
            ((C37749Hwp) fragment).A00 = new C40667JNj(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1986191540);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e006f);
        C0DX.A08(-584109766, iA02);
        return viewA0C;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A09 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b013e);
        if (bundle == null) {
            A01(this, this.A0H ? "nux_view" : "appointment_reminder_view");
        }
        if (A1W()) {
            Activity activityA1Q = A1Q();
            AnonymousClass066.A00(activityA1Q);
            if (1 != activityA1Q.getRequestedOrientation()) {
                Activity activityA1Q2 = A1Q();
                AnonymousClass066.A00(activityA1Q2);
                activityA1Q2.setRequestedOrientation(1);
            }
        }
    }
}
