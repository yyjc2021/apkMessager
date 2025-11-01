package com.facebook.messaging.nativepagereply.keyboard.topsheet.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EIV;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BusinessInboxComposerTopSheetOpenParams implements Parcelable, ComposerTopSheetOpenParams {
    public static final Parcelable.Creator CREATOR = EIV.A00(35);
    public String A00;
    public String A01;
    public String A02;

    public BusinessInboxComposerTopSheetOpenParams(String str, String str2, String str3) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        if ((str3 == null || str3.length() == 0) && (str2 == null || str2.length() == 0)) {
            throw C18N.A0k();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BusinessInboxComposerTopSheetOpenParams) {
                BusinessInboxComposerTopSheetOpenParams businessInboxComposerTopSheetOpenParams = (BusinessInboxComposerTopSheetOpenParams) obj;
                if (!C24750yX.areEqual(this.A00, businessInboxComposerTopSheetOpenParams.A00) || !C24750yX.areEqual(this.A01, businessInboxComposerTopSheetOpenParams.A01) || !C24750yX.areEqual(this.A02, businessInboxComposerTopSheetOpenParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A00);
        C18P.A10(parcel, this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
