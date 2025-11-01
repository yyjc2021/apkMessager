package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4GG;
import p000X.ECI;
import p000X.ECJ;
import p000X.ECK;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RoomsJoinOptions implements Parcelable {
    public static volatile RtcCallVideoOptions A0G;
    public static final Parcelable.Creator CREATOR = new C44839L7x(46);
    public int A00;
    public LinkLogMetadata A01;
    public RtcCallVideoOptions A02;
    public ImmutableList A03;
    public ImmutableList A04;
    public Integer A05;
    public Long A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public Set A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public RoomsJoinOptions(Parcel parcel) {
        ClassLoader classLoaderA0Q = C18O.A0Q(this);
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            this.A07 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A05 = null;
        } else {
            this.A05 = AbstractC93744aC.A0W(parcel);
        }
        int iA02 = 0;
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            int i = parcel.readInt();
            ArrayList arrayListA0u = AnonymousClass001.A0u(i);
            int iA022 = 0;
            while (iA022 < i) {
                iA022 = C18O.A02(parcel, arrayListA0u, iA022);
            }
            this.A03 = ImmutableList.copyOf((Collection) arrayListA0u);
        }
        this.A0C = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0D = C18P.A1T(parcel);
        this.A0E = C18P.A1T(parcel);
        if (parcel.readInt() == 0) {
            this.A01 = null;
        } else {
            this.A01 = (LinkLogMetadata) parcel.readParcelable(classLoaderA0Q);
        }
        this.A00 = parcel.readInt();
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A04 = null;
        } else {
            int i2 = parcel.readInt();
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(i2);
            int iA023 = 0;
            while (iA023 < i2) {
                iA023 = C18O.A02(parcel, arrayListA0u2, iA023);
            }
            this.A04 = ImmutableList.copyOf((Collection) arrayListA0u2);
        }
        this.A02 = parcel.readInt() != 0 ? (RtcCallVideoOptions) RtcCallVideoOptions.CREATOR.createFromParcel(parcel) : null;
        this.A0F = ECI.A1Y(parcel);
        this.A06 = ECJ.A0c(parcel);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i3 = parcel.readInt();
        while (iA02 < i3) {
            iA02 = C18O.A02(parcel, hashSetA0x, iA02);
        }
        this.A0B = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public RtcCallVideoOptions A00() {
        if (this.A0B.contains("rtcCallVideoOptions")) {
            return this.A02;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = new RtcCallVideoOptions(true, false);
                }
            }
        }
        return A0G;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RoomsJoinOptions) {
                RoomsJoinOptions roomsJoinOptions = (RoomsJoinOptions) obj;
                if (!C24750yX.areEqual(this.A07, roomsJoinOptions.A07) || !C24750yX.areEqual(this.A08, roomsJoinOptions.A08) || !C24750yX.areEqual(this.A05, roomsJoinOptions.A05) || !C24750yX.areEqual(this.A03, roomsJoinOptions.A03) || this.A0C != roomsJoinOptions.A0C || this.A0D != roomsJoinOptions.A0D || this.A0E != roomsJoinOptions.A0E || !C24750yX.areEqual(this.A01, roomsJoinOptions.A01) || this.A00 != roomsJoinOptions.A00 || !C24750yX.areEqual(this.A09, roomsJoinOptions.A09) || !C24750yX.areEqual(this.A0A, roomsJoinOptions.A0A) || !C24750yX.areEqual(this.A04, roomsJoinOptions.A04) || !C24750yX.areEqual(A00(), roomsJoinOptions.A00()) || this.A0F != roomsJoinOptions.A0F || !C24750yX.areEqual(this.A06, roomsJoinOptions.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A06, C2N6.A02(C2N6.A04(A00(), C2N6.A04(this.A04, C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A05, C2N6.A04(this.A08, C2N6.A03(this.A07)))), this.A0C), this.A0D), this.A0E)) * 31) + this.A00)))), this.A0F));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RoomsJoinOptions{authorizedAppId=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC165597oP.A00(246));
        sbA0k.append(this.A08);
        sbA0k.append(", expectedParticipantCount=");
        sbA0k.append(this.A05);
        sbA0k.append(", expectedParticipantIds=");
        sbA0k.append(this.A03);
        sbA0k.append(", isAutoJoinRequest=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isCallTransferRequest=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isFbFamilyApp=");
        sbA0k.append(this.A0E);
        sbA0k.append(", joinMetadata=");
        sbA0k.append(this.A01);
        sbA0k.append(", joinSurface=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(117));
        sbA0k.append(this.A09);
        sbA0k.append(", originalUserId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", participantsToRing=");
        sbA0k.append(this.A04);
        sbA0k.append(", rtcCallVideoOptions=");
        sbA0k.append(A00());
        sbA0k.append(", shouldLaunchInVideoChatHead=");
        sbA0k.append(this.A0F);
        sbA0k.append(", tTRCTraceId=");
        return AbstractC165637oT.A0v(this.A06, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A0y(parcel, this.A05);
        ImmutableList immutableList = this.A03;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                C18O.A0z(parcel, c4ggA16);
            }
        }
        parcel.writeInt(this.A0C ? 1 : 0);
        parcel.writeInt(this.A0D ? 1 : 0);
        parcel.writeInt(this.A0E ? 1 : 0);
        C18P.A0w(parcel, this.A01, i);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        ImmutableList immutableList2 = this.A04;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                C18O.A0z(parcel, c4ggA162);
            }
        }
        RtcCallVideoOptions rtcCallVideoOptions = this.A02;
        if (rtcCallVideoOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            rtcCallVideoOptions.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.A0F ? 1 : 0);
        C18P.A0z(parcel, this.A06);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0B);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
