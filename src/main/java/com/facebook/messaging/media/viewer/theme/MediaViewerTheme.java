package com.facebook.messaging.media.viewer.theme;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC22364AkP;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;
import p000X.G2G;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MediaViewerTheme implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(6);
    public int A00;
    public int A01;
    public int A02;
    public Integer A03;

    public MediaViewerTheme(G2G g2g) {
        this.A00 = g2g.A00;
        this.A01 = g2g.A01;
        this.A03 = null;
        this.A02 = g2g.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MediaViewerTheme(Integer num, int i, int i2, int i3) {
        this.A00 = i;
        this.A01 = i2;
        this.A03 = num;
        this.A02 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaViewerTheme) {
                MediaViewerTheme mediaViewerTheme = (MediaViewerTheme) obj;
                if (this.A00 != mediaViewerTheme.A00 || this.A01 != mediaViewerTheme.A01 || !C24750yX.areEqual(this.A03, mediaViewerTheme.A03) || this.A02 != mediaViewerTheme.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, ((this.A00 + 31) * 31) + this.A01) * 31) + this.A02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        parcel.writeInt(this.A01);
        parcel.writeInt(AbstractC22364AkP.A01(parcel, this.A03));
        parcel.writeInt(this.A02);
    }
}
