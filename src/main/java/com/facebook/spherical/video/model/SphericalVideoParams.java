package com.facebook.spherical.video.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.spherical.model.PanoBounds;
import com.facebook.spherical.video.hotspot.model.HotspotParams;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C51248OoS;
import p000X.EnumC51013OiX;
import p000X.PhL;

/* loaded from: classes10.dex */
public final class SphericalVideoParams implements Parcelable {
    public static volatile Integer A0D;
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(4);
    public double A00;
    public double A01;
    public float A02;
    public float A03;
    public float A04;
    public PanoBounds A05;
    public PhL A06;
    public HotspotParams A07;
    public GuidedTourParams A08;
    public EnumC51013OiX A09;
    public Integer A0A;
    public Set A0B;
    public boolean A0C;

    private Integer A00() {
        if (this.A0B.contains("stereoMode")) {
            return this.A0A;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = C0RG.A00;
                }
            }
        }
        return A0D;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SphericalVideoParams) {
                SphericalVideoParams sphericalVideoParams = (SphericalVideoParams) obj;
                if (this.A09 != sphericalVideoParams.A09 || this.A0C != sphericalVideoParams.A0C || this.A00 != sphericalVideoParams.A00 || !C24750yX.areEqual(this.A08, sphericalVideoParams.A08) || !C24750yX.areEqual(this.A07, sphericalVideoParams.A07) || this.A02 != sphericalVideoParams.A02 || this.A03 != sphericalVideoParams.A03 || this.A04 != sphericalVideoParams.A04 || this.A01 != sphericalVideoParams.A01 || !C24750yX.areEqual(this.A05, sphericalVideoParams.A05) || this.A06 != sphericalVideoParams.A06 || A00() != sphericalVideoParams.A00()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A05, C2N6.A00(this.A01, AbstractC36440HSv.A05(AbstractC36440HSv.A05(AbstractC36440HSv.A05(C2N6.A04(this.A07, C2N6.A04(this.A08, C2N6.A00(this.A00, C2N6.A02(AbstractC165647oU.A08(this.A09) + 31, this.A0C)))), this.A02), this.A03), this.A04))) * 31) + AbstractC165647oU.A08(this.A06);
        Integer numA00 = A00();
        return (iA04 * 31) + (numA00 != null ? numA00.intValue() : -1);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A09);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeDouble(this.A00);
        C18P.A0w(parcel, this.A08, i);
        HotspotParams hotspotParams = this.A07;
        if (hotspotParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            hotspotParams.writeToParcel(parcel, i);
        }
        parcel.writeFloat(this.A02);
        parcel.writeFloat(this.A03);
        parcel.writeFloat(this.A04);
        parcel.writeDouble(this.A01);
        PanoBounds panoBounds = this.A05;
        if (panoBounds == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            panoBounds.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A06);
        C18P.A0y(parcel, this.A0A);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
