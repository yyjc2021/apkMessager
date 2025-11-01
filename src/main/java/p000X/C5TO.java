package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.5TO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5TO extends C0JW {
    public static final AnonymousClass289 A0D;
    public final EnumC25989CMj A00;
    public final EnumC25990CMk A01;
    public final Long A02;
    public final Long A03;
    public final Long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final boolean A0A;
    public final boolean A0B;
    public final Long A0C;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0D = new AnonymousClass289(C5TO.class, null);
    }

    public C5TO(EnumC25989CMj enumC25989CMj, EnumC25990CMk enumC25990CMk, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        this.A07 = str;
        this.A0A = z;
        this.A02 = l;
        this.A05 = str2;
        this.A06 = str3;
        this.A03 = l2;
        this.A09 = str4;
        this.A08 = str5;
        this.A0C = l3;
        this.A04 = l4;
        this.A00 = enumC25989CMj;
        this.A01 = enumC25990CMk;
        this.A0B = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5TO) {
                C5TO c5to = (C5TO) obj;
                if (!C24750yX.areEqual(this.A07, c5to.A07) || this.A0A != c5to.A0A || !C24750yX.areEqual(this.A02, c5to.A02) || !C24750yX.areEqual(this.A05, c5to.A05) || !C24750yX.areEqual(this.A06, c5to.A06) || !C24750yX.areEqual(this.A03, c5to.A03) || !C24750yX.areEqual(this.A09, c5to.A09) || !C24750yX.areEqual(this.A08, c5to.A08) || !C24750yX.areEqual(this.A0C, c5to.A0C) || !C24750yX.areEqual(this.A04, c5to.A04) || this.A00 != c5to.A00 || this.A01 != c5to.A01 || this.A0B != c5to.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((((((((((((((((AbstractC56782gY.A01(C18P.A05(this.A07) * 31, this.A0A) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A0B);
    }
}
