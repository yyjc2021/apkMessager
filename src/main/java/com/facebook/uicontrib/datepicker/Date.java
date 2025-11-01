package com.facebook.uicontrib.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Calendar;
import p000X.AbstractC36437HSs;
import p000X.AbstractC57752iI;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = DateDeserializer.class)
@JsonSerialize(using = DateSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class Date implements Parcelable {

    @JsonIgnore
    public static final Date A00;
    public static final Parcelable.Creator CREATOR;

    @JsonProperty("year")
    public int year = 0;

    @JsonProperty("month")
    public Integer month = null;

    @JsonProperty("day")
    public Integer dayOfMonth = null;

    static {
        int i = Calendar.getInstance().get(1);
        Integer numValueOf = Integer.valueOf(Calendar.getInstance().get(2) + 1);
        Integer numValueOf2 = Integer.valueOf(Calendar.getInstance().get(5));
        Date date = new Date();
        date.year = i;
        date.month = numValueOf;
        date.dayOfMonth = numValueOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = date;
        CREATOR = new C51248OoS(66);
    }

    public Date() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Date) {
                Date date = (Date) obj;
                if (this.year != date.year || !AbstractC57752iI.A00(this.month, date.month) || !AbstractC57752iI.A00(this.dayOfMonth, date.dayOfMonth)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(Integer.valueOf(this.year), this.month, this.dayOfMonth);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.year);
        Integer num = this.month;
        parcel.writeInt(num == null ? 0 : num.intValue());
        Integer num2 = this.dayOfMonth;
        parcel.writeInt(num2 != null ? num2.intValue() : 0);
    }
}
