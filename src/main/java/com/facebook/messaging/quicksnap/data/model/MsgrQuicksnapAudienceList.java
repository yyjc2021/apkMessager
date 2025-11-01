package com.facebook.messaging.quicksnap.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22359AkK;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C47R;
import p000X.EGL;
import p000X.HHS;
import p000X.HHT;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes7.dex */
public final class MsgrQuicksnapAudienceList extends C0JW implements Parcelable {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public boolean A05;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator CREATOR = EGL.A00(41);
    public static final C47R[] A06 = {null, new C2WP(HHS.A00), null, null, null, null};

    public final class Companion {
        public final C47R serializer() {
            return HHT.A00;
        }
    }

    @NeverInline
    public MsgrQuicksnapAudienceList(String str, String str2, String str3, String str4, List list, boolean z) {
        AbstractC93764aE.A0k(1, str, str2, str3);
        this.A02 = str;
        this.A04 = list;
        this.A00 = str2;
        this.A03 = str3;
        this.A05 = z;
        this.A01 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MsgrQuicksnapAudienceList) {
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = (MsgrQuicksnapAudienceList) obj;
                if (!C24750yX.areEqual(this.A02, msgrQuicksnapAudienceList.A02) || !C24750yX.areEqual(this.A04, msgrQuicksnapAudienceList.A04) || !C24750yX.areEqual(this.A00, msgrQuicksnapAudienceList.A00) || !C24750yX.areEqual(this.A03, msgrQuicksnapAudienceList.A03) || this.A05 != msgrQuicksnapAudienceList.A05 || !C24750yX.areEqual(this.A01, msgrQuicksnapAudienceList.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A00, AnonymousClass002.A03(this.A04, AbstractC93734aB.A03(this.A02)))), this.A05) + C18P.A05(this.A01);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A02);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A04);
        while (itA12.hasNext()) {
            ((MsgrQuicksnapAudience) itA12.next()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.A00);
        parcel.writeString(this.A03);
        parcel.writeInt(this.A05 ? 1 : 0);
        parcel.writeString(this.A01);
    }
}
