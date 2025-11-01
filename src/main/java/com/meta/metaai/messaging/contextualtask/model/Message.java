package com.meta.metaai.messaging.contextualtask.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class Message implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(69);
    public long A00;
    public String A01;
    public String A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Message) {
                Message message = (Message) obj;
                if (!C24750yX.areEqual(this.A02, message.A02) || !C24750yX.areEqual(this.A01, message.A01) || this.A00 != message.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Message(messageText=");
        sbA0k.append(this.A02);
        sbA0k.append(", messageAuthorFullName=");
        sbA0k.append(this.A01);
        sbA0k.append(", timeStampMs=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        parcel.writeString(this.A01);
        parcel.writeLong(this.A00);
    }
}
