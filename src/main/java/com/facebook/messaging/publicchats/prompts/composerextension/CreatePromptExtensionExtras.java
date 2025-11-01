package com.facebook.messaging.publicchats.prompts.composerextension;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EGL;

/* loaded from: classes7.dex */
public final class CreatePromptExtensionExtras extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = EGL.A00(36);
    public final ThreadKey A00;

    public CreatePromptExtensionExtras(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A00 = threadKey;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CreatePromptExtensionExtras) && C24750yX.areEqual(this.A00, ((CreatePromptExtensionExtras) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A00, i);
    }
}
