package com.facebook.messaging.highlightstab.moments;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.List;
import p000X.AnonymousClass636;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.ECE;
import p000X.ELt;

/* loaded from: classes4.dex */
public final class HighlightsMomentData extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new ELt(49);
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public AnonymousClass636 A0F;
    public CharSequence A0G;
    public Integer A0H;
    public Long A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public List A0S;
    public boolean A0T;
    public int[] A0U;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String strA00;
        C24750yX.A0G(parcel, 0);
        C18N.A1D(parcel, this.A0F);
        parcel.writeString(this.A0O);
        Long l = this.A0I;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        TextUtils.writeToParcel(this.A0G, parcel, i);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0Q);
        parcel.writeString(this.A0P);
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0L);
        parcel.writeString(this.A0M);
        parcel.writeFloat(this.A00);
        parcel.writeInt(this.A0C);
        parcel.writeInt(this.A0A);
        parcel.writeInt(this.A0B);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A01);
        parcel.writeString(this.A0R);
        parcel.writeFloat(this.A06);
        parcel.writeFloat(this.A07);
        parcel.writeFloat(this.A08);
        parcel.writeFloat(this.A05);
        parcel.writeFloat(this.A09);
        switch (this.A0H.intValue()) {
            case 1:
                strA00 = "BLACK";
                break;
            case 2:
                strA00 = "AZURE";
                break;
            case 3:
                strA00 = "TURQUOISE";
                break;
            case 4:
                strA00 = "YELLOW";
                break;
            case 5:
                strA00 = "RED";
                break;
            case 6:
                strA00 = "SALMON";
                break;
            case 7:
                strA00 = "CRANBERRY";
                break;
            case 8:
                strA00 = "VIOLET";
                break;
            case 9:
                strA00 = "DARK_BLUE";
                break;
            case 10:
                strA00 = "SKY_BLUE";
                break;
            case 11:
                strA00 = "LIME";
                break;
            case 12:
                strA00 = "GREEN";
                break;
            case 13:
                strA00 = "ORANGE";
                break;
            case 14:
                strA00 = "PINK";
                break;
            case 15:
                strA00 = "RASPBERRY";
                break;
            case 16:
                strA00 = "BLUE_GRAY";
                break;
            case 17:
                strA00 = "BEIGE";
                break;
            case 18:
                strA00 = "PEACH";
                break;
            case 19:
                strA00 = "MAROON";
                break;
            case 20:
                strA00 = "DARK_BROWN";
                break;
            case 21:
                strA00 = "LIGHT_SILVER";
                break;
            case 22:
                strA00 = "SILVER";
                break;
            case 23:
                strA00 = "GREY";
                break;
            case 24:
                strA00 = "DUSTY_GREY";
                break;
            case 25:
                strA00 = "DOVE_GRAY";
                break;
            case 26:
                strA00 = ECE.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                break;
            case 27:
                strA00 = "ALMOST_BLACK";
                break;
            default:
                strA00 = "WHITE";
                break;
        }
        parcel.writeString(strA00);
        parcel.writeInt(this.A0E);
        parcel.writeInt(this.A0T ? 1 : 0);
        parcel.writeIntArray(this.A0U);
        parcel.writeInt(this.A0D);
        parcel.writeStringList(this.A0S);
    }
}
