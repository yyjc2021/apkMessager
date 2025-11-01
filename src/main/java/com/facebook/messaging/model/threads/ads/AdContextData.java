package com.facebook.messaging.model.threads.ads;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.EDQ;
import p000X.GD8;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AdContextData implements Parcelable {
    public static volatile Integer A0F;
    public static final Parcelable.Creator CREATOR = EDQ.A00(61);
    public Uri A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public Set A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public AdContextData(GD8 gd8) {
        this.A02 = gd8.A02;
        ImmutableList immutableList = gd8.A01;
        C2N6.A07(immutableList, "adContextMediaAttachments");
        this.A01 = immutableList;
        this.A03 = gd8.A03;
        this.A04 = gd8.A04;
        this.A05 = gd8.A05;
        this.A06 = gd8.A06;
        this.A0B = gd8.A0B;
        this.A00 = gd8.A00;
        this.A07 = gd8.A07;
        this.A0C = gd8.A0C;
        this.A0D = gd8.A0D;
        this.A0E = gd8.A0E;
        this.A08 = gd8.A08;
        this.A09 = gd8.A09;
        this.A0A = Collections.unmodifiableSet(gd8.A0A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @NeverInline
    public Integer A00() {
        if (this.A0A.contains("adContextInThreadWarningStatus")) {
            return this.A02;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C0RG.A00;
                }
            }
        }
        return A0F;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdContextData) {
                AdContextData adContextData = (AdContextData) obj;
                if (A00() != adContextData.A00() || !C24750yX.areEqual(this.A01, adContextData.A01) || !C24750yX.areEqual(this.A03, adContextData.A03) || !C24750yX.areEqual(this.A04, adContextData.A04) || !C24750yX.areEqual(this.A05, adContextData.A05) || !C24750yX.areEqual(this.A06, adContextData.A06) || this.A0B != adContextData.A0B || !C24750yX.areEqual(this.A00, adContextData.A00) || !C24750yX.areEqual(this.A07, adContextData.A07) || this.A0C != adContextData.A0C || this.A0D != adContextData.A0D || this.A0E != adContextData.A0E || !C24750yX.areEqual(this.A08, adContextData.A08) || !C24750yX.areEqual(this.A09, adContextData.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A07, C2N6.A04(this.A00, C2N6.A02(C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A01, AbstractC165647oU.A09(A00()) + 31))))), this.A0B))), this.A0C), this.A0D), this.A0E)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0y(parcel, this.A02);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AdContextMediaAttachmentData) c4ggA0a.next(), i);
        }
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        parcel.writeInt(this.A0B ? 1 : 0);
        C18P.A0w(parcel, this.A00, i);
        C18P.A10(parcel, this.A07);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0A);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
