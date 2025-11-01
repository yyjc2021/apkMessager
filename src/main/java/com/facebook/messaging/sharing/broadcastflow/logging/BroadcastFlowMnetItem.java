package com.facebook.messaging.sharing.broadcastflow.logging;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.EnumC1079154t;
import p000X.FO6;
import p000X.FOT;
import p000X.GUZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BroadcastFlowMnetItem implements Parcelable {
    public static volatile FOT A0T;
    public static final Parcelable.Creator CREATOR = GUZ.A01(59);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public FOT A05;
    public FO6 A06;
    public ImmutableMap A07;
    public Boolean A08;
    public Long A09;
    public Long A0A;
    public Long A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public String A0P;
    public String A0Q;
    public String A0R;
    public Set A0S;

    public BroadcastFlowMnetItem(FOT fot, FO6 fo6, ImmutableMap immutableMap, Boolean bool, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Set set, int i, int i2, int i3, int i4, long j) {
        this.A00 = i;
        this.A0C = str;
        C2N6.A07(str2, "bcfSessionId");
        this.A0D = str2;
        this.A09 = l;
        this.A0A = l2;
        this.A0E = str3;
        this.A01 = i2;
        this.A08 = bool;
        this.A0F = str4;
        this.A0G = str5;
        this.A0H = str6;
        this.A05 = fot;
        this.A07 = immutableMap;
        this.A02 = i3;
        this.A0I = str7;
        this.A0J = str8;
        this.A0K = str9;
        this.A0L = str10;
        this.A0M = str11;
        C2N6.A07(str12, "shareSource");
        this.A0N = str12;
        C2N6.A07(fo6, "sheetState");
        this.A06 = fo6;
        this.A0O = str13;
        this.A0P = str14;
        this.A0Q = str15;
        this.A04 = j;
        this.A0R = str16;
        this.A03 = i4;
        this.A0B = l3;
        this.A0S = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public FOT A00() {
        if (this.A0S.contains("rankSection")) {
            return this.A05;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = FOT.A0N;
                }
            }
        }
        return A0T;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BroadcastFlowMnetItem) {
                BroadcastFlowMnetItem broadcastFlowMnetItem = (BroadcastFlowMnetItem) obj;
                if (this.A00 != broadcastFlowMnetItem.A00 || !C24750yX.areEqual(this.A0C, broadcastFlowMnetItem.A0C) || !C24750yX.areEqual(this.A0D, broadcastFlowMnetItem.A0D) || !C24750yX.areEqual(this.A09, broadcastFlowMnetItem.A09) || !C24750yX.areEqual(this.A0A, broadcastFlowMnetItem.A0A) || !C24750yX.areEqual(this.A0E, broadcastFlowMnetItem.A0E) || this.A01 != broadcastFlowMnetItem.A01 || !C24750yX.areEqual(this.A08, broadcastFlowMnetItem.A08) || !C24750yX.areEqual(this.A0F, broadcastFlowMnetItem.A0F) || !C24750yX.areEqual(this.A0G, broadcastFlowMnetItem.A0G) || !C24750yX.areEqual(this.A0H, broadcastFlowMnetItem.A0H) || A00() != broadcastFlowMnetItem.A00() || !C24750yX.areEqual(this.A07, broadcastFlowMnetItem.A07) || this.A02 != broadcastFlowMnetItem.A02 || !C24750yX.areEqual(this.A0I, broadcastFlowMnetItem.A0I) || !C24750yX.areEqual(this.A0J, broadcastFlowMnetItem.A0J) || !C24750yX.areEqual(this.A0K, broadcastFlowMnetItem.A0K) || !C24750yX.areEqual(this.A0L, broadcastFlowMnetItem.A0L) || !C24750yX.areEqual(this.A0M, broadcastFlowMnetItem.A0M) || !C24750yX.areEqual(this.A0N, broadcastFlowMnetItem.A0N) || this.A06 != broadcastFlowMnetItem.A06 || !C24750yX.areEqual(this.A0O, broadcastFlowMnetItem.A0O) || !C24750yX.areEqual(this.A0P, broadcastFlowMnetItem.A0P) || !C24750yX.areEqual(this.A0Q, broadcastFlowMnetItem.A0Q) || this.A04 != broadcastFlowMnetItem.A04 || !C24750yX.areEqual(this.A0R, broadcastFlowMnetItem.A0R) || this.A03 != broadcastFlowMnetItem.A03 || !C24750yX.areEqual(this.A0B, broadcastFlowMnetItem.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0B, (C2N6.A04(this.A0R, C2N6.A01(C2N6.A04(this.A0Q, C2N6.A04(this.A0P, C2N6.A04(this.A0O, (C2N6.A04(this.A0N, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0I, (C2N6.A04(this.A07, (C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A08, (C2N6.A04(this.A0E, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A0D, C2N6.A04(this.A0C, this.A00 + 31))))) * 31) + this.A01)))) * 31) + AbstractC165647oU.A08(A00())) * 31) + this.A02)))))) * 31) + ECJ.A01(this.A06)))), this.A04)) * 31) + this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BroadcastFlowMnetItem{absolutePosition=");
        sbA0k.append(this.A00);
        sbA0k.append(", authorId=");
        sbA0k.append(this.A0C);
        sbA0k.append(", bcfSessionId=");
        sbA0k.append(this.A0D);
        sbA0k.append(AbstractC76793hO.A00(247));
        sbA0k.append(this.A09);
        sbA0k.append(", contactShareId=");
        sbA0k.append(this.A0A);
        sbA0k.append(", contentType=");
        sbA0k.append(this.A0E);
        sbA0k.append(", entryPoint=");
        sbA0k.append(this.A01);
        sbA0k.append(", isE2eeShareEligible=");
        sbA0k.append(this.A08);
        sbA0k.append(AbstractC36434HSp.A00(13));
        sbA0k.append(this.A0F);
        sbA0k.append(", postId=");
        sbA0k.append(this.A0G);
        sbA0k.append(", querySessionId=");
        sbA0k.append(this.A0H);
        sbA0k.append(", rankSection=");
        sbA0k.append(A00());
        sbA0k.append(", recipients=");
        sbA0k.append(this.A07);
        sbA0k.append(", relativePosition=");
        sbA0k.append(this.A02);
        sbA0k.append(", requestId=");
        sbA0k.append(this.A0I);
        sbA0k.append(", reshareAuthorId=");
        sbA0k.append(this.A0J);
        sbA0k.append(", resharePostId=");
        sbA0k.append(this.A0K);
        sbA0k.append(", sectionType=");
        sbA0k.append(this.A0L);
        sbA0k.append(", shareSessionId=");
        sbA0k.append(this.A0M);
        sbA0k.append(", shareSource=");
        sbA0k.append(this.A0N);
        sbA0k.append(", sheetState=");
        sbA0k.append(this.A06);
        sbA0k.append(", sourceThreadId=");
        sbA0k.append(this.A0O);
        sbA0k.append(", targetId=");
        sbA0k.append(this.A0P);
        sbA0k.append(", targetType=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A04);
        sbA0k.append(", tileBadge=");
        sbA0k.append(this.A0R);
        sbA0k.append(", transportType=");
        sbA0k.append(this.A03);
        sbA0k.append(", videoCallLinkId=");
        return AbstractC165637oT.A0v(this.A0B, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A0C);
        parcel.writeString(this.A0D);
        C18P.A0z(parcel, this.A09);
        C18P.A0z(parcel, this.A0A);
        C18P.A10(parcel, this.A0E);
        parcel.writeInt(this.A01);
        AbstractC93764aE.A0o(parcel, this.A08);
        C18P.A10(parcel, this.A0F);
        C18P.A10(parcel, this.A0G);
        C18P.A10(parcel, this.A0H);
        C18P.A0x(parcel, this.A05);
        ImmutableMap immutableMap = this.A07;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            C4GG c4ggA0Y = ECJ.A0Y(parcel, immutableMap);
            while (c4ggA0Y.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0Y);
                parcel.writeLong(AnonymousClass001.A07(entryA13.getKey()));
                AbstractC93734aB.A1J(parcel, (EnumC1079154t) entryA13.getValue());
            }
        }
        parcel.writeInt(this.A02);
        C18P.A10(parcel, this.A0I);
        C18P.A10(parcel, this.A0J);
        C18P.A10(parcel, this.A0K);
        C18P.A10(parcel, this.A0L);
        C18P.A10(parcel, this.A0M);
        parcel.writeString(this.A0N);
        AbstractC93734aB.A1J(parcel, this.A06);
        C18P.A10(parcel, this.A0O);
        C18P.A10(parcel, this.A0P);
        C18P.A10(parcel, this.A0Q);
        parcel.writeLong(this.A04);
        C18P.A10(parcel, this.A0R);
        parcel.writeInt(this.A03);
        C18P.A0z(parcel, this.A0B);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0S);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
