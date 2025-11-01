package com.facebook.messaging.communitymessaging.channeljoining.bottomsheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.C29T;
import p000X.C2N6;

/* loaded from: classes6.dex */
public final class ChannelJoiningBottomSheetSubtitleModel implements Parcelable {
    public static volatile C29T A05;
    public static volatile Float A06;
    public static volatile Float A07;
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(10);
    public C29T A00;
    public Float A01;
    public Float A02;
    public String A03;
    public Set A04;

    public float A00() {
        Float f;
        if (this.A04.contains("bottomPadding")) {
            f = this.A01;
        } else {
            if (A06 == null) {
                synchronized (this) {
                    if (A06 == null) {
                        A06 = Float.valueOf(AbstractC22353AkE.A02());
                    }
                }
            }
            f = A06;
        }
        return f.floatValue();
    }

    public float A01() {
        Float f;
        if (this.A04.contains("horizontalPadding")) {
            f = this.A02;
        } else {
            if (A07 == null) {
                synchronized (this) {
                    if (A07 == null) {
                        A07 = Float.valueOf(AbstractC165607oQ.A00());
                    }
                }
            }
            f = A07;
        }
        return f.floatValue();
    }

    public C29T A02() {
        if (this.A04.contains("textStyle")) {
            return this.A00;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = C29T.A09;
                }
            }
        }
        return A05;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChannelJoiningBottomSheetSubtitleModel) {
                ChannelJoiningBottomSheetSubtitleModel channelJoiningBottomSheetSubtitleModel = (ChannelJoiningBottomSheetSubtitleModel) obj;
                if (A00() != channelJoiningBottomSheetSubtitleModel.A00() || A01() != channelJoiningBottomSheetSubtitleModel.A01() || !C24750yX.areEqual(this.A03, channelJoiningBottomSheetSubtitleModel.A03) || A02() != channelJoiningBottomSheetSubtitleModel.A02()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, ((Float.floatToIntBits(A00()) + 31) * 31) + Float.floatToIntBits(A01()));
        return (iA04 * 31) + AbstractC165647oU.A08(A02());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Float f = this.A01;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
        Float f2 = this.A02;
        if (f2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f2.floatValue());
        }
        parcel.writeString(this.A03);
        C18P.A0x(parcel, this.A00);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A04);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
