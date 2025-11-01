package com.facebook.xapp.messaging.aibot.initparams;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36455HTq;

/* loaded from: classes6.dex */
public final class AudioPromptMetadata extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(29);
    public long A00;
    public Uri A01;
    public WaveformData A02;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioPromptMetadata) {
                AudioPromptMetadata audioPromptMetadata = (AudioPromptMetadata) obj;
                if (!C24750yX.areEqual(this.A01, audioPromptMetadata.A01) || this.A00 != audioPromptMetadata.A00 || !C24750yX.areEqual(this.A02, audioPromptMetadata.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A02);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A01, i);
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A02, i);
    }
}
