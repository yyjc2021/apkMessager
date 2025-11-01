package com.facebook.messaging.games.pushnotification.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = InstantGamePushNotificationStateDeserializer.class)
@JsonSerialize(using = InstantGamePushNotificationStateSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public final class InstantGamePushNotificationState implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(31);

    @JsonProperty("mute_until_seconds")
    public long muteUntilSeconds = 0;

    @JsonProperty("game_id")
    public String gameId = null;

    public InstantGamePushNotificationState() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof InstantGamePushNotificationState)) {
            if (this != obj) {
                InstantGamePushNotificationState instantGamePushNotificationState = (InstantGamePushNotificationState) obj;
                if (!C24750yX.areEqual(this.gameId, instantGamePushNotificationState.gameId) || this.muteUntilSeconds != instantGamePushNotificationState.muteUntilSeconds) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.gameId, Long.valueOf(this.muteUntilSeconds));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.muteUntilSeconds);
        parcel.writeString(this.gameId);
    }
}
