package com.facebook.messaging.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import java.util.Arrays;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93744aC;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ModifyThreadParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(11);
    public ThreadKey A02;
    public ThreadCustomization A04;
    public NicknamePair A05;
    public MediaResource A06;
    public String A07;
    public String A08;
    public boolean A0A;
    public boolean A0B;
    public boolean A0D;
    public boolean A0F;
    public String A09 = null;
    public boolean A0E = false;
    public NotificationSetting A03 = null;
    public boolean A0C = false;
    public long A00 = 0;
    public long A01 = 0;

    public final class NicknamePair implements Parcelable {
        public static final Parcelable.Creator CREATOR = GUZ.A01(12);
        public String A00;
        public String A01;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (obj != null && getClass() == obj.getClass()) {
                    NicknamePair nicknamePair = (NicknamePair) obj;
                    if (!this.A01.equals(nicknamePair.A01) || !this.A00.equals(nicknamePair.A00)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            return AbstractC93744aC.A03(this.A01, this.A00);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.A01);
            parcel.writeString(this.A00);
        }
    }

    public ModifyThreadParams(ThreadKey threadKey, ThreadCustomization threadCustomization, NicknamePair nicknamePair, MediaResource mediaResource, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A02 = threadKey;
        this.A0D = z3;
        this.A07 = str;
        this.A0F = z4;
        this.A06 = mediaResource;
        this.A0B = z2;
        this.A05 = nicknamePair;
        this.A04 = threadCustomization;
        this.A08 = str2;
        this.A0A = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ModifyThreadParams modifyThreadParams = (ModifyThreadParams) obj;
                if (this.A02 != modifyThreadParams.A02 || !this.A09.equals(modifyThreadParams.A09) || this.A0D != modifyThreadParams.A0D || !AbstractC29281Ij.A0B(this.A07, modifyThreadParams.A07) || this.A0F != modifyThreadParams.A0F || !Objects.equal(this.A06, modifyThreadParams.A06) || this.A0E != modifyThreadParams.A0E || !Objects.equal(this.A03, modifyThreadParams.A03) || this.A0B != modifyThreadParams.A0B || !Objects.equal(this.A04, modifyThreadParams.A04) || this.A0C != modifyThreadParams.A0C || this.A00 != modifyThreadParams.A00 || this.A01 != modifyThreadParams.A01 || !AbstractC29281Ij.A0B(this.A08, modifyThreadParams.A08) || !Objects.equal(this.A05, modifyThreadParams.A05) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0A), modifyThreadParams.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A09, Boolean.valueOf(this.A0D), this.A07, Boolean.valueOf(this.A0F), this.A06, Boolean.valueOf(this.A0E), this.A03, Boolean.valueOf(this.A0B), this.A04, Boolean.valueOf(this.A0C), Long.valueOf(this.A00), Long.valueOf(this.A01), this.A08, this.A05, Boolean.valueOf(this.A0A)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A02, i);
        parcel.writeString(this.A09);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A0E ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeParcelable(this.A04, i);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeLong(this.A00);
        parcel.writeLong(this.A01);
        parcel.writeString(this.A08);
        parcel.writeParcelable(this.A05, i);
        parcel.writeInt(this.A0A ? 1 : 0);
    }
}
