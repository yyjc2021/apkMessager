package com.facebook.messaging.integrity.frx.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECK;
import p000X.ELt;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class AdditionalActionsPage implements Parcelable {
    public static volatile ProactiveWarningAdditionalActionsPageConfig A0E;
    public static volatile Integer A0F;
    public static final Parcelable.Creator CREATOR = ELt.A00(57);
    public ProactiveWarningAdditionalActionsPageConfig A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;
    public boolean A0C;
    public boolean A0D;

    public AdditionalActionsPage(ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Set set, boolean z, boolean z2) {
        this.A05 = str;
        this.A06 = str2;
        C2N6.A07(immutableList, "additionalActions");
        this.A01 = immutableList;
        C2N6.A07(immutableList2, "customButtons");
        this.A02 = immutableList2;
        this.A07 = str3;
        this.A03 = immutableList3;
        this.A04 = num;
        this.A00 = proactiveWarningAdditionalActionsPageConfig;
        this.A0C = z;
        this.A0D = z2;
        this.A08 = str4;
        this.A09 = str5;
        this.A0A = str6;
        this.A0B = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00() {
        Integer num;
        if (this.A0B.contains("pageTitleResId")) {
            num = this.A04;
        } else {
            if (A0F == null) {
                synchronized (this) {
                    if (A0F == null) {
                        A0F = 2132026206;
                    }
                }
            }
            num = A0F;
        }
        return num.intValue();
    }

    public ProactiveWarningAdditionalActionsPageConfig A01() {
        if (this.A0B.contains("proactiveWarningPageConfig")) {
            return this.A00;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = new ProactiveWarningAdditionalActionsPageConfig();
                    proactiveWarningAdditionalActionsPageConfig.A00 = null;
                    proactiveWarningAdditionalActionsPageConfig.A01 = null;
                    proactiveWarningAdditionalActionsPageConfig.A02 = false;
                    proactiveWarningAdditionalActionsPageConfig.A03 = false;
                    proactiveWarningAdditionalActionsPageConfig.A04 = false;
                    proactiveWarningAdditionalActionsPageConfig.A05 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0E = proactiveWarningAdditionalActionsPageConfig;
                }
            }
        }
        return A0E;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AdditionalActionsPage) {
                AdditionalActionsPage additionalActionsPage = (AdditionalActionsPage) obj;
                if (!C24750yX.areEqual(this.A05, additionalActionsPage.A05) || !C24750yX.areEqual(this.A06, additionalActionsPage.A06) || !C24750yX.areEqual(this.A01, additionalActionsPage.A01) || !C24750yX.areEqual(this.A02, additionalActionsPage.A02) || !C24750yX.areEqual(this.A07, additionalActionsPage.A07) || !C24750yX.areEqual(this.A03, additionalActionsPage.A03) || A00() != additionalActionsPage.A00() || !C24750yX.areEqual(A01(), additionalActionsPage.A01()) || this.A0C != additionalActionsPage.A0C || this.A0D != additionalActionsPage.A0D || !C24750yX.areEqual(this.A08, additionalActionsPage.A08) || !C24750yX.areEqual(this.A09, additionalActionsPage.A09) || !C24750yX.areEqual(this.A0A, additionalActionsPage.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A02(C2N6.A02(C2N6.A04(A01(), (C2N6.A04(this.A03, C2N6.A04(this.A07, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A04(this.A06, C2N6.A03(this.A05)))))) * 31) + A00()), this.A0C), this.A0D))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A01);
        while (c4ggA0a.hasNext()) {
            parcel.writeParcelable((AdditionalAction) c4ggA0a.next(), i);
        }
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A02);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((CustomButton) c4ggA0a2.next(), i);
        }
        C18P.A10(parcel, this.A07);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                parcel.writeParcelable((InfoItem) c4ggA16.next(), i);
            }
        }
        C18P.A0y(parcel, this.A04);
        C18P.A0w(parcel, this.A00, i);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
