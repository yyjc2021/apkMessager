package com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.communitymessaging.model.CommunityCreationStatus;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.AbstractC22359AkK;
import p000X.AbstractC27818D5t;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C22441Alg;
import p000X.C24750yX;
import p000X.Pj8;

/* loaded from: classes6.dex */
public final class CommunityCreationState extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(13);
    public final Pj8 A00;
    public final CommunityCreationStatus A01;
    public final MediaResource A02;
    public final Integer A03;
    public final Long A04;
    public final Long A05;
    public final Long A06;
    public final Long A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final List A0D;
    public final List A0E;
    public final boolean A0F;
    public final Long A0G;

    public CommunityCreationState(Pj8 pj8, CommunityCreationStatus communityCreationStatus, MediaResource mediaResource, Integer num, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, List list, List list2, boolean z) {
        C18P.A1I(str, communityCreationStatus);
        C24750yX.A0G(pj8, 16);
        this.A09 = str;
        this.A01 = communityCreationStatus;
        this.A08 = str2;
        this.A04 = l;
        this.A06 = l2;
        this.A0G = l3;
        this.A0C = str3;
        this.A03 = num;
        this.A0E = list;
        this.A0A = str4;
        this.A02 = mediaResource;
        this.A0D = list2;
        this.A0F = z;
        this.A07 = l4;
        this.A05 = l5;
        this.A00 = pj8;
        this.A0B = str5;
    }

    public static /* synthetic */ CommunityCreationState A00(Pj8 pj8, CommunityCreationState communityCreationState, CommunityCreationStatus communityCreationStatus, MediaResource mediaResource, Integer num, Long l, Long l2, Long l3, Long l4, Long l5, String str, String str2, String str3, String str4, String str5, List list, List list2, int i, boolean z) {
        String str6 = str5;
        Pj8 pj82 = pj8;
        Long l6 = l5;
        Long l7 = l4;
        String str7 = str;
        CommunityCreationStatus communityCreationStatus2 = communityCreationStatus;
        List list3 = list;
        String str8 = str2;
        Long l8 = l;
        boolean z2 = z;
        Long l9 = l2;
        Long l10 = l3;
        String str9 = str3;
        Integer num2 = num;
        String str10 = str4;
        MediaResource mediaResource2 = mediaResource;
        List list4 = list2;
        if ((i & 1) != 0) {
            str7 = communityCreationState.A09;
        }
        if ((i & 2) != 0) {
            communityCreationStatus2 = communityCreationState.A01;
        }
        if ((i & 4) != 0) {
            str8 = communityCreationState.A08;
        }
        if ((i & 8) != 0) {
            l8 = communityCreationState.A04;
        }
        if ((i & 16) != 0) {
            l9 = communityCreationState.A06;
        }
        if ((i & 32) != 0) {
            l10 = communityCreationState.A0G;
        }
        if ((i & 64) != 0) {
            str9 = communityCreationState.A0C;
        }
        if ((i & 128) != 0) {
            num2 = communityCreationState.A03;
        }
        if ((i & 256) != 0) {
            list3 = communityCreationState.A0E;
        }
        if ((i & 512) != 0) {
            str10 = communityCreationState.A0A;
        }
        if ((i & 1024) != 0) {
            mediaResource2 = communityCreationState.A02;
        }
        if ((i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0) {
            list4 = communityCreationState.A0D;
        }
        if ((i & 4096) != 0) {
            z2 = communityCreationState.A0F;
        }
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            l7 = communityCreationState.A07;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0) {
            l6 = communityCreationState.A05;
        }
        if ((i & Constants.LOAD_RESULT_PGO) != 0) {
            pj82 = communityCreationState.A00;
        }
        if ((i & 65536) != 0) {
            str6 = communityCreationState.A0B;
        }
        C24750yX.A0I(str7, communityCreationStatus2);
        AbstractC165617oR.A1X(list4, 11, pj82);
        Long l11 = l9;
        return new CommunityCreationState(pj82, communityCreationStatus2, mediaResource2, num2, l8, l11, l10, l7, l6, str7, str8, str9, str10, str6, list3, list4, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CommunityCreationState) {
                CommunityCreationState communityCreationState = (CommunityCreationState) obj;
                if (!C24750yX.areEqual(this.A09, communityCreationState.A09) || this.A01 != communityCreationState.A01 || !C24750yX.areEqual(this.A08, communityCreationState.A08) || !C24750yX.areEqual(this.A04, communityCreationState.A04) || !C24750yX.areEqual(this.A06, communityCreationState.A06) || !C24750yX.areEqual(this.A0G, communityCreationState.A0G) || !C24750yX.areEqual(this.A0C, communityCreationState.A0C) || this.A03 != communityCreationState.A03 || !C24750yX.areEqual(this.A0E, communityCreationState.A0E) || !C24750yX.areEqual(this.A0A, communityCreationState.A0A) || !C24750yX.areEqual(this.A02, communityCreationState.A02) || !C24750yX.areEqual(this.A0D, communityCreationState.A0D) || this.A0F != communityCreationState.A0F || !C24750yX.areEqual(this.A07, communityCreationState.A07) || !C24750yX.areEqual(this.A05, communityCreationState.A05) || this.A00 != communityCreationState.A00 || !C24750yX.areEqual(this.A0B, communityCreationState.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (((((((((AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A09)) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + C18P.A05(this.A0C)) * 31;
        Integer num = this.A03;
        return AnonymousClass002.A03(this.A00, (((AbstractC56782gY.A01(AnonymousClass002.A03(this.A0D, (((((((iA03 + (num == null ? 0 : C18Q.A03(num, AbstractC27818D5t.A02(num)))) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A02)) * 31), this.A0F) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A0B);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A09);
        parcel.writeParcelable(this.A01, i);
        parcel.writeString(this.A08);
        C18P.A0z(parcel, this.A04);
        C18P.A0z(parcel, this.A06);
        C18P.A0z(parcel, this.A0G);
        parcel.writeString(this.A0C);
        Integer num = this.A03;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(AbstractC27818D5t.A02(num));
        }
        parcel.writeStringList(this.A0E);
        parcel.writeString(this.A0A);
        parcel.writeParcelable(this.A02, i);
        Iterator itA12 = AbstractC22359AkK.A12(parcel, this.A0D);
        while (itA12.hasNext()) {
            ((ChatTemplate) itA12.next()).writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0F ? 1 : 0);
        C18P.A0z(parcel, this.A07);
        C18P.A0z(parcel, this.A05);
        C18N.A1D(parcel, this.A00);
        parcel.writeString(this.A0B);
    }
}
