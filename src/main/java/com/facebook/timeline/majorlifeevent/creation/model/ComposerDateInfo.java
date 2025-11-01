package com.facebook.timeline.majorlifeevent.creation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.uicontrib.datepicker.Date;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = ComposerDateInfoDeserializer.class)
@JsonSerialize(using = ComposerDateInfoSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes10.dex */
public final class ComposerDateInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(54);

    @JsonProperty("start_date")
    public Date startDate = Date.A00;

    @JsonProperty("is_current")
    public boolean isCurrent = false;

    public ComposerDateInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof ComposerDateInfo)) {
                return false;
            }
            ComposerDateInfo composerDateInfo = (ComposerDateInfo) obj;
            if (!C24750yX.areEqual(this.startDate, composerDateInfo.startDate) || this.isCurrent != composerDateInfo.isCurrent) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.startDate, Boolean.valueOf(this.isCurrent));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.startDate, 0);
        parcel.writeInt(this.isCurrent ? 1 : 0);
    }
}
