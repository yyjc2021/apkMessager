package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.6rK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145826rK {
    public static volatile Capabilities A0I;
    public static volatile HeterogeneousMap A0J;
    public final int A00;
    public final int A01;
    public final InterfaceC78183kB A02;
    public final ImmutableList A03;
    public final CharSequence A04;
    public final CharSequence A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final int A0C;
    public final long A0D;
    public final long A0E;
    public final Capabilities A0F;
    public final HeterogeneousMap A0G;
    public final Set A0H;

    public C145826rK(InterfaceC78183kB interfaceC78183kB, Capabilities capabilities, HeterogeneousMap heterogeneousMap, ImmutableList immutableList, CharSequence charSequence, CharSequence charSequence2, String str, String str2, String str3, Set set, int i, int i2, int i3, long j, long j2, boolean z, boolean z2, boolean z3) {
        this.A00 = i;
        this.A0F = capabilities;
        this.A06 = str;
        this.A09 = z;
        this.A0A = z2;
        this.A0B = z3;
        this.A0G = heterogeneousMap;
        this.A03 = immutableList;
        this.A07 = str2;
        this.A0D = j;
        this.A0E = j2;
        this.A08 = str3;
        this.A04 = charSequence;
        this.A05 = charSequence2;
        this.A02 = interfaceC78183kB;
        this.A01 = i2;
        this.A0C = i3;
        this.A0H = Collections.unmodifiableSet(set);
    }

    public Capabilities A00() {
        if (this.A0H.contains("capabilities")) {
            return this.A0F;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    A0I = Capabilities.A02;
                }
            }
        }
        return A0I;
    }

    public HeterogeneousMap A01() {
        if (this.A0H.contains("metadata")) {
            return this.A0G;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0J = C35811gf.A02();
                }
            }
        }
        return A0J;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145826rK) {
                C145826rK c145826rK = (C145826rK) obj;
                if (this.A00 != c145826rK.A00 || !C24750yX.areEqual(A00(), c145826rK.A00()) || !C24750yX.areEqual(this.A06, c145826rK.A06) || this.A09 != c145826rK.A09 || this.A0A != c145826rK.A0A || this.A0B != c145826rK.A0B || !C24750yX.areEqual(A01(), c145826rK.A01()) || !C24750yX.areEqual(this.A03, c145826rK.A03) || !C24750yX.areEqual(this.A07, c145826rK.A07) || this.A0D != c145826rK.A0D || this.A0E != c145826rK.A0E || !C24750yX.areEqual(this.A08, c145826rK.A08) || !C24750yX.areEqual(this.A04, c145826rK.A04) || !C24750yX.areEqual(this.A05, c145826rK.A05) || !C24750yX.areEqual(this.A02, c145826rK.A02) || this.A01 != c145826rK.A01 || this.A0C != c145826rK.A0C) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((C2N6.A04(this.A02, C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A08, C2N6.A01(C2N6.A01(C2N6.A04(this.A07, C2N6.A04(this.A03, C2N6.A04(A01(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A06, C2N6.A04(A00(), this.A00 + 31)), this.A09), this.A0A), this.A0B)))), this.A0D), this.A0E))))) * 31) + this.A01) * 31) + this.A0C;
    }
}
