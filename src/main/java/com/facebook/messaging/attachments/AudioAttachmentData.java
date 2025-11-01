package com.facebook.messaging.attachments;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C18O;
import p000X.HVy;

/* loaded from: classes5.dex */
public final class AudioAttachmentData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new HVy(43);
    public final long A00;
    public final Uri A01;
    public final AvatarAudioMessagePose A02;
    public final WaveformData A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public AudioAttachmentData(Parcel parcel) {
        this.A00 = parcel.readLong();
        this.A01 = (Uri) C18O.A07(parcel, Uri.class);
        this.A08 = C18O.A1T(parcel.readInt());
        this.A05 = parcel.readString();
        this.A06 = parcel.readString();
        this.A03 = (WaveformData) C18O.A07(parcel, WaveformData.class);
        this.A07 = parcel.readString();
        this.A02 = (AvatarAudioMessagePose) C18O.A07(parcel, AvatarAudioMessagePose.class);
        this.A04 = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof AudioAttachmentData)) {
            return false;
        }
        AudioAttachmentData audioAttachmentData = (AudioAttachmentData) obj;
        return this.A00 == audioAttachmentData.A00 && Objects.equal(this.A01, audioAttachmentData.A01) && this.A08 == audioAttachmentData.A08 && this.A05.equals(audioAttachmentData.A05) && Objects.equal(this.A06, audioAttachmentData.A06) && Objects.equal(this.A03, audioAttachmentData.A03) && Objects.equal(this.A07, audioAttachmentData.A07) && Objects.equal(this.A02, audioAttachmentData.A02) && Objects.equal(this.A04, audioAttachmentData.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A00), this.A01, Boolean.valueOf(this.A08), this.A05, this.A06, this.A03, this.A07, this.A02, this.A04});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.A00);
        parcel.writeParcelable(this.A01, i);
        parcel.writeInt(this.A08 ? 1 : 0);
        parcel.writeString(this.A05);
        parcel.writeString(this.A06);
        parcel.writeParcelable(this.A03, i);
        parcel.writeString(this.A07);
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A04);
    }

    @NeverInline
    public AudioAttachmentData(Uri uri, AvatarAudioMessagePose avatarAudioMessagePose, WaveformData waveformData, String str, String str2, String str3, String str4, long j, boolean z) {
        this.A00 = j;
        this.A01 = uri;
        this.A08 = z;
        this.A05 = str;
        this.A06 = str2;
        this.A03 = waveformData;
        this.A07 = str3;
        this.A02 = avatarAudioMessagePose;
        this.A04 = str4;
    }
}
