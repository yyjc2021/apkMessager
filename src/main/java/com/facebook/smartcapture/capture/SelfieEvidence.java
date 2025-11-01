package com.facebook.smartcapture.capture;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50866Og1;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.ECI;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SelfieEvidence implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(76);
    public ImmutableList A00;
    public Float A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public Long A05;
    public String A06;
    public String A07;

    public SelfieEvidence(Parcel parcel) {
        if (ECI.A03(parcel, this) == 0) {
            this.A06 = null;
        } else {
            this.A06 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A00 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            for (int i2 = 0; i2 < i; i2++) {
                AbstractC50863Ofy.A1J(parcel, arrayListA0u);
            }
            this.A00 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = AbstractC44811L6q.A0R(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = AbstractC93744aC.A0W(parcel);
        }
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = C18O.A0a(parcel);
        }
        this.A04 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SelfieEvidence) {
                SelfieEvidence selfieEvidence = (SelfieEvidence) obj;
                if (!C24750yX.areEqual(this.A06, selfieEvidence.A06) || !C24750yX.areEqual(this.A00, selfieEvidence.A00) || !C24750yX.areEqual(this.A02, selfieEvidence.A02) || !C24750yX.areEqual(this.A01, selfieEvidence.A01) || !C24750yX.areEqual(this.A03, selfieEvidence.A03) || !C24750yX.areEqual(this.A07, selfieEvidence.A07) || !C24750yX.areEqual(this.A05, selfieEvidence.A05) || !C24750yX.areEqual(this.A04, selfieEvidence.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A05, C2N6.A04(this.A07, C2N6.A04(this.A03, C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A04(this.A00, C2N6.A03(this.A06))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A06);
        ImmutableList immutableList = this.A00;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        C18P.A0y(parcel, this.A02);
        AbstractC50866Og1.A13(parcel, this.A01);
        C18P.A0y(parcel, this.A03);
        C18P.A10(parcel, this.A07);
        C18P.A0z(parcel, this.A05);
        Integer num = this.A04;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            AbstractC44814L6t.A16(parcel, num);
        }
    }
}
