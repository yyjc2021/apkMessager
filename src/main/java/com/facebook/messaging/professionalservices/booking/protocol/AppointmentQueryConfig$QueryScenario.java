package com.facebook.messaging.professionalservices.booking.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C18N;
import p000X.EGL;

/* loaded from: classes8.dex */
public enum AppointmentQueryConfig$QueryScenario implements Parcelable {
    PAGE_ADMIN_QUERY_APPOINTMENT_REQUESTS_WITH_A_USER,
    PAGE_ADMIN_QUERY_APPOINTMENTS_WITH_A_USER,
    PAGE_ADMIN_QUERY_PAST_APPOINTMENTS,
    PAGE_ADMIN_QUERY_APPOINTMENT_REQUESTS,
    PAGE_ADMIN_QUERY_UPCOMING_APPOINTMENTS,
    USER_QUERY_APPOINTMENTS,
    USER_QUERY_APPOINTMENTS_WITH_A_PAGE,
    QUERY_AN_APPOINTMENT_DETAILS;

    public static final Parcelable.Creator CREATOR = new EGL(21);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18N.A1D(parcel, this);
    }
}
