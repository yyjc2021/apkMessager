package com.facebook.messaging.games.pushnotification.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC93744aC;
import p000X.C24750yX;
import p000X.ELt;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = GamesPushNotificationSettingsDeserializer.class)
@JsonSerialize(using = GamesPushNotificationSettingsSerializer.class)
@AutoGenJsonDeserializer
/* loaded from: classes7.dex */
public final class GamesPushNotificationSettings implements Parcelable {
    public static final Parcelable.Creator CREATOR = ELt.A00(30);

    @JsonProperty("mute_until_seconds")
    public long muteUntilSeconds = 0;

    @JsonProperty("push_notification_states")
    public ImmutableList<InstantGamePushNotificationState> pushNotificationStates = null;

    public GamesPushNotificationSettings() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof GamesPushNotificationSettings)) {
            if (this != obj) {
                GamesPushNotificationSettings gamesPushNotificationSettings = (GamesPushNotificationSettings) obj;
                if (this.muteUntilSeconds == gamesPushNotificationSettings.muteUntilSeconds) {
                    ImmutableList<InstantGamePushNotificationState> immutableList = this.pushNotificationStates;
                    ImmutableList<InstantGamePushNotificationState> immutableList2 = gamesPushNotificationSettings.pushNotificationStates;
                    if (immutableList == null) {
                        if (immutableList2 == null) {
                        }
                    } else if (immutableList.equals(immutableList2)) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(Long.valueOf(this.muteUntilSeconds), this.pushNotificationStates);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeLong(this.muteUntilSeconds);
        parcel.writeList(this.pushNotificationStates);
    }
}
