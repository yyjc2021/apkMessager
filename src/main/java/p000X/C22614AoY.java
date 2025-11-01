package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22614AoY extends C0JW {
    public int A00;
    public C1CQ A01;
    public C1CQ A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public List A08;
    public boolean A09;

    public static /* synthetic */ C22614AoY A00(C22614AoY c22614AoY, C1CQ c1cq, C1CQ c1cq2, int i) {
        String str = c22614AoY.A06;
        String str2 = c22614AoY.A03;
        String str3 = c22614AoY.A04;
        int i2 = c22614AoY.A00;
        List list = c22614AoY.A07;
        List list2 = c22614AoY.A08;
        if ((i & 128) != 0) {
            c1cq2 = c22614AoY.A02;
        }
        String str4 = c22614AoY.A05;
        boolean z = c22614AoY.A09;
        C24750yX.A0G(str, 0);
        AbstractC22361AkM.A0y(1, str2, list, list2);
        C24750yX.A0G(c1cq2, 7);
        C22614AoY c22614AoY2 = new C22614AoY();
        c22614AoY2.A06 = str;
        c22614AoY2.A03 = str2;
        c22614AoY2.A04 = str3;
        c22614AoY2.A00 = i2;
        c22614AoY2.A07 = list;
        c22614AoY2.A08 = list2;
        c22614AoY2.A01 = c1cq;
        c22614AoY2.A02 = c1cq2;
        c22614AoY2.A05 = str4;
        c22614AoY2.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22614AoY2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22614AoY) {
                C22614AoY c22614AoY = (C22614AoY) obj;
                if (!C24750yX.areEqual(this.A06, c22614AoY.A06) || !C24750yX.areEqual(this.A03, c22614AoY.A03) || !C24750yX.areEqual(this.A04, c22614AoY.A04) || this.A00 != c22614AoY.A00 || !C24750yX.areEqual(this.A07, c22614AoY.A07) || !C24750yX.areEqual(this.A08, c22614AoY.A08) || this.A01 != c22614AoY.A01 || this.A02 != c22614AoY.A02 || !C24750yX.areEqual(this.A05, c22614AoY.A05) || this.A09 != c22614AoY.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A07, (((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A06)) + C18P.A05(this.A04)) * 31) + this.A00) * 31)))) + AbstractC93734aB.A04(this.A05)) * 31, this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PeopleYouMayKnowItem(userId=");
        sbA0k.append(this.A06);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(", profilePicUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC93724aA.A00(528));
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(526));
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC93724aA.A00(527));
        sbA0k.append(this.A08);
        sbA0k.append(", friendshipStatus=");
        sbA0k.append(this.A01);
        sbA0k.append(", lastFriendshipStatus=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC93724aA.A00(224));
        sbA0k.append(this.A05);
        sbA0k.append(AbstractC36434HSp.A00(65));
        sbA0k.append(this.A09);
        return C18P.A0o(sbA0k);
    }
}
