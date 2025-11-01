package com.facebook.video.heroplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C186168pY;
import p000X.C18N;
import p000X.C6J6;

/* loaded from: classes4.dex */
public final class AudioFocusLossSettings implements Parcelable {
    public static final AudioFocusLossSettings A03 = new AudioFocusLossSettings();
    public static final Parcelable.Creator CREATOR = new C186168pY(1);
    public final float A00;
    public final C6J6 A01;
    public final C6J6 A02;

    public AudioFocusLossSettings(Parcel parcel) {
        String string = parcel.readString();
        this.A01 = string == null ? C6J6.NONE : C6J6.valueOf(string);
        String string2 = parcel.readString();
        this.A02 = string2 == null ? C6J6.NONE : C6J6.valueOf(string2);
        this.A00 = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioFocusLossSettings) {
                AudioFocusLossSettings audioFocusLossSettings = (AudioFocusLossSettings) obj;
                if (Float.compare(audioFocusLossSettings.A00, this.A00) != 0 || this.A01 != audioFocusLossSettings.A01 || this.A02 != audioFocusLossSettings.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A02, Float.valueOf(this.A00)});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioFocusLossSettings{mAudioFocusLossBehavior=");
        sbA0k.append(this.A01);
        sbA0k.append(", mAudioFocusTransientLossBehavior=");
        sbA0k.append(this.A02);
        sbA0k.append(", mAudioFocusTransientLossDuckVolume=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18N.A1D(parcel, this.A01);
        C18N.A1D(parcel, this.A02);
        parcel.writeFloat(this.A00);
    }

    public AudioFocusLossSettings(C6J6 c6j6, C6J6 c6j62) {
        this.A01 = c6j6;
        this.A02 = c6j62;
        this.A00 = -1.0f;
    }

    public AudioFocusLossSettings() {
        this.A01 = C6J6.PAUSE;
        this.A02 = C6J6.NONE;
        this.A00 = 0.0f;
    }
}
