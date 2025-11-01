package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9HW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HW extends C0JW {
    public C1GB A00;
    public AnonymousClass834 A01;
    public Integer A02;
    public Long A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;

    public C9HW(C1GB c1gb, AnonymousClass834 anonymousClass834, Integer num, Long l, String str, String str2, String str3, String str4, List list) {
        C24750yX.A0G(num, 6);
        this.A03 = l;
        this.A07 = str;
        this.A05 = str2;
        this.A00 = c1gb;
        this.A01 = anonymousClass834;
        this.A02 = num;
        this.A06 = str3;
        this.A08 = list;
        this.A04 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HW) {
                C9HW c9hw = (C9HW) obj;
                if (!C24750yX.areEqual(this.A03, c9hw.A03) || !C24750yX.areEqual(this.A07, c9hw.A07) || !C24750yX.areEqual(this.A05, c9hw.A05) || !C24750yX.areEqual(this.A00, c9hw.A00) || !C24750yX.areEqual(this.A01, c9hw.A01) || this.A02 != c9hw.A02 || !C24750yX.areEqual(this.A06, c9hw.A06) || !C24750yX.areEqual(this.A08, c9hw.A08) || !C24750yX.areEqual(this.A04, c9hw.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = ((((((((AnonymousClass001.A00(this.A03) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31;
        int iIntValue = this.A02.intValue();
        return AnonymousClass002.A03(this.A08, (AbstractC93754aD.A05(1 != iIntValue ? "VIDEO" : "PRODUCT", iIntValue, iA00) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A04(this.A04);
    }
}
