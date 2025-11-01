package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145606qy extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final Capabilities A06;
    public final HeterogeneousMap A07;
    public final ImmutableList A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;

    public C145606qy(Capabilities capabilities, HeterogeneousMap heterogeneousMap, ImmutableList immutableList, CharSequence charSequence, CharSequence charSequence2, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, long j, long j2) {
        C24750yX.A0G(capabilities, 14);
        C24750yX.A0G(heterogeneousMap, 15);
        this.A01 = i;
        this.A03 = i2;
        this.A02 = i3;
        this.A09 = charSequence;
        this.A0A = charSequence2;
        this.A0E = str;
        this.A00 = i4;
        this.A0C = str2;
        this.A0D = str3;
        this.A05 = j;
        this.A04 = j2;
        this.A08 = immutableList;
        this.A06 = capabilities;
        this.A07 = heterogeneousMap;
        this.A0B = str4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C145606qy) {
                C145606qy c145606qy = (C145606qy) obj;
                if (this.A01 != c145606qy.A01 || this.A03 != c145606qy.A03 || this.A02 != c145606qy.A02 || !C24750yX.areEqual(this.A09, c145606qy.A09) || !C24750yX.areEqual(this.A0A, c145606qy.A0A) || !C24750yX.areEqual(this.A0E, c145606qy.A0E) || this.A00 != c145606qy.A00 || !C24750yX.areEqual(this.A0C, c145606qy.A0C) || !C24750yX.areEqual(this.A0D, c145606qy.A0D) || this.A05 != c145606qy.A05 || this.A04 != c145606qy.A04 || !C24750yX.areEqual(this.A08, c145606qy.A08) || !C24750yX.areEqual(this.A06, c145606qy.A06) || !C24750yX.areEqual(this.A07, c145606qy.A07) || !C24750yX.areEqual(this.A0B, c145606qy.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A06, (AnonymousClass002.A03(this.A08, AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A05, ((((((((((((((((this.A01 * 31) + this.A03) * 31) + this.A02) * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + C18P.A05(this.A0E)) * 31) + this.A00) * 31) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0D)) * 31))) + AbstractC56782gY.A00()) * 31)) + AbstractC93734aB.A04(this.A0B);
    }
}
