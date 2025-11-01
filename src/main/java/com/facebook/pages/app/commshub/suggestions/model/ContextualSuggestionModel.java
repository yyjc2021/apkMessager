package com.facebook.pages.app.commshub.suggestions.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.ECE;
import p000X.L8J;
import p000X.MII;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ContextualSuggestionModel implements Parcelable {
    public static volatile MII A0D;
    public static final Parcelable.Creator CREATOR = L8J.A00(30);
    public MII A00;
    public ContextualSuggestionActionExtraModel A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Set A0C;

    public ContextualSuggestionModel(MII mii, ContextualSuggestionActionExtraModel contextualSuggestionActionExtraModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Set set) {
        this.A01 = contextualSuggestionActionExtraModel;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A05 = str4;
        this.A06 = str5;
        this.A07 = str6;
        this.A08 = str7;
        this.A09 = str8;
        this.A00 = mii;
        this.A0A = str9;
        this.A0B = str10;
        this.A0C = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public MII A00() {
        if (this.A0C.contains(ECE.A00(706))) {
            return this.A00;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = MII.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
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
            if (obj instanceof ContextualSuggestionModel) {
                ContextualSuggestionModel contextualSuggestionModel = (ContextualSuggestionModel) obj;
                if (!C24750yX.areEqual(this.A01, contextualSuggestionModel.A01) || !C24750yX.areEqual(this.A02, contextualSuggestionModel.A02) || !C24750yX.areEqual(this.A03, contextualSuggestionModel.A03) || !C24750yX.areEqual(this.A04, contextualSuggestionModel.A04) || !C24750yX.areEqual(this.A05, contextualSuggestionModel.A05) || !C24750yX.areEqual(this.A06, contextualSuggestionModel.A06) || !C24750yX.areEqual(this.A07, contextualSuggestionModel.A07) || !C24750yX.areEqual(this.A08, contextualSuggestionModel.A08) || !C24750yX.areEqual(this.A09, contextualSuggestionModel.A09) || A00() != contextualSuggestionModel.A00() || !C24750yX.areEqual(this.A0A, contextualSuggestionModel.A0A) || !C24750yX.areEqual(this.A0B, contextualSuggestionModel.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, C2N6.A04(this.A0A, (C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))))))))) * 31) + AbstractC165647oU.A08(A00())));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0w(parcel, this.A01, i);
        C18P.A10(parcel, this.A02);
        C18P.A10(parcel, this.A03);
        C18P.A10(parcel, this.A04);
        C18P.A10(parcel, this.A05);
        C18P.A10(parcel, this.A06);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A0x(parcel, this.A00);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0C);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
