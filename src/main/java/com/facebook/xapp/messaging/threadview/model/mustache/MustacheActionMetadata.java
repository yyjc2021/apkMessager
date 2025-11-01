package com.facebook.xapp.messaging.threadview.model.mustache;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.secure.strictmodedi.StrictModeDI;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C0JW;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C36455HTq;
import p000X.InterfaceC118405he;

/* loaded from: classes5.dex */
public final class MustacheActionMetadata extends C0JW implements Parcelable, InterfaceC118405he {
    public static final Parcelable.Creator CREATOR = new C36455HTq(77);
    public final String A00;
    public final String A01;
    public final Integer A02;

    public MustacheActionMetadata(String str, Integer num, String str2) {
        C18P.A1J(str, num);
        this.A01 = str;
        this.A00 = str2;
        this.A02 = num;
    }

    public static String A00(Integer num) {
        return 1 - num.intValue() != 0 ? "NONE" : "XMA_WEB_URL";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MustacheActionMetadata) {
                MustacheActionMetadata mustacheActionMetadata = (MustacheActionMetadata) obj;
                if (!C24750yX.areEqual(this.A01, mustacheActionMetadata.A01) || !C24750yX.areEqual(this.A00, mustacheActionMetadata.A00) || this.A02 != mustacheActionMetadata.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AbstractC93734aB.A03(this.A01) + C18P.A05(this.A00)) * 31;
        Integer num = this.A02;
        return iA03 + C18Q.A03(num, A00(num));
    }

    public String toString() {
        String str = this.A01;
        String str2 = this.A00;
        Integer num = this.A02;
        return AbstractC10760Rg.A14("MustacheActionMetadata(title=", str, ", actionUrl=", str2, ", ctaType=", num != null ? A00(num) : StrictModeDI.empty, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A01);
        parcel.writeString(this.A00);
        parcel.writeString(A00(this.A02));
    }
}
