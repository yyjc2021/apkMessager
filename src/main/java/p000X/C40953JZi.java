package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZi */
/* loaded from: classes8.dex */
public final class C40953JZi {
    public EnumC84823wx A00;
    public J9H A01;
    public C40351JAu A02;
    public JZW A03;
    public EnumC40032Iyw A04;
    public Integer A05;
    public String A06;
    public String A07;

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C40953JZi(EnumC84823wx enumC84823wx, J9H j9h, C40351JAu c40351JAu, JZW jzw, Integer num, String str, String str2, int i) {
        EnumC40032Iyw enumC40032Iyw;
        String str3;
        int iHashCode = str2.hashCode();
        if (iHashCode != -2113236743) {
            if (iHashCode == -1287375043) {
                enumC40032Iyw = str2.equals("RESTAURANT") ? EnumC40032Iyw.A1D : enumC40032Iyw;
                c40351JAu = (i & 16) != 0 ? null : c40351JAu;
                enumC84823wx = (i & 128) != 0 ? null : enumC84823wx;
                C18P.A1J(str, num);
                this.A06 = str;
                this.A07 = str2;
                this.A05 = num;
                this.A04 = enumC40032Iyw;
                this.A02 = c40351JAu;
                this.A03 = jzw;
                this.A01 = j9h;
                this.A00 = enumC84823wx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            str3 = iHashCode == 73549584 ? "MOVIE" : "TV_SHOWS";
            if ((i & 16) != 0) {
            }
            if ((i & 128) != 0) {
            }
            C18P.A1J(str, num);
            this.A06 = str;
            this.A07 = str2;
            this.A05 = num;
            this.A04 = enumC40032Iyw;
            this.A02 = c40351JAu;
            this.A03 = jzw;
            this.A01 = j9h;
            this.A00 = enumC84823wx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        enumC40032Iyw = str2.equals(str3) ? EnumC40032Iyw.A0c : EnumC40032Iyw.A0P;
        if ((i & 16) != 0) {
        }
        if ((i & 128) != 0) {
        }
        C18P.A1J(str, num);
        this.A06 = str;
        this.A07 = str2;
        this.A05 = num;
        this.A04 = enumC40032Iyw;
        this.A02 = c40351JAu;
        this.A03 = jzw;
        this.A01 = j9h;
        this.A00 = enumC84823wx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40953JZi) {
                C40953JZi c40953JZi = (C40953JZi) obj;
                if (!C24750yX.areEqual(this.A06, c40953JZi.A06) || !C24750yX.areEqual(this.A07, c40953JZi.A07) || this.A05 != c40953JZi.A05 || this.A04 != c40953JZi.A04 || !C24750yX.areEqual(this.A02, c40953JZi.A02) || !C24750yX.areEqual(this.A03, c40953JZi.A03) || !C24750yX.areEqual(this.A01, c40953JZi.A01) || this.A00 != c40953JZi.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A06));
        int iIntValue = this.A05.intValue();
        return ((AnonymousClass002.A03(this.A03, (AnonymousClass002.A03(this.A04, AbstractC93754aD.A05(1 != iIntValue ? "MESSENGER" : "IG_DIRECT", iIntValue, iA04)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupParams(entity=");
        sbA0k.append(this.A06);
        sbA0k.append(", type=");
        sbA0k.append(this.A07);
        sbA0k.append(", surface=");
        Integer num = this.A05;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "MESSENGER" : "IG_DIRECT" : StrictModeDI.empty);
        sbA0k.append(", placeholderIconName=");
        sbA0k.append(this.A04);
        sbA0k.append(", cachedAiLookupResponseData=");
        sbA0k.append(this.A02);
        sbA0k.append(", aiLookupUIConfig=");
        sbA0k.append(this.A03);
        sbA0k.append(", aiLookupLoggerConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", genAiTenantUrl=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
