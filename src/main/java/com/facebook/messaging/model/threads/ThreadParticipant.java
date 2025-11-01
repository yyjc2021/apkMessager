package com.facebook.messaging.model.threads;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2LD;
import p000X.C2ME;
import p000X.C2MG;
import p000X.C2N6;
import p000X.C61592qo;

/* loaded from: classes2.dex */
public final class ThreadParticipant implements Parcelable {
    public static volatile C2MG A0J;
    public static volatile C2LD A0K;
    public static volatile HeterogeneousMap A0L;
    public static volatile Integer A0M;
    public static final Parcelable.Creator CREATOR = new C61592qo(42);
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final ParticipantInfo A05;
    public final C2MG A06;
    public final C2LD A07;
    public final UserKey A08;
    public final HeterogeneousMap A09;
    public final Integer A0A;
    public final String A0B;
    public final String A0C;
    public final Set A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public ThreadParticipant(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A06 = null;
        } else {
            this.A06 = C2MG.values()[parcel.readInt()];
        }
        int iA02 = 0;
        this.A0E = AnonymousClass001.A1P(parcel.readInt(), 1);
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = C0RG.A00(3)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = (UserKey) parcel.readParcelable(classLoaderA0Q);
        }
        this.A0F = C18P.A1T(parcel);
        this.A0G = C18P.A1T(parcel);
        this.A0H = C18P.A1T(parcel);
        this.A0I = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = parcel.readString();
        }
        this.A01 = parcel.readLong();
        this.A02 = parcel.readLong();
        this.A03 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = (HeterogeneousMap) parcel.readParcelable(classLoaderA0Q);
        }
        this.A04 = parcel.readLong();
        this.A05 = (ParticipantInfo) parcel.readParcelable(classLoaderA0Q);
        this.A07 = parcel.readInt() != 0 ? C2LD.values()[parcel.readInt()] : null;
        this.A00 = parcel.readInt();
        this.A0C = C18P.A0j(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i = parcel.readInt();
        while (iA02 < i) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0D = Collections.unmodifiableSet(hashSetA0x);
    }

    public C2MG A00() {
        if (this.A0D.contains("adminType")) {
            return this.A06;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = C2MG.A04;
                }
            }
        }
        return A0J;
    }

    public C2LD A01() {
        if (this.A0D.contains("reachabilityStatusType")) {
            return this.A07;
        }
        if (A0K == null) {
            synchronized (this) {
                if (A0K == null) {
                    A0K = C2LD.A0L;
                }
            }
        }
        return A0K;
    }

    public HeterogeneousMap A02() {
        if (this.A0D.contains("metadata")) {
            return this.A09;
        }
        if (A0L == null) {
            synchronized (this) {
                if (A0L == null) {
                    A0L = HeterogeneousMap.A02;
                }
            }
        }
        return A0L;
    }

    public Integer A03() {
        if (this.A0D.contains("groupParticipantJoinState")) {
            return this.A0A;
        }
        if (A0M == null) {
            synchronized (this) {
                if (A0M == null) {
                    A0M = C0RG.A00;
                }
            }
        }
        return A0M;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ThreadParticipant) {
                ThreadParticipant threadParticipant = (ThreadParticipant) obj;
                if (A00() != threadParticipant.A00() || this.A0E != threadParticipant.A0E || A03() != threadParticipant.A03() || !C24750yX.areEqual(this.A08, threadParticipant.A08) || this.A0F != threadParticipant.A0F || this.A0G != threadParticipant.A0G || this.A0H != threadParticipant.A0H || this.A0I != threadParticipant.A0I || !C24750yX.areEqual(this.A0B, threadParticipant.A0B) || this.A01 != threadParticipant.A01 || this.A02 != threadParticipant.A02 || this.A03 != threadParticipant.A03 || !C24750yX.areEqual(A02(), threadParticipant.A02()) || this.A04 != threadParticipant.A04 || !C24750yX.areEqual(this.A05, threadParticipant.A05) || A01() != threadParticipant.A01() || this.A00 != threadParticipant.A00 || !C24750yX.areEqual(this.A0C, threadParticipant.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C2MG c2mgA00 = A00();
        int iA02 = C2N6.A02((c2mgA00 == null ? -1 : c2mgA00.ordinal()) + 31, this.A0E);
        Integer numA03 = A03();
        int iA04 = C2N6.A04(this.A05, C2N6.A01(C2N6.A04(A02(), C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A04(this.A0B, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A08, (iA02 * 31) + (numA03 == null ? -1 : numA03.intValue())), this.A0F), this.A0G), this.A0H), this.A0I)), this.A01), this.A02), this.A03)), this.A04));
        C2LD c2ldA01 = A01();
        return C2N6.A04(this.A0C, (((iA04 * 31) + (c2ldA01 != null ? c2ldA01.ordinal() : -1)) * 31) + this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A0x(parcel, this.A06);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0y(parcel, this.A0A);
        C18P.A0w(parcel, this.A08, i);
        parcel.writeInt(this.A0F ? 1 : 0);
        parcel.writeInt(this.A0G ? 1 : 0);
        parcel.writeInt(this.A0H ? 1 : 0);
        parcel.writeInt(this.A0I ? 1 : 0);
        C18P.A10(parcel, this.A0B);
        parcel.writeLong(this.A01);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A03);
        C18P.A0w(parcel, this.A09, i);
        parcel.writeLong(this.A04);
        parcel.writeParcelable(this.A05, i);
        C18P.A0x(parcel, this.A07);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A0C);
        Set set = this.A0D;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C18O.A0z(parcel, it);
        }
    }

    public ThreadParticipant(C2ME c2me) {
        this.A06 = c2me.A06;
        this.A0E = c2me.A0E;
        this.A0A = c2me.A0A;
        this.A08 = c2me.A08;
        this.A0F = c2me.A0F;
        this.A0G = c2me.A0G;
        this.A0H = c2me.A0H;
        this.A0I = c2me.A0I;
        this.A0B = c2me.A0B;
        this.A01 = c2me.A01;
        this.A02 = c2me.A02;
        this.A03 = c2me.A03;
        this.A09 = c2me.A09;
        this.A04 = c2me.A04;
        ParticipantInfo participantInfo = c2me.A05;
        if (participantInfo != null) {
            this.A05 = participantInfo;
            this.A07 = c2me.A07;
            this.A00 = c2me.A00;
            this.A0C = c2me.A0C;
            this.A0D = Collections.unmodifiableSet(c2me.A0D);
            return;
        }
        C2N6.A07(participantInfo, "participantInfo");
        throw C0RU.createAndThrow();
    }
}
