package p000X;

import com.facebook.xapp.messaging.aibot.imagine.EditWithAiE2eeParams;
import java.util.List;

/* loaded from: classes6.dex */
public final class BSV extends C0JW {

    /* renamed from: $t */
    public final int f1077$t = 0;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;

    public BSV(EditWithAiE2eeParams editWithAiE2eeParams, Integer num, Integer num2, String str, String str2, String str3, boolean z) {
        C24750yX.A0H(str, 1, str2);
        this.A03 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A06 = z;
        this.A02 = num;
        this.A01 = num2;
        this.A00 = editWithAiE2eeParams;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (this.f1077$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BSV)) {
                return false;
            }
            BSV bsv = (BSV) obj;
            if (bsv.f1077$t != 1 || !C24750yX.areEqual(this.A03, bsv.A03) || !C24750yX.areEqual(this.A04, bsv.A04) || !C24750yX.areEqual(this.A05, bsv.A05) || this.A06 != bsv.A06 || !C24750yX.areEqual(this.A02, bsv.A02) || !C24750yX.areEqual(this.A01, bsv.A01)) {
                return false;
            }
            obj2 = this.A00;
            obj3 = bsv.A00;
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BSV)) {
                return false;
            }
            BSV bsv2 = (BSV) obj;
            if (bsv2.f1077$t != 0 || !C24750yX.areEqual(this.A03, bsv2.A03) || !C24750yX.areEqual(this.A04, bsv2.A04) || this.A00 != bsv2.A00 || this.A01 != bsv2.A01 || !C24750yX.areEqual(this.A05, bsv2.A05) || this.A06 != bsv2.A06) {
                return false;
            }
            obj2 = this.A02;
            obj3 = bsv2.A02;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA01;
        int iA00;
        int i = this.f1077$t;
        int iA04 = AnonymousClass001.A04(this.A04, this.A03.hashCode() * 31);
        if (i != 0) {
            iA00 = (((AbstractC56782gY.A01((iA04 + C18P.A05(this.A05)) * 31, this.A06) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31;
            iA01 = AbstractC93734aB.A02(this.A00);
        } else {
            iA01 = AbstractC56782gY.A01(AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A00, iA04))), this.A06);
            iA00 = AnonymousClass001.A00(this.A02);
        }
        return iA01 + iA00;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BSV(Integer num, Integer num2, String str, String str2, String str3, int i, boolean z) {
        Integer num3 = num2;
        Integer num4 = num;
        this((EditWithAiE2eeParams) null, (i & 16) != 0 ? null : num4, (i & 32) != 0 ? null : num3, str, str2, str3, z);
    }

    public BSV(EnumC56809SWr enumC56809SWr, EnumC25988CMi enumC25988CMi, String str, String str2, String str3, List list, boolean z) {
        this.A03 = str;
        this.A04 = str2;
        this.A00 = enumC25988CMi;
        this.A01 = enumC56809SWr;
        this.A05 = str3;
        this.A06 = z;
        this.A02 = list;
    }
}
