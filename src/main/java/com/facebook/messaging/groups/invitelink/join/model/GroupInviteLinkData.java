package com.facebook.messaging.groups.invitelink.join.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2MT;
import p000X.C2N6;
import p000X.ECF;
import p000X.ECJ;
import p000X.ELt;
import p000X.FLX;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupInviteLinkData implements Parcelable {
    public static volatile C2MT A0O;
    public static final Parcelable.Creator CREATOR = ELt.A00(36);
    public int A00;
    public long A01;
    public long A02;
    public Uri A03;
    public FLX A04;
    public ThreadKey A05;
    public C2MT A06;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0E;
    public String A0F;
    public String A0G;
    public Set A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public String A07 = null;
    public String A0D = null;

    public GroupInviteLinkData(Uri uri, FLX flx, ThreadKey threadKey, C2MT c2mt, String str, String str2, String str3, String str4, String str5, String str6, String str7, Set set, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A0I = z;
        this.A0J = z2;
        this.A08 = str;
        this.A09 = str2;
        this.A0A = str3;
        this.A0B = str4;
        this.A01 = j;
        this.A0C = str5;
        this.A03 = uri;
        this.A0K = z3;
        this.A0L = z4;
        this.A0M = z5;
        this.A02 = j2;
        C2N6.A07(str6, "link");
        this.A0E = str6;
        C2N6.A07(flx, "linkJoinType");
        this.A04 = flx;
        this.A00 = i;
        this.A0F = null;
        this.A0N = z6;
        this.A05 = threadKey;
        this.A06 = c2mt;
        ECF.A1Y(str7);
        this.A0G = str7;
        this.A0H = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public C2MT A00() {
        if (this.A0H.contains("threadStatus")) {
            return this.A06;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = C2MT.A03;
                }
            }
        }
        return A0O;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GroupInviteLinkData) {
                GroupInviteLinkData groupInviteLinkData = (GroupInviteLinkData) obj;
                if (this.A0I != groupInviteLinkData.A0I || this.A0J != groupInviteLinkData.A0J || !C24750yX.areEqual(this.A07, groupInviteLinkData.A07) || !C24750yX.areEqual(this.A08, groupInviteLinkData.A08) || !C24750yX.areEqual(this.A09, groupInviteLinkData.A09) || !C24750yX.areEqual(this.A0A, groupInviteLinkData.A0A) || !C24750yX.areEqual(this.A0B, groupInviteLinkData.A0B) || this.A01 != groupInviteLinkData.A01 || !C24750yX.areEqual(this.A0C, groupInviteLinkData.A0C) || !C24750yX.areEqual(this.A0D, groupInviteLinkData.A0D) || !C24750yX.areEqual(this.A03, groupInviteLinkData.A03) || this.A0K != groupInviteLinkData.A0K || this.A0L != groupInviteLinkData.A0L || this.A0M != groupInviteLinkData.A0M || this.A02 != groupInviteLinkData.A02 || !C24750yX.areEqual(this.A0E, groupInviteLinkData.A0E) || this.A04 != groupInviteLinkData.A04 || this.A00 != groupInviteLinkData.A00 || !C24750yX.areEqual(this.A0F, groupInviteLinkData.A0F) || this.A0N != groupInviteLinkData.A0N || !C24750yX.areEqual(this.A05, groupInviteLinkData.A05) || A00() != groupInviteLinkData.A00() || !C24750yX.areEqual(this.A0G, groupInviteLinkData.A0G)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0G, (C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A0F, (((C2N6.A04(this.A0E, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A01(C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A02(C2N6.A05(this.A0I), this.A0J)))))), this.A01)))), this.A0K), this.A0L), this.A0M), this.A02)) * 31) + AbstractC165647oU.A08(this.A04)) * 31) + this.A00), this.A0N)) * 31) + ECJ.A01(A00()));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A0I ? 1 : 0);
        parcel.writeInt(this.A0J ? 1 : 0);
        C18P.A10(parcel, this.A07);
        C18P.A10(parcel, this.A08);
        C18P.A10(parcel, this.A09);
        C18P.A10(parcel, this.A0A);
        C18P.A10(parcel, this.A0B);
        parcel.writeLong(this.A01);
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        C18P.A0w(parcel, this.A03, i);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeLong(this.A02);
        parcel.writeString(this.A0E);
        AbstractC93734aB.A1J(parcel, this.A04);
        parcel.writeInt(this.A00);
        C18P.A10(parcel, this.A0F);
        parcel.writeInt(this.A0N ? 1 : 0);
        ThreadKey threadKey = this.A05;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A06);
        parcel.writeString(this.A0G);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0H);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
