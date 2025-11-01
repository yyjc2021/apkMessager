package com.facebook.p116ui.media.attachments.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.C24750yX;
import p000X.C51248OoS;
import p000X.C53509QKu;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class MediaUploadResult implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(61);
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public byte[] A0H;

    public MediaUploadResult(C53509QKu c53509QKu) {
        this.A00 = -1.0d;
        this.A08 = c53509QKu.A05;
        this.A0H = null;
        this.A07 = null;
        this.A05 = 0L;
        this.A01 = c53509QKu.A01;
        this.A02 = c53509QKu.A02;
        this.A04 = c53509QKu.A03;
        this.A0F = c53509QKu.A0A;
        this.A0G = c53509QKu.A0B;
        this.A03 = 0;
        this.A06 = c53509QKu.A04;
        this.A0E = c53509QKu.A09;
        this.A0D = false;
        this.A0A = c53509QKu.A07;
        this.A09 = c53509QKu.A06;
        this.A0C = false;
        this.A0B = c53509QKu.A08;
        this.A00 = c53509QKu.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                MediaUploadResult mediaUploadResult = (MediaUploadResult) obj;
                if (this.A08 != mediaUploadResult.A08 || !C24750yX.areEqual(this.A0H, mediaUploadResult.A0H) || this.A07 != mediaUploadResult.A07 || this.A05 != mediaUploadResult.A05 || this.A01 != mediaUploadResult.A01 || this.A02 != mediaUploadResult.A02 || this.A04 != mediaUploadResult.A04 || this.A0F != mediaUploadResult.A0F || this.A0G != mediaUploadResult.A0G || this.A03 != mediaUploadResult.A03 || this.A06 != mediaUploadResult.A06 || this.A0E != mediaUploadResult.A0E || this.A0D != mediaUploadResult.A0D || this.A0A != mediaUploadResult.A0A || this.A09 != mediaUploadResult.A09 || this.A0C != mediaUploadResult.A0C || this.A0B != mediaUploadResult.A0B || this.A00 != mediaUploadResult.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A08, this.A0H, this.A07, Long.valueOf(this.A05), Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A04), Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0D), Integer.valueOf(this.A03), this.A06, Boolean.valueOf(this.A0E), this.A0A, this.A09, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0B), Double.valueOf(this.A00)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A08);
        parcel.writeValue(this.A0H);
        parcel.writeString(this.A07);
        parcel.writeLong(this.A05);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeDouble(this.A00);
        parcel.writeString(String.valueOf(this.A0F));
        parcel.writeString(String.valueOf(this.A0G));
        parcel.writeString(String.valueOf(this.A03));
        parcel.writeString(this.A06);
        parcel.writeString(String.valueOf(this.A0E));
        parcel.writeString(String.valueOf(this.A0D));
        parcel.writeString(this.A0A);
        parcel.writeString(this.A09);
        parcel.writeString(String.valueOf(this.A0C));
    }

    public MediaUploadResult(String str) {
        this.A00 = -1.0d;
        this.A08 = str;
        this.A0H = null;
        this.A07 = null;
        this.A01 = 0;
        this.A02 = 0;
        this.A04 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
