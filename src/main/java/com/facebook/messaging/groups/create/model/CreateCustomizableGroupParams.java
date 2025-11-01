package com.facebook.messaging.groups.create.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.ECJ;
import p000X.ECK;
import p000X.ELt;
import p000X.EnumC32486FMe;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class CreateCustomizableGroupParams implements Parcelable {
    public static volatile TriState A0O;
    public static volatile TriState A0P;
    public static volatile TriState A0Q;
    public static volatile TriState A0R;
    public static volatile ImmutableList A0S;
    public static volatile ImmutableList A0T;
    public static final Parcelable.Creator CREATOR = ELt.A00(32);
    public long A00;
    public EnumC32486FMe A01;
    public TriState A02;
    public TriState A03;
    public TriState A04;
    public TriState A05;
    public FbTraceNode A06;
    public LoggingParams A07;
    public MediaResource A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public Set A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public CreateCustomizableGroupParams(EnumC32486FMe enumC32486FMe, TriState triState, TriState triState2, TriState triState3, TriState triState4, FbTraceNode fbTraceNode, LoggingParams loggingParams, MediaResource mediaResource, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Set set, long j, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A09 = immutableList;
        this.A02 = triState;
        this.A0B = str;
        this.A0C = str2;
        this.A06 = fbTraceNode;
        this.A0D = str3;
        this.A0E = str4;
        this.A08 = mediaResource;
        this.A0F = str5;
        this.A01 = enumC32486FMe;
        this.A0K = z;
        this.A03 = triState2;
        this.A0L = z2;
        this.A04 = triState3;
        this.A07 = loggingParams;
        this.A00 = j;
        this.A0A = immutableList2;
        this.A05 = triState4;
        this.A0M = z3;
        this.A0G = str6;
        this.A0H = str7;
        this.A0I = str8;
        this.A0N = z4;
        this.A0J = Collections.unmodifiableSet(set);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public TriState A00() {
        if (this.A0J.contains("discoverableEnabled")) {
            return this.A02;
        }
        if (A0O == null) {
            synchronized (this) {
                if (A0O == null) {
                    A0O = TriState.UNSET;
                }
            }
        }
        return A0O;
    }

    public TriState A01() {
        if (this.A0J.contains("isJoinable")) {
            return this.A03;
        }
        if (A0P == null) {
            synchronized (this) {
                if (A0P == null) {
                    A0P = TriState.UNSET;
                }
            }
        }
        return A0P;
    }

    public TriState A02() {
        if (this.A0J.contains("isVideoRoom")) {
            return this.A04;
        }
        if (A0Q == null) {
            synchronized (this) {
                if (A0Q == null) {
                    A0Q = TriState.UNSET;
                }
            }
        }
        return A0Q;
    }

    public TriState A03() {
        if (this.A0J.contains("requireApprovalState")) {
            return this.A05;
        }
        if (A0R == null) {
            synchronized (this) {
                if (A0R == null) {
                    A0R = TriState.UNSET;
                }
            }
        }
        return A0R;
    }

    public ImmutableList A04() {
        if (this.A0J.contains("coAdmins")) {
            return this.A09;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    A0S = ImmutableList.m410of();
                }
            }
        }
        return A0S;
    }

    public ImmutableList A05() {
        if (this.A0J.contains("participants")) {
            return this.A0A;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = ImmutableList.m410of();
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
            if (obj instanceof CreateCustomizableGroupParams) {
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) obj;
                if (!C24750yX.areEqual(A04(), createCustomizableGroupParams.A04()) || A00() != createCustomizableGroupParams.A00() || !C24750yX.areEqual(this.A0B, createCustomizableGroupParams.A0B) || !C24750yX.areEqual(this.A0C, createCustomizableGroupParams.A0C) || !C24750yX.areEqual(this.A06, createCustomizableGroupParams.A06) || !C24750yX.areEqual(this.A0D, createCustomizableGroupParams.A0D) || !C24750yX.areEqual(this.A0E, createCustomizableGroupParams.A0E) || !C24750yX.areEqual(this.A08, createCustomizableGroupParams.A08) || !C24750yX.areEqual(this.A0F, createCustomizableGroupParams.A0F) || this.A01 != createCustomizableGroupParams.A01 || this.A0K != createCustomizableGroupParams.A0K || A01() != createCustomizableGroupParams.A01() || this.A0L != createCustomizableGroupParams.A0L || A02() != createCustomizableGroupParams.A02() || !C24750yX.areEqual(this.A07, createCustomizableGroupParams.A07) || this.A00 != createCustomizableGroupParams.A00 || !C24750yX.areEqual(A05(), createCustomizableGroupParams.A05()) || A03() != createCustomizableGroupParams.A03() || this.A0M != createCustomizableGroupParams.A0M || !C24750yX.areEqual(this.A0G, createCustomizableGroupParams.A0G) || !C24750yX.areEqual(this.A0H, createCustomizableGroupParams.A0H) || !C24750yX.areEqual(this.A0I, createCustomizableGroupParams.A0I) || this.A0N != createCustomizableGroupParams.A0N) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A0I, C2N6.A04(this.A0H, C2N6.A04(this.A0G, C2N6.A02((C2N6.A04(A05(), C2N6.A01(C2N6.A04(this.A07, (C2N6.A02((C2N6.A02((C2N6.A04(this.A0F, C2N6.A04(this.A08, C2N6.A04(this.A0E, C2N6.A04(this.A0D, C2N6.A04(this.A06, C2N6.A04(this.A0C, C2N6.A04(this.A0B, (C2N6.A03(A04()) * 31) + AbstractC165647oU.A08(A00())))))))) * 31) + AbstractC165647oU.A08(this.A01), this.A0K) * 31) + AbstractC165647oU.A08(A01()), this.A0L) * 31) + AbstractC165647oU.A08(A02())), this.A00)) * 31) + ECJ.A01(A03()), this.A0M)))), this.A0N);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ImmutableList immutableList = this.A09;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ECK.A1O(parcel, c4ggA16, i);
            }
        }
        C18P.A0x(parcel, this.A02);
        C18P.A10(parcel, this.A0B);
        C18P.A10(parcel, this.A0C);
        FbTraceNode fbTraceNode = this.A06;
        if (fbTraceNode == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            fbTraceNode.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0D);
        C18P.A10(parcel, this.A0E);
        MediaResource mediaResource = this.A08;
        if (mediaResource == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mediaResource.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A0F);
        C18P.A0x(parcel, this.A01);
        parcel.writeInt(this.A0K ? 1 : 0);
        C18P.A0x(parcel, this.A03);
        parcel.writeInt(this.A0L ? 1 : 0);
        C18P.A0x(parcel, this.A04);
        C18P.A0w(parcel, this.A07, i);
        parcel.writeLong(this.A00);
        ImmutableList immutableList2 = this.A0A;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                ECK.A1O(parcel, c4ggA162, i);
            }
        }
        C18P.A0x(parcel, this.A05);
        parcel.writeInt(this.A0M ? 1 : 0);
        C18P.A10(parcel, this.A0G);
        C18P.A10(parcel, this.A0H);
        C18P.A10(parcel, this.A0I);
        parcel.writeInt(this.A0N ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0J);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
