package com.facebook.messaging.model.messages;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import p000X.AbstractC40221pF;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CR;
import p000X.C1CS;
import p000X.C2LF;
import p000X.C2MA;
import p000X.C51T;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ParticipantInfo implements Parcelable {
    public static final AbstractC40221pF A0R;
    public static final Comparator A0S;
    public static final Parcelable.Creator CREATOR;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final long A07;
    public final C1CR A08;
    public final SecretString A09;
    public final SecretString A0A;
    public final SecretString A0B;
    public final SecretString A0C;
    public final SecretString A0D;
    public final SecretString A0E;
    public final C2MA A0F;
    public final UserKey A0G;
    public final WorkUserForeignEntityInfo A0H;
    public final Capabilities A0I;
    public final C1CS A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;

    static {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        if (comparator == null) {
            Preconditions.checkNotNull(comparator);
            throw C0RU.createAndThrow();
        }
        A0R = AbstractC40221pF.A00(comparator).A02();
        A0S = new Comparator() { // from class: X.2MD
            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                ParticipantInfo participantInfo = (ParticipantInfo) obj;
                ParticipantInfo participantInfo2 = (ParticipantInfo) obj2;
                AbstractC40221pF abstractC40221pF = ParticipantInfo.A0R;
                int iCompare = abstractC40221pF.compare(participantInfo.A0A.A00, participantInfo2.A0A.A00);
                return iCompare == 0 ? abstractC40221pF.compare(participantInfo.A0G.f3830id, participantInfo2.A0G.f3830id) : iCompare;
            }
        };
        CREATOR = new C61592qo(33);
    }

    public ParticipantInfo(Parcel parcel) {
        Parcelable parcelableA07 = C18O.A07(parcel, SecretString.class);
        Preconditions.checkNotNull(parcelableA07);
        this.A09 = (SecretString) parcelableA07;
        Parcelable parcelableA072 = C18O.A07(parcel, SecretString.class);
        Preconditions.checkNotNull(parcelableA072);
        this.A0B = (SecretString) parcelableA072;
        this.A0K = parcel.readString();
        Parcelable parcelableA073 = C18O.A07(parcel, SecretString.class);
        Preconditions.checkNotNull(parcelableA073);
        this.A0D = (SecretString) parcelableA073;
        Parcelable parcelableA074 = C18O.A07(parcel, SecretString.class);
        Preconditions.checkNotNull(parcelableA074);
        this.A0A = (SecretString) parcelableA074;
        UserKey userKeyA02 = UserKey.A02(parcel.readString());
        Preconditions.checkNotNull(userKeyA02, "Attempting to create ParticipantInfo with a null UserKey");
        this.A0G = userKeyA02;
        this.A0N = C51T.A0L(parcel);
        String string = parcel.readString();
        Preconditions.checkNotNull(string);
        this.A08 = C1CR.valueOf(string);
        this.A0H = (WorkUserForeignEntityInfo) C18O.A07(parcel, WorkUserForeignEntityInfo.class);
        this.A0P = C51T.A0L(parcel);
        String string2 = parcel.readString();
        Preconditions.checkNotNull(string2);
        this.A0F = C2MA.valueOf(string2);
        this.A0J = C2LF.A00(C51T.A07(parcel));
        this.A01 = parcel.readInt();
        this.A00 = parcel.readInt();
        this.A07 = parcel.readLong();
        this.A0E = (SecretString) C18O.A07(parcel, SecretString.class);
        this.A0C = (SecretString) C18O.A07(parcel, SecretString.class);
        this.A04 = parcel.readLong();
        this.A03 = parcel.readLong();
        long j = parcel.readLong();
        this.A05 = j;
        long j2 = parcel.readLong();
        this.A06 = j2;
        this.A0I = Capabilities.A01.A03(new long[]{j, j2});
        this.A0O = C51T.A0L(parcel);
        this.A0Q = C51T.A0L(parcel);
        this.A0M = parcel.readString();
        this.A02 = parcel.readInt();
        this.A0L = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                ParticipantInfo participantInfo = (ParticipantInfo) obj;
                if (Objects.equal(this.A09, participantInfo.A09) && Objects.equal(this.A0B, participantInfo.A0B) && Objects.equal(this.A0K, participantInfo.A0K) && Objects.equal(this.A0A, participantInfo.A0A) && Objects.equal(this.A0D, participantInfo.A0D) && Objects.equal(this.A0G, participantInfo.A0G) && Objects.equal(this.A0E, participantInfo.A0E) && Objects.equal(this.A0C, participantInfo.A0C) && this.A0N == participantInfo.A0N && this.A08 == participantInfo.A08 && this.A0H == participantInfo.A0H && this.A0P == participantInfo.A0P && this.A0F == participantInfo.A0F && this.A0J == participantInfo.A0J && this.A01 == participantInfo.A01 && this.A00 == participantInfo.A00 && this.A07 == participantInfo.A07) {
                    long j = this.A04;
                    if (j != j || this.A03 != participantInfo.A03 || this.A05 != participantInfo.A05 || this.A06 != participantInfo.A06 || this.A0O != participantInfo.A0O || this.A0Q != participantInfo.A0Q || !Objects.equal(this.A0M, participantInfo.A0M) || this.A02 != participantInfo.A02 || !Objects.equal(this.A0L, participantInfo.A0L)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        UserKey userKey = this.A0G;
        if (userKey != null) {
            return userKey.hashCode();
        }
        return 0;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(ParticipantInfo.class);
        stringHelper.add("userKey", this.A0G.A04());
        stringHelper.add("name", this.A0A);
        stringHelper.add("emailAddress", this.A09);
        stringHelper.add("phoneNumber", this.A0B);
        stringHelper.add("smsParticipantFbid", this.A0K);
        stringHelper.add("username", this.A0D);
        stringHelper.add("isCommerce", this.A0N);
        stringHelper.add("messagingActorType", this.A08.name());
        stringHelper.add("workUserForeignEntityInfo", this.A0H);
        stringHelper.add("isPseudoBlockedByViewer", this.A0P);
        stringHelper.add("blockedByViewerStatus", this.A0F);
        stringHelper.add("restrictionType", this.A0J);
        stringHelper.add("msysContactPK", this.A07);
        stringHelper.add("usernameForProfile", this.A0E);
        stringHelper.add("communityChannelBadges", this.A04);
        stringHelper.add("badgeId", this.A03);
        stringHelper.add("contactCapabilities1", this.A05);
        stringHelper.add("contactCapabilities2", this.A06);
        stringHelper.add("isMSplitUser", this.A0O);
        stringHelper.add("isSpectraUser", this.A0Q);
        stringHelper.add("thirdPartyAppName", this.A0M);
        stringHelper.add("thirdPartyAppId", this.A02);
        stringHelper.add("thirdPartyAppIconUrl", this.A0L);
        return stringHelper.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.A09, i);
        parcel.writeParcelable(this.A0B, i);
        parcel.writeString(this.A0K);
        parcel.writeParcelable(this.A0D, i);
        parcel.writeParcelable(this.A0A, i);
        parcel.writeString(this.A0G.A04());
        parcel.writeInt(this.A0N ? 1 : 0);
        C18N.A1D(parcel, this.A08);
        parcel.writeParcelable(this.A0H, i);
        parcel.writeInt(this.A0P ? 1 : 0);
        C18N.A1D(parcel, this.A0F);
        C51T.A0G(parcel, this.A0J.dbValue);
        parcel.writeInt(this.A01);
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A07);
        parcel.writeParcelable(this.A0E, i);
        parcel.writeParcelable(this.A0C, i);
        parcel.writeLong(this.A04);
        parcel.writeLong(this.A03);
        parcel.writeLong(this.A05);
        parcel.writeLong(this.A06);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeString(this.A0M);
        parcel.writeInt(this.A02);
        parcel.writeString(this.A0L);
    }

    public ParticipantInfo(User user) {
        String str;
        String str2;
        this.A0G = user.A0n;
        this.A0A = new SecretString(user.A0a.A00());
        this.A09 = new SecretString(user.A07());
        if (user.A03() != null) {
            str = user.A03().A04;
        } else {
            str = null;
        }
        this.A0B = new SecretString(str);
        User user2 = user.A0i;
        if (user2 != null) {
            str2 = user2.A17;
        } else {
            str2 = null;
        }
        this.A0K = str2;
        this.A0N = user.A1e;
        this.A08 = user.A0X;
        this.A0D = new SecretString(user.A1S);
        this.A0H = user.A0p;
        this.A0P = user.A2F;
        this.A0F = user.A02();
        this.A0J = user.A0s;
        this.A01 = user.A0C;
        this.A00 = user.A0B;
        this.A07 = user.A0U;
        this.A0E = new SecretString(user.A1T);
        this.A0C = null;
        this.A04 = 0L;
        this.A03 = 0L;
        long j = user.A0N;
        this.A05 = j;
        long j2 = user.A0O;
        this.A06 = j2;
        this.A0I = Capabilities.A01.A03(new long[]{j, j2});
        this.A0O = user.A05;
        this.A0Q = user.A07;
        this.A0M = user.A1R;
        this.A02 = user.A0K;
        this.A0L = user.A1Q;
    }

    public ParticipantInfo(C1CR c1cr, C2MA c2ma, UserKey userKey, WorkUserForeignEntityInfo workUserForeignEntityInfo, C1CS c1cs, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, int i3, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4) {
        if (userKey != null) {
            this.A0G = userKey;
            this.A0A = new SecretString(str);
            this.A09 = new SecretString(str2);
            this.A0B = new SecretString(str3);
            this.A0K = str4;
            this.A0D = new SecretString(str5);
            this.A0N = z;
            if (c1cr != null) {
                this.A08 = c1cr;
                this.A0H = workUserForeignEntityInfo;
                this.A0P = z2;
                if (c2ma != null) {
                    this.A0F = c2ma;
                    this.A0J = c1cs;
                    this.A01 = i;
                    this.A00 = i2;
                    this.A07 = j;
                    this.A0E = new SecretString(str6);
                    this.A0C = new SecretString(str7);
                    this.A04 = j2;
                    this.A03 = j3;
                    this.A05 = j4;
                    this.A06 = j5;
                    this.A0I = Capabilities.A01.A03(new long[]{j4, j5});
                    this.A0O = z3;
                    this.A0Q = z4;
                    this.A0M = str8;
                    this.A02 = i3;
                    this.A0L = str9;
                    return;
                }
                Preconditions.checkNotNull(c2ma, "Attempting to create ParticipantInfo with a null BlockedByViewerStatus");
            } else {
                Preconditions.checkNotNull(c1cr, "Attempting to create ParticipantInfo with a null MessagingActorType");
            }
        } else {
            Preconditions.checkNotNull(userKey, "Attempting to create ParticipantInfo with a null UserKey");
        }
        throw C0RU.createAndThrow();
    }
}
