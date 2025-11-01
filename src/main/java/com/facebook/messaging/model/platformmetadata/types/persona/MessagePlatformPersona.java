package com.facebook.messaging.model.platformmetadata.types.persona;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.EDQ;

/* loaded from: classes5.dex */
public final class MessagePlatformPersona implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(32);
    public final String A00;
    public final String A01;
    public final String A02;

    @NeverInline
    public MessagePlatformPersona(String str, String str2, String str3) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof MessagePlatformPersona)) {
            return false;
        }
        MessagePlatformPersona messagePlatformPersona = (MessagePlatformPersona) obj;
        return Objects.equal(this.A00, messagePlatformPersona.A00) && Objects.equal(this.A01, messagePlatformPersona.A01) && Objects.equal(this.A02, messagePlatformPersona.A02);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, this.A02});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
    }
}
