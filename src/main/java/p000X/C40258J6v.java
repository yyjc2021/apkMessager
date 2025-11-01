package p000X;

import android.os.Bundle;
import com.facebook.messaging.professionalservices.booking.protocol.AppointmentQueryConfig$QueryScenario;

/* renamed from: X.J6v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40258J6v {
    public Bundle A00;

    public String A00() {
        AppointmentQueryConfig$QueryScenario appointmentQueryConfig$QueryScenario = (AppointmentQueryConfig$QueryScenario) this.A00.getParcelable("arg_appointments_query_scenario");
        if (appointmentQueryConfig$QueryScenario == AppointmentQueryConfig$QueryScenario.QUERY_AN_APPOINTMENT_DETAILS) {
            return this.A00.getString("arg_an_appointment_details_query_param_appointment_id");
        }
        throw AnonymousClass001.A0q(AbstractC10760Rg.A0Z("Wrong query scenario ", appointmentQueryConfig$QueryScenario.name()));
    }
}
