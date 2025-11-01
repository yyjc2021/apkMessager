package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.ItT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39701ItT extends AbstractC40255J6s {
    public final String A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final boolean A05;

    public C39701ItT(String str, String str2, String str3, List list, boolean z) {
        C24750yX.A0G(list, 1);
        this.A04 = list;
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A05 = z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (obj instanceof KPV) {
                arrayListA0t.add(obj);
            }
        }
        this.A03 = arrayListA0t;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39701ItT) {
                C39701ItT c39701ItT = (C39701ItT) obj;
                if (!C24750yX.areEqual(this.A04, c39701ItT.A04) || !C24750yX.areEqual(this.A00, c39701ItT.A00) || !C24750yX.areEqual(this.A01, c39701ItT.A01) || !C24750yX.areEqual(this.A02, c39701ItT.A02) || this.A05 != c39701ItT.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((C18N.A06(this.A04) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02)) * 31, this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Active(rows=");
        sbA0k.append(this.A04);
        sbA0k.append(", metagenRequestId=");
        AbstractC36440HSv.A1P(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A02);
        sbA0k.append(", lockHeightWhileLoading=");
        return AbstractC36440HSv.A0i(sbA0k, this.A05);
    }
}
