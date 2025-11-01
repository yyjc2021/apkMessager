package com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint.params;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class PublicChatsEventExtensionParams extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(35);
    public ThreadKey A00;
    public String A01;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PublicChatsEventExtensionParams) {
                PublicChatsEventExtensionParams publicChatsEventExtensionParams = (PublicChatsEventExtensionParams) obj;
                if (!C24750yX.areEqual(this.A00, publicChatsEventExtensionParams.A00) || !C24750yX.areEqual(this.A01, publicChatsEventExtensionParams.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A01);
    }
}
