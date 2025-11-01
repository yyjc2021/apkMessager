package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;
import java.util.List;

/* renamed from: X.EsK */
/* loaded from: classes7.dex */
public final class C31768EsK extends C0JW {
    public int A00;
    public List A01;
    public boolean A02;
    public final int A03;
    public final DataSourceIdentifier A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C31768EsK(DataSourceIdentifier dataSourceIdentifier, String str, String str2, String str3, List list, int i, int i2, boolean z) {
        AbstractC165637oT.A1P(str, str2, str3);
        C24750yX.A0G(dataSourceIdentifier, 5);
        this.A07 = str;
        this.A05 = str2;
        this.A03 = i;
        this.A06 = str3;
        this.A04 = dataSourceIdentifier;
        this.A00 = i2;
        this.A01 = list;
        this.A02 = z;
    }

    public static C31768EsK A00(DataSourceIdentifier dataSourceIdentifier, String str, String str2, String str3) {
        return new C31768EsK(dataSourceIdentifier, str, str2, str3, C17700kr.A00, 0, 0, false);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31768EsK) {
                C31768EsK c31768EsK = (C31768EsK) obj;
                if (!C24750yX.areEqual(this.A07, c31768EsK.A07) || !C24750yX.areEqual(this.A05, c31768EsK.A05) || this.A03 != c31768EsK.A03 || !C24750yX.areEqual(this.A06, c31768EsK.A06) || !C24750yX.areEqual(this.A04, c31768EsK.A04) || this.A00 != c31768EsK.A00 || !C24750yX.areEqual(this.A01, c31768EsK.A01) || this.A02 != c31768EsK.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, (AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A06, (AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A07)) + this.A03) * 31)) + this.A00) * 31) + AbstractC56782gY.A02(this.A02);
    }
}
