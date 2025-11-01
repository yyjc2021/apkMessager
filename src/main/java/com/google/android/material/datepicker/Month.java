package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.TimeZone;
import p000X.AbstractC41945JsE;
import p000X.AnonymousClass001;
import p000X.NRw;

/* loaded from: classes8.dex */
public final class Month implements Comparable, Parcelable {
    public static final Parcelable.Creator CREATOR = new NRw(87);
    public String A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final Calendar A06;

    public Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA01 = AbstractC41945JsE.A01(calendar);
        this.A06 = calendarA01;
        this.A03 = calendarA01.get(2);
        this.A04 = calendarA01.get(1);
        this.A02 = calendarA01.getMaximum(7);
        this.A01 = calendarA01.getActualMaximum(5);
        this.A05 = calendarA01.getTimeInMillis();
    }

    public static Month A00(int i, int i2) {
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        calendarA02.set(1, i);
        calendarA02.set(2, i2);
        return new Month(calendarA02);
    }

    public int A01() {
        Calendar calendar = this.A06;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.A02 : firstDayOfWeek;
    }

    public String A02(Context context) {
        String str = this.A00;
        if (str != null) {
            return str;
        }
        String dateTime = DateUtils.formatDateTime(context, this.A06.getTimeInMillis() - TimeZone.getDefault().getOffset(r2), 36);
        this.A00 = dateTime;
        return dateTime;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.A06.compareTo(((Month) obj).A06);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Month) {
                Month month = (Month) obj;
                if (this.A03 != month.A03 || this.A04 != month.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1a(Integer.valueOf(this.A03), this.A04));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A03);
    }
}
