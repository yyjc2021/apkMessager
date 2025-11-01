package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C1CP;
import p000X.C1CR;
import p000X.C24750yX;
import p000X.C55052cz;
import p000X.C61592qo;
import p000X.EnumC27841Bf;

/* loaded from: classes2.dex */
public final class MontageBucketPreview implements Parcelable {
    public static final C55052cz A0H = new C55052cz();
    public static final Parcelable.Creator CREATOR = new C61592qo(48);
    public final int A00;
    public final int A01;
    public final int A02;
    public final MontageBucketKey A03;
    public final MontageCard A04;
    public final User A05;
    public final UserKey A06;
    public final ImmutableList A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final MontageBucketLooperLoggingItem A0E;
    public final String A0F;
    public final String A0G;

    public MontageBucketPreview(MontageBucketKey montageBucketKey, MontageBucketLooperLoggingItem montageBucketLooperLoggingItem, MontageCard montageCard, UserKey userKey, ImmutableList immutableList, Integer num, String str, String str2, String str3, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A08 = str;
        this.A0B = z;
        this.A0D = z2;
        this.A00 = i;
        this.A0E = montageBucketLooperLoggingItem;
        this.A02 = i2;
        this.A0A = z4;
        this.A0F = str2;
        this.A0G = str3;
        this.A06 = userKey;
        C1CP c1cp = new C1CP();
        c1cp.A01(EnumC27841Bf.FACEBOOK, userKey.f3830id);
        c1cp.A20 = false;
        c1cp.A0v = str;
        c1cp.A0P = C1CR.A03;
        c1cp.A0q = num == null ? C0RG.A00 : num;
        c1cp.A0w = str2;
        c1cp.A0y = str3;
        this.A05 = new User(c1cp);
        this.A03 = montageBucketKey;
        this.A04 = montageCard;
        if (immutableList == null) {
            immutableList = ImmutableList.m410of();
            C24750yX.A0C(immutableList);
        }
        this.A07 = immutableList;
        this.A01 = (num == null ? C0RG.A00 : num).intValue();
        if (z2 && z) {
            throw AnonymousClass001.A0P("Can't have unread message for myMontage item");
        }
        this.A0C = z3;
        this.A09 = z5;
    }

    public final boolean A00() {
        return this.A0D && this.A04.A02 == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                MontageBucketPreview montageBucketPreview = (MontageBucketPreview) obj;
                if (this.A0B == montageBucketPreview.A0B && (z = this.A0D) == montageBucketPreview.A0D && this.A0C == montageBucketPreview.A0C && this.A02 == montageBucketPreview.A02 && C24750yX.areEqual(this.A06, montageBucketPreview.A06) && C24750yX.areEqual(this.A03, montageBucketPreview.A03)) {
                    MontageCard montageCard = this.A04;
                    String string = montageCard.toString();
                    MontageCard montageCard2 = montageBucketPreview.A04;
                    if (!C24750yX.areEqual(string, montageCard2.toString()) || !C24750yX.areEqual(this.A07, montageBucketPreview.A07) || !C24750yX.areEqual(this.A08, montageBucketPreview.A08) || !C24750yX.areEqual(this.A0E, montageBucketPreview.A0E) || this.A01 != montageBucketPreview.A01 || this.A0A != montageBucketPreview.A0A || this.A09 != montageBucketPreview.A09 || ((z && (!C24750yX.areEqual(montageCard.A04(), montageCard2.A04()) || montageCard.A07 != montageCard2.A07)) || !C24750yX.areEqual(this.A0F, montageBucketPreview.A0F) || !C24750yX.areEqual(this.A0G, montageBucketPreview.A0G))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06, this.A03, this.A04, this.A07, this.A08, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0D), Integer.valueOf(this.A00), this.A0E, Integer.valueOf(this.A02), Integer.valueOf(this.A01), Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A09), this.A0F, this.A0G});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("userKey", this.A06);
        stringHelper.add("user", this.A05);
        stringHelper.add("montageBucketKey", this.A03);
        stringHelper.add("previewCard", this.A04);
        stringHelper.add("seenByUsers", this.A07);
        stringHelper.add("hasUnreadMessages", this.A0B);
        stringHelper.add("isForMyMontage", this.A0D);
        stringHelper.add("pageNum", this.A00);
        stringHelper.add("montageBucketLooperLoggingItem", this.A0E);
        stringHelper.add("unreadStoriesCount", this.A02);
        stringHelper.add("relation", this.A01);
        stringHelper.add("isBirthdaySpark", this.A0C);
        stringHelper.add("hasPendingStory", this.A0A);
        stringHelper.add("canViewerReply", this.A09);
        return C24750yX.A03(stringHelper);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A06, 0);
        parcel.writeParcelable(this.A03, 0);
        parcel.writeParcelable(this.A04, 0);
        parcel.writeList(this.A07);
        parcel.writeString(this.A08);
        parcel.writeInt(this.A0B ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A00);
        parcel.writeParcelable(this.A0E, 0);
        parcel.writeInt(this.A02);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0A ? 1 : 0);
        parcel.writeInt(this.A09 ? 1 : 0);
        parcel.writeString(this.A0F);
        parcel.writeString(this.A0G);
    }
}
