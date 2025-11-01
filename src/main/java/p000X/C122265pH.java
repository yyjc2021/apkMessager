package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;

/* renamed from: X.5pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C122265pH extends C0JW {
    public final int A00;
    public final long A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final List A07;
    public final List A08;
    public final boolean A09;

    public C122265pH(Integer num, String str, String str2, String str3, String str4, List list, List list2, int i, long j, boolean z) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(num, 6);
        C24750yX.A0G(list, 8);
        C24750yX.A0G(list2, 9);
        this.A06 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A09 = z;
        this.A00 = i;
        this.A02 = num;
        this.A05 = str4;
        this.A07 = list;
        this.A08 = list2;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C122265pH) {
                C122265pH c122265pH = (C122265pH) obj;
                if (!C24750yX.areEqual(this.A06, c122265pH.A06) || !C24750yX.areEqual(this.A03, c122265pH.A03) || !C24750yX.areEqual(this.A04, c122265pH.A04) || this.A09 != c122265pH.A09 || this.A00 != c122265pH.A00 || this.A02 != c122265pH.A02 || !C24750yX.areEqual(this.A05, c122265pH.A05) || !C24750yX.areEqual(this.A07, c122265pH.A07) || !C24750yX.areEqual(this.A08, c122265pH.A08) || this.A01 != c122265pH.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA01 = (AbstractC56782gY.A01((AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A06)) + C18P.A05(this.A04)) * 31, this.A09) + this.A00) * 31;
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "ACCEPTED";
                break;
            case 2:
                str = "DELETED";
                break;
            default:
                str = "INCOMING_REQUEST";
                break;
        }
        return AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A07, (AbstractC93754aD.A05(str, iIntValue, iA01) + AbstractC93734aB.A04(this.A05)) * 31)) + C18O.A00(this.A01);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FriendRequestItem(userId=");
        sbA0k.append(this.A06);
        sbA0k.append(", name=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC22351AkC.A00(16));
        sbA0k.append(this.A04);
        sbA0k.append(", hasMutualFriends=");
        sbA0k.append(this.A09);
        sbA0k.append(", mutualFriendsCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", friendRequestStatus=");
        Integer num = this.A02;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "ACCEPTED";
                    break;
                case 2:
                    str = "DELETED";
                    break;
                default:
                    str = "INCOMING_REQUEST";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", socialContext=");
        sbA0k.append(this.A05);
        sbA0k.append(", mutualFriendList=");
        sbA0k.append(this.A07);
        sbA0k.append(", mutualFriendProfilePicUrls=");
        sbA0k.append(this.A08);
        sbA0k.append(AbstractC22351AkC.A00(9));
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
