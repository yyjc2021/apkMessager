package com.facebook.messaging.montage.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.List;
import p000X.C0RU;
import p000X.C18O;
import p000X.C4G6;
import p000X.C51T;
import p000X.C61592qo;
import p000X.EnumC54922cc;

/* loaded from: classes2.dex */
public final class MontageCard implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C61592qo(49);
    public ContentAppAttribution A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;

    @Deprecated
    public final Message A06;
    public final EnumC54922cc A07;
    public final MontageUser A08;
    public final MontageAttributionData A09;
    public final MontageMetadata A0A;
    public final ImmutableList A0B;
    public final ImmutableList A0C;
    public final ImmutableList A0D;
    public final ImmutableMap A0E;
    public final Long A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final ImmutableList A0S;
    public final C4G6 A0T;

    public MontageCard(Parcel parcel) {
        Enum enumA06 = C51T.A06(parcel, EnumC54922cc.class);
        Preconditions.checkNotNull(enumA06);
        this.A07 = (EnumC54922cc) enumA06;
        boolean zA0L = C51T.A0L(parcel);
        this.A0O = zA0L;
        boolean zA0L2 = C51T.A0L(parcel);
        this.A0N = zA0L2;
        Message message = (Message) C18O.A07(parcel, Message.class);
        this.A06 = message;
        if (!zA0L && !zA0L2) {
            Preconditions.checkNotNull(message);
        }
        this.A08 = (MontageUser) C18O.A07(parcel, MontageUser.class);
        this.A03 = parcel.readLong();
        this.A01 = parcel.readInt();
        String string = parcel.readString();
        Preconditions.checkNotNull(string);
        this.A0G = string;
        this.A05 = parcel.readLong();
        HashMultimap hashMultimap = new HashMultimap();
        C51T.A0C(parcel, hashMultimap);
        this.A0T = ImmutableListMultimap.A02(hashMultimap);
        this.A0J = parcel.readString();
        this.A0I = parcel.readString();
        this.A0S = C51T.A00(parcel, MontageFeedbackOverlay.CREATOR);
        this.A0A = (MontageMetadata) C18O.A07(parcel, MontageMetadata.class);
        this.A09 = (MontageAttributionData) C18O.A07(parcel, MontageAttributionData.class);
        this.A0B = C51T.A00(parcel, Attachment.CREATOR);
        this.A0C = C51T.A00(parcel, MediaResource.CREATOR);
        this.A0K = parcel.readString();
        this.A0H = parcel.readString();
        this.A0M = parcel.readString();
        this.A02 = parcel.readInt();
        this.A0F = parcel.readInt() == 1 ? C18O.A0a(parcel) : null;
        this.A0L = parcel.readString();
        this.A00 = (ContentAppAttribution) C18O.A07(parcel, ContentAppAttribution.class);
        this.A0R = C51T.A0L(parcel);
        this.A04 = parcel.readLong();
        this.A0D = C51T.A00(parcel, MontageUser.CREATOR);
        this.A0Q = C51T.A0L(parcel);
        this.A0E = C51T.A04(parcel);
        this.A0P = C51T.A0L(parcel);
    }

    public static boolean A00(List list, List list2) {
        if (list != list2) {
            if (list != null && list2 != null && list.size() == list2.size()) {
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).equals(list2.get(i))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public ImmutableList A01() {
        ImmutableList immutableList = this.A0B;
        return immutableList == null ? ImmutableList.builder().build() : immutableList;
    }

    public ImmutableList A02() {
        ImmutableList immutableList = this.A0C;
        return immutableList == null ? ImmutableList.builder().build() : immutableList;
    }

    public ImmutableList A03() {
        ImmutableList immutableList = this.A0S;
        return immutableList == null ? ImmutableList.builder().build() : immutableList;
    }

    public C4G6 A04() {
        C4G6 c4g6 = this.A0T;
        return c4g6 == null ? ImmutableListMultimap.A00() : c4g6;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return hashCode();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                MontageCard montageCard = (MontageCard) obj;
                if (this.A07 != montageCard.A07 || !Objects.equal(this.A0G, montageCard.A0G) || this.A05 != montageCard.A05 || this.A03 != montageCard.A03 || this.A01 != montageCard.A01 || !Objects.equal(Integer.valueOf(this.A02), Integer.valueOf(montageCard.A02)) || this.A0R != montageCard.A0R || !Objects.equal(this.A0D, montageCard.A0D) || !Objects.equal(Boolean.valueOf(this.A0Q), Boolean.valueOf(montageCard.A0Q)) || !Objects.equal(Boolean.valueOf(this.A0P), Boolean.valueOf(montageCard.A0P)) || !Objects.equal(this.A0S, montageCard.A0S)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A07, this.A0G, Long.valueOf(this.A05), Long.valueOf(this.A03), Boolean.valueOf(this.A0R), Boolean.valueOf(this.A0Q), this.A0D, Integer.valueOf(this.A01), this.A0S, Boolean.valueOf(this.A0P)});
    }

    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("%s card %s of bucketId %d", this.A07.name(), this.A0G, Long.valueOf(this.A03));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C51T.A0F(parcel, this.A07);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeParcelable(this.A06, i);
        parcel.writeParcelable(this.A08, i);
        parcel.writeLong(this.A03);
        parcel.writeInt(this.A01);
        parcel.writeString(this.A0G);
        parcel.writeLong(this.A05);
        C4G6 c4g6A00 = this.A0T;
        if (c4g6A00 == null) {
            c4g6A00 = ImmutableListMultimap.A00();
            Preconditions.checkNotNull(c4g6A00);
        }
        C51T.A0E(parcel, c4g6A00);
        parcel.writeString(this.A0J);
        parcel.writeString(this.A0I);
        parcel.writeTypedList(this.A0S);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeParcelable(this.A09, i);
        parcel.writeTypedList(this.A0B);
        parcel.writeTypedList(this.A0C);
        parcel.writeString(this.A0K);
        parcel.writeString(this.A0H);
        parcel.writeString(this.A0M);
        parcel.writeInt(this.A02);
        C51T.A0H(parcel, this.A0F);
        parcel.writeString(this.A0L);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A0R ? 1 : 0);
        parcel.writeLong(this.A04);
        parcel.writeTypedList(this.A0D);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeMap(this.A0E);
        parcel.writeInt(this.A0P ? 1 : 0);
    }

    public MontageCard(ContentAppAttribution contentAppAttribution, Message message, EnumC54922cc enumC54922cc, MontageUser montageUser, MontageAttributionData montageAttributionData, MontageMetadata montageMetadata, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, ImmutableMap immutableMap, C4G6 c4g6, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, long j, long j2, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (enumC54922cc != null) {
            this.A0O = z3;
            this.A0N = z4;
            if (!z3 && !z4) {
                Preconditions.checkNotNull(message);
            }
            if (j3 >= 0) {
                this.A07 = enumC54922cc;
                this.A06 = message;
                this.A08 = montageUser;
                this.A03 = j;
                this.A0G = str;
                this.A05 = j2;
                this.A0T = c4g6;
                this.A0J = str2;
                this.A0I = str3;
                this.A0S = immutableList;
                this.A0A = montageMetadata;
                this.A09 = montageAttributionData;
                this.A0B = immutableList2;
                this.A0C = immutableList3;
                this.A0K = str4;
                this.A0H = str5;
                this.A0M = str6;
                this.A02 = i;
                this.A0F = l;
                this.A0L = str7;
                this.A00 = contentAppAttribution;
                this.A04 = j3;
                this.A0R = z;
                this.A0D = immutableList4 == null ? ImmutableList.m410of() : immutableList4;
                this.A0Q = z2;
                this.A0E = immutableMap;
                this.A01 = i2;
                this.A0P = z5;
                return;
            }
            Preconditions.checkArgument(false);
        } else {
            Preconditions.checkNotNull(enumC54922cc);
        }
        throw C0RU.createAndThrow();
    }
}
