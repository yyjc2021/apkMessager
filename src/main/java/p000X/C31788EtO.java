package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import kotlin.jvm.functions.Function0;

/* renamed from: X.EtO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31788EtO extends C0JW implements E92 {
    public final FND A00;
    public final C4F8 A01;
    public final HeterogeneousMap A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final Function0 A07;
    public final boolean A08;

    public C31788EtO(FND fnd, C4F8 c4f8, HeterogeneousMap heterogeneousMap, Integer num, String str, String str2, String str3, Function0 function0, boolean z) {
        C18O.A1N(str2, 3, num);
        C24750yX.A0G(heterogeneousMap, 9);
        this.A04 = str;
        this.A01 = c4f8;
        this.A06 = str2;
        this.A05 = str3;
        this.A03 = num;
        this.A08 = z;
        this.A07 = function0;
        this.A00 = fnd;
        this.A02 = heterogeneousMap;
    }

    @Override // p000X.E92
    public String BF6() {
        return this.A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31788EtO) {
                C31788EtO c31788EtO = (C31788EtO) obj;
                if (!C24750yX.areEqual(this.A04, c31788EtO.A04) || !C24750yX.areEqual(this.A01, c31788EtO.A01) || !C24750yX.areEqual(this.A06, c31788EtO.A06) || !C24750yX.areEqual(this.A05, c31788EtO.A05) || this.A03 != c31788EtO.A03 || this.A08 != c31788EtO.A08 || !C24750yX.areEqual(this.A07, c31788EtO.A07) || this.A00 != c31788EtO.A00 || !C24750yX.areEqual(this.A02, c31788EtO.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A06, (AbstractC93734aB.A03(this.A04) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A05)) * 31;
        int iIntValue = this.A03.intValue();
        return C18N.A07(this.A02, (((AbstractC56782gY.A01((iA04 + (1 != iIntValue ? "DEFAULT" : "DESTRUCTIVE").hashCode() + iIntValue) * 31, this.A08) + AnonymousClass001.A00(this.A07)) * 31) + AbstractC93734aB.A02(this.A00)) * 31);
    }
}
