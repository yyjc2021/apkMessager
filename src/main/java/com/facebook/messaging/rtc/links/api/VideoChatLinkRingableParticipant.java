package com.facebook.messaging.rtc.links.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import p000X.AbstractC22364AkP;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EGL;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class VideoChatLinkRingableParticipant implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(60);
    public User A00;
    public Integer A01;
    public String A02;
    public boolean A03;

    public VideoChatLinkRingableParticipant(User user, Integer num, String str, boolean z) {
        this.A01 = num;
        this.A03 = z;
        C2N6.A07(str, "inviteType");
        this.A02 = str;
        C2N6.A07(user, "user");
        this.A00 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoChatLinkRingableParticipant) {
                VideoChatLinkRingableParticipant videoChatLinkRingableParticipant = (VideoChatLinkRingableParticipant) obj;
                if (!C24750yX.areEqual(this.A01, videoChatLinkRingableParticipant.A01) || this.A03 != videoChatLinkRingableParticipant.A03 || !C24750yX.areEqual(this.A02, videoChatLinkRingableParticipant.A02) || !C24750yX.areEqual(this.A00, videoChatLinkRingableParticipant.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A02, C2N6.A02(C2N6.A03(this.A01), this.A03)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A01));
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A02);
        parcel.writeParcelable(this.A00, i);
    }
}
