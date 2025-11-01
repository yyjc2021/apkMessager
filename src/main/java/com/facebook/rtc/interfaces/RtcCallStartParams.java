package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C191148zD;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;
import p000X.C4GG;

/* loaded from: classes5.dex */
public final class RtcCallStartParams implements Parcelable {
    public static volatile Integer A0S;
    public static volatile String A0T;
    public static final Parcelable.Creator CREATOR = new C44839L7x(47);
    public final long A00;
    public final ThreadKey A01;
    public final CallSurfaceLoggingParams A02;
    public final RoomsJoinOptions A03;
    public final ImmutableList A04;
    public final ImmutableList A05;
    public final ImmutableList A06;
    public final ImmutableMap A07;
    public final Integer A08;
    public final Long A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final Set A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;

    public RtcCallStartParams(Parcel parcel) {
        ClassLoader classLoader = getClass().getClassLoader();
        int i = parcel.readInt();
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayListA0u.add(parcel.readString());
        }
        this.A04 = ImmutableList.copyOf((Collection) arrayListA0u);
        if (parcel.readInt() == 0) {
            this.A07 = null;
        } else {
            HashMap mapA0w = AnonymousClass001.A0w();
            int i3 = parcel.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                mapA0w.put(parcel.readString(), parcel.readString());
            }
            this.A07 = ImmutableMap.copyOf((Map) mapA0w);
        }
        if (parcel.readInt() == 0) {
            this.A0A = null;
        } else {
            this.A0A = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A02 = null;
        } else {
            this.A02 = (CallSurfaceLoggingParams) parcel.readParcelable(classLoader);
        }
        if (parcel.readInt() == 0) {
            this.A08 = null;
        } else {
            this.A08 = C0RG.A00(4)[parcel.readInt()];
        }
        if (parcel.readInt() == 0) {
            this.A0B = null;
        } else {
            this.A0B = parcel.readString();
        }
        int i5 = parcel.readInt();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(i5);
        for (int i6 = 0; i6 < i5; i6++) {
            arrayListA0u2.add(parcel.readParcelable(classLoader));
        }
        this.A05 = ImmutableList.copyOf((Collection) arrayListA0u2);
        if (parcel.readInt() == 0) {
            this.A0C = null;
        } else {
            this.A0C = parcel.readString();
        }
        if (parcel.readInt() == 0) {
            this.A0D = null;
        } else {
            this.A0D = parcel.readString();
        }
        this.A0J = AnonymousClass001.A1P(parcel.readInt(), 1);
        this.A0K = C18P.A1T(parcel);
        this.A0L = C18P.A1T(parcel);
        this.A0M = C18P.A1T(parcel);
        this.A0E = parcel.readString();
        if (parcel.readInt() == 0) {
            this.A0F = null;
        } else {
            this.A0F = parcel.readString();
        }
        int i7 = parcel.readInt();
        ArrayList arrayListA0u3 = AnonymousClass001.A0u(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            arrayListA0u3.add(parcel.readString());
        }
        this.A06 = ImmutableList.copyOf((Collection) arrayListA0u3);
        this.A00 = parcel.readLong();
        if (parcel.readInt() == 0) {
            this.A03 = null;
        } else {
            this.A03 = (RoomsJoinOptions) parcel.readParcelable(classLoader);
        }
        if (parcel.readInt() == 0) {
            this.A0G = null;
        } else {
            this.A0G = parcel.readString();
        }
        this.A0N = C18P.A1T(parcel);
        this.A0O = C18P.A1T(parcel);
        this.A0P = C18P.A1T(parcel);
        this.A0Q = C18P.A1T(parcel);
        this.A0R = parcel.readInt() == 1;
        if (parcel.readInt() == 0) {
            this.A09 = null;
        } else {
            this.A09 = C18O.A0a(parcel);
        }
        this.A01 = parcel.readInt() != 0 ? (ThreadKey) ThreadKey.CREATOR.createFromParcel(parcel) : null;
        this.A0H = parcel.readString();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int i9 = parcel.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            hashSetA0x.add(parcel.readString());
        }
        this.A0I = Collections.unmodifiableSet(hashSetA0x);
    }

    public Integer A00() {
        if (this.A0I.contains("callType")) {
            return this.A08;
        }
        if (A0S == null) {
            synchronized (this) {
                if (A0S == null) {
                    A0S = C0RG.A00;
                }
            }
        }
        return A0S;
    }

    public String A01() {
        if (this.A0I.contains("connectFunnelOrigin")) {
            return this.A0B;
        }
        if (A0T == null) {
            synchronized (this) {
                if (A0T == null) {
                    A0T = "debug_fallback";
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
            if (obj instanceof RtcCallStartParams) {
                RtcCallStartParams rtcCallStartParams = (RtcCallStartParams) obj;
                if (!C24750yX.areEqual(this.A04, rtcCallStartParams.A04) || !C24750yX.areEqual(this.A07, rtcCallStartParams.A07) || !C24750yX.areEqual(this.A0A, rtcCallStartParams.A0A) || !C24750yX.areEqual(this.A02, rtcCallStartParams.A02) || A00() != rtcCallStartParams.A00() || !C24750yX.areEqual(A01(), rtcCallStartParams.A01()) || !C24750yX.areEqual(this.A05, rtcCallStartParams.A05) || !C24750yX.areEqual(this.A0C, rtcCallStartParams.A0C) || !C24750yX.areEqual(this.A0D, rtcCallStartParams.A0D) || this.A0J != rtcCallStartParams.A0J || this.A0K != rtcCallStartParams.A0K || this.A0L != rtcCallStartParams.A0L || this.A0M != rtcCallStartParams.A0M || !C24750yX.areEqual(this.A0E, rtcCallStartParams.A0E) || !C24750yX.areEqual(this.A0F, rtcCallStartParams.A0F) || !C24750yX.areEqual(this.A06, rtcCallStartParams.A06) || this.A00 != rtcCallStartParams.A00 || !C24750yX.areEqual(this.A03, rtcCallStartParams.A03) || !C24750yX.areEqual(this.A0G, rtcCallStartParams.A0G) || this.A0N != rtcCallStartParams.A0N || this.A0O != rtcCallStartParams.A0O || this.A0P != rtcCallStartParams.A0P || this.A0Q != rtcCallStartParams.A0Q || this.A0R != rtcCallStartParams.A0R || !C24750yX.areEqual(this.A09, rtcCallStartParams.A09) || !C24750yX.areEqual(this.A01, rtcCallStartParams.A01) || !C24750yX.areEqual(this.A0H, rtcCallStartParams.A0H)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A0H, C2N6.A04(this.A01, C2N6.A04(this.A09, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0G, C2N6.A04(this.A03, C2N6.A01(C2N6.A04(this.A06, C2N6.A04(this.A0F, C2N6.A04(this.A0E, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A05, C2N6.A04(A01(), (C2N6.A04(this.A02, C2N6.A04(this.A0A, C2N6.A04(this.A07, C2N6.A03(this.A04)))) * 31) + AbstractC165647oU.A09(A00()))))), this.A0J), this.A0K), this.A0L), this.A0M)))), this.A00))), this.A0N), this.A0O), this.A0P), this.A0Q), this.A0R))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C4GG c4ggA0a = C18P.A0a(parcel, this.A04);
        while (c4ggA0a.hasNext()) {
            parcel.writeString((String) c4ggA0a.next());
        }
        ImmutableMap immutableMap = this.A07;
        if (immutableMap == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(immutableMap.size());
            C4GG it = immutableMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                parcel.writeString(AnonymousClass001.A0j(entryA13));
                parcel.writeString(AnonymousClass001.A0i(entryA13));
            }
        }
        C18P.A10(parcel, this.A0A);
        C18P.A0w(parcel, this.A02, i);
        C18P.A0y(parcel, this.A08);
        C18P.A10(parcel, this.A0B);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A05);
        while (c4ggA0a2.hasNext()) {
            parcel.writeParcelable((FbWebrtcDataMessage) c4ggA0a2.next(), i);
        }
        C18P.A10(parcel, this.A0C);
        C18P.A10(parcel, this.A0D);
        parcel.writeInt(this.A0J ? 1 : 0);
        parcel.writeInt(this.A0K ? 1 : 0);
        parcel.writeInt(this.A0L ? 1 : 0);
        parcel.writeInt(this.A0M ? 1 : 0);
        parcel.writeString(this.A0E);
        C18P.A10(parcel, this.A0F);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A06);
        while (c4ggA0a3.hasNext()) {
            parcel.writeString((String) c4ggA0a3.next());
        }
        parcel.writeLong(this.A00);
        C18P.A0w(parcel, this.A03, i);
        C18P.A10(parcel, this.A0G);
        parcel.writeInt(this.A0N ? 1 : 0);
        parcel.writeInt(this.A0O ? 1 : 0);
        parcel.writeInt(this.A0P ? 1 : 0);
        parcel.writeInt(this.A0Q ? 1 : 0);
        parcel.writeInt(this.A0R ? 1 : 0);
        Long l = this.A09;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        ThreadKey threadKey = this.A01;
        if (threadKey == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            threadKey.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A0H);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A0I);
        while (itA0v.hasNext()) {
            parcel.writeString((String) itA0v.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RtcCallStartParams(C191148zD c191148zD) {
        boolean z;
        ImmutableList immutableList = c191148zD.A04;
        String str = "allParticipants";
        ImmutableList immutableList2 = immutableList;
        if (immutableList != null) {
            this.A04 = immutableList;
            this.A07 = c191148zD.A07;
            this.A0A = c191148zD.A0A;
            this.A02 = c191148zD.A02;
            this.A08 = c191148zD.A08;
            this.A0B = c191148zD.A0B;
            ImmutableList immutableList3 = c191148zD.A05;
            str = "dataMessages";
            immutableList2 = immutableList3;
            if (immutableList3 != null) {
                this.A05 = immutableList3;
                this.A0C = c191148zD.A0C;
                this.A0D = c191148zD.A0D;
                this.A0J = c191148zD.A0J;
                this.A0K = c191148zD.A0K;
                this.A0L = c191148zD.A0L;
                this.A0M = c191148zD.A0M;
                String str2 = c191148zD.A0E;
                str = "loggingTraceId";
                immutableList2 = str2;
                if (str2 != 0) {
                    this.A0E = str2;
                    this.A0F = c191148zD.A0F;
                    ImmutableList immutableList4 = c191148zD.A06;
                    str = "participantsToRing";
                    immutableList2 = immutableList4;
                    if (immutableList4 != null) {
                        this.A06 = immutableList4;
                        this.A00 = c191148zD.A00;
                        this.A03 = c191148zD.A03;
                        this.A0G = c191148zD.A0G;
                        this.A0N = c191148zD.A0N;
                        this.A0O = c191148zD.A0O;
                        this.A0P = c191148zD.A0P;
                        this.A0Q = c191148zD.A0Q;
                        this.A0R = c191148zD.A0R;
                        this.A09 = c191148zD.A09;
                        this.A01 = c191148zD.A01;
                        String str3 = c191148zD.A0H;
                        str = "trigger";
                        immutableList2 = str3;
                        if (str3 != 0) {
                            this.A0H = str3;
                            this.A0I = Collections.unmodifiableSet(c191148zD.A0I);
                            String str4 = this.A0H;
                            if (str4 != null && str4.length() != 0 && (this.A00 > 0 || this.A01 != null || this.A0L || this.A0K || this.A0R)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Object[] objArr = {str4, Long.valueOf(this.A00)};
                            if (z) {
                                return;
                            } else {
                                throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("Start params not well formed [trigger: %s] [peerId: %s], or ThreadKey is null", objArr));
                            }
                        }
                    }
                }
            }
        }
        C2N6.A07(immutableList2, str);
        throw C0RU.createAndThrow();
    }
}
