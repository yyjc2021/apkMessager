package com.meta.metaai.shared.nux.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AbstractC36440HSv;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C42123Jvq;

/* loaded from: classes8.dex */
public final class MetaAINuxUiConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = C42123Jvq.A00(82);
    public final String A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    public MetaAINuxUiConfig(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A01 = z;
        this.A00 = str;
        this.A04 = z2;
        this.A02 = z3;
        this.A03 = z4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAINuxUiConfig) {
                MetaAINuxUiConfig metaAINuxUiConfig = (MetaAINuxUiConfig) obj;
                if (this.A01 != metaAINuxUiConfig.A01 || !C24750yX.areEqual(this.A00, metaAINuxUiConfig.A00) || this.A04 != metaAINuxUiConfig.A04 || this.A02 != metaAINuxUiConfig.A02 || this.A03 != metaAINuxUiConfig.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00)) * 31, this.A04), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAINuxUiConfig(forceDarkMode=");
        sbA0k.append(this.A01);
        sbA0k.append(", nuxHeader=");
        sbA0k.append(this.A00);
        sbA0k.append(", shouldShowHeader=");
        sbA0k.append(this.A04);
        sbA0k.append(", isEdgeToEdge=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldShowFooterText=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeString(this.A00);
        parcel.writeInt(this.A04 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
    }

    public MetaAINuxUiConfig() {
        this(null, false, true, false, true);
    }
}
