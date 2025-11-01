package com.facebook.xapp.messaging.msys.threadsummary.metadata.ccdeprecationcomposerblockmetadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AnonymousClass289;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4M6;
import p000X.InterfaceC876546f;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class CcDeprecationComposerBlockMetadata extends C0JW implements Parcelable, InterfaceC876546f {
    public static final AnonymousClass289 A06;
    public static final Parcelable.Creator CREATOR = new C4M6(24);
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A06 = new AnonymousClass289(CcDeprecationComposerBlockMetadata.class, null);
    }

    public CcDeprecationComposerBlockMetadata(String str, String str2, String str3, String str4, String str5, String str6) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A05 = str6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CcDeprecationComposerBlockMetadata) {
                CcDeprecationComposerBlockMetadata ccDeprecationComposerBlockMetadata = (CcDeprecationComposerBlockMetadata) obj;
                if (!C24750yX.areEqual(this.A00, ccDeprecationComposerBlockMetadata.A00) || !C24750yX.areEqual(this.A01, ccDeprecationComposerBlockMetadata.A01) || !C24750yX.areEqual(this.A02, ccDeprecationComposerBlockMetadata.A02) || !C24750yX.areEqual(this.A03, ccDeprecationComposerBlockMetadata.A03) || !C24750yX.areEqual(this.A04, ccDeprecationComposerBlockMetadata.A04) || !C24750yX.areEqual(this.A05, ccDeprecationComposerBlockMetadata.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((((((((C18P.A05(this.A00) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31;
        String str = this.A05;
        return iA05 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
        parcel.writeString(this.A04);
        parcel.writeString(this.A05);
    }
}
