package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C48760NRu;

/* loaded from: classes9.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48760NRu.A00(8);
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public Bundle A08;
    public CharSequence A09;
    public List A0A;

    public final class CustomAction implements Parcelable {
        public static final Parcelable.Creator CREATOR = C48760NRu.A00(9);
        public int A00;
        public Bundle A01;
        public CharSequence A02;
        public String A03;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Action:mName='");
            sbA0k.append((Object) this.A02);
            sbA0k.append(", mIcon=");
            sbA0k.append(this.A00);
            sbA0k.append(", mExtras=");
            return AnonymousClass001.A0b(this.A01, sbA0k);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.A03);
            TextUtils.writeToParcel(this.A02, parcel, i);
            parcel.writeInt(this.A00);
            parcel.writeBundle(this.A01);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("PlaybackState {");
        sbA0o.append("state=");
        sbA0o.append(this.A02);
        sbA0o.append(", position=");
        sbA0o.append(this.A06);
        sbA0o.append(", buffered position=");
        sbA0o.append(this.A05);
        sbA0o.append(", speed=");
        sbA0o.append(this.A00);
        sbA0o.append(", updated=");
        sbA0o.append(this.A07);
        sbA0o.append(", actions=");
        sbA0o.append(this.A03);
        sbA0o.append(", error code=");
        sbA0o.append(this.A01);
        sbA0o.append(", error message=");
        sbA0o.append(this.A09);
        sbA0o.append(", custom actions=");
        sbA0o.append(this.A0A);
        sbA0o.append(", active item id=");
        sbA0o.append(this.A04);
        return C18O.A0n(sbA0o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A02);
        parcel.writeLong(this.A06);
        parcel.writeFloat(this.A00);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A03);
        TextUtils.writeToParcel(this.A09, parcel, i);
        parcel.writeTypedList(this.A0A);
        parcel.writeLong(this.A04);
        parcel.writeBundle(this.A08);
        parcel.writeInt(this.A01);
    }
}
