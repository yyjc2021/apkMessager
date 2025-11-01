package p000X;

import android.net.Uri;
import com.facebook.messaging.rollcall.presentation.viewer.model.ContributionReactionsViewState;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.BQf */
/* loaded from: classes6.dex */
public final class C23902BQf extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Uri A04;
    public Uri A05;
    public EnumC34141dR A06;
    public ContributionReactionsViewState A07;
    public Integer A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23902BQf) {
                C23902BQf c23902BQf = (C23902BQf) obj;
                if (!C24750yX.areEqual(this.A0E, c23902BQf.A0E) || !C24750yX.areEqual(this.A0D, c23902BQf.A0D) || !C24750yX.areEqual(this.A0I, c23902BQf.A0I) || !C24750yX.areEqual(this.A0A, c23902BQf.A0A) || !C24750yX.areEqual(this.A0F, c23902BQf.A0F) || !C24750yX.areEqual(this.A04, c23902BQf.A04) || this.A01 != c23902BQf.A01 || this.A00 != c23902BQf.A00 || !C24750yX.areEqual(this.A05, c23902BQf.A05) || this.A0J != c23902BQf.A0J || !C24750yX.areEqual(this.A0G, c23902BQf.A0G) || !C24750yX.areEqual(this.A0H, c23902BQf.A0H) || Float.compare(0.0f, 0.0f) != 0 || !C24750yX.areEqual(this.A07, c23902BQf.A07) || this.A0Q != c23902BQf.A0Q || this.A0L != c23902BQf.A0L || this.A0P != c23902BQf.A0P || this.A0N != c23902BQf.A0N || this.A09 != c23902BQf.A09 || this.A0O != c23902BQf.A0O || this.A06 != c23902BQf.A06 || this.A02 != c23902BQf.A02 || this.A0M != c23902BQf.A0M || this.A0K != c23902BQf.A0K || !C24750yX.areEqual(this.A0B, c23902BQf.A0B) || this.A08 != c23902BQf.A08 || this.A03 != c23902BQf.A03 || !C24750yX.areEqual(this.A0C, c23902BQf.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        String str2;
        int iA01 = (((AbstractC56782gY.A01((((((((AnonymousClass001.A04(this.A0F, (AnonymousClass001.A04(this.A0I, AnonymousClass001.A04(this.A0D, AbstractC93734aB.A03(this.A0E))) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + this.A01) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A0J) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0H)) * 31;
        int iA00 = AbstractC56782gY.A00();
        int iA012 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((C18N.A01((iA01 + iA00) * 31, 0.0f) + AnonymousClass001.A00(this.A07)) * 31) + iA00) * 31) + iA00) * 31, this.A0Q), this.A0L), this.A0P), this.A0N);
        int iIntValue = this.A09.intValue();
        switch (iIntValue) {
            case 1:
                str = "NORMAL_UNSEND";
                break;
            case 2:
                str = "REMOVE_AS_CM_ADMOD";
                break;
            default:
                str = "NONE";
                break;
        }
        int iA04 = AnonymousClass001.A04(this.A0B, (AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A01(this.A02, AnonymousClass002.A03(this.A06, AbstractC56782gY.A01(AbstractC93754aD.A05(str, iIntValue, iA012), this.A0O))) + iA00) * 31, this.A0M), this.A0K) + iA00) * 31) * 31;
        int iIntValue2 = this.A08.intValue();
        switch (iIntValue2) {
            case 1:
                str2 = "MEDIA";
                break;
            case 2:
                str2 = "TEXT";
                break;
            case 3:
                str2 = "LINK";
                break;
            default:
                str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                break;
        }
        return AnonymousClass002.A01(this.A03, AbstractC93754aD.A05(str2, iIntValue2, iA04)) + AbstractC93734aB.A04(this.A0C);
    }
}
