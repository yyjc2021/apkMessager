package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.communitymessaging.communitylistmanagement.model.CommunityItem;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Atb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22903Atb implements Comparator {

    /* renamed from: $t */
    public final int f1025$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C22903Atb(Object obj, Object obj2, int i) {
        this.f1025$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompareTo;
        int iA01;
        int iA012;
        int i;
        switch (this.f1025$t) {
            case 0:
                int iCompare = ((Comparator) this.A01).compare(obj, obj2);
                return iCompare == 0 ? ((Comparator) this.A00).compare(((C58572TUr) obj).A04, ((C58572TUr) obj2).A04) : iCompare;
            case 1:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A00;
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A04(obj, 0);
                c36443HSz.A03(obj2);
                Object objA00 = AbstractC36680HbT.A00((C36624HaZ) this.A01, c36443HSz.A01(), interfaceC44543KyP);
                if (objA00 instanceof Integer) {
                    return ((Number) objA00).intValue();
                }
                AbstractC36971HgL.A02(AbstractC56223RyW.A00(101), "Got non-integer result while evaluating comparator predicate");
                return 0;
            case 2:
                MessengerAccountInfo messengerAccountInfo = (MessengerAccountInfo) obj;
                MessengerAccountInfo messengerAccountInfo2 = (MessengerAccountInfo) obj2;
                String str = ((FbUserSessionImpl) ((FbUserSession) this.A01)).A00;
                if (C24750yX.areEqual(str, messengerAccountInfo.A0A)) {
                    return -1;
                }
                if (C24750yX.areEqual(str, messengerAccountInfo2.A0A)) {
                    return 1;
                }
                boolean z = messengerAccountInfo.A0D;
                if (!z && messengerAccountInfo2.A0D) {
                    return -1;
                }
                boolean z2 = messengerAccountInfo2.A0D;
                if (z) {
                    if (!z2) {
                        return 1;
                    }
                } else if (!z2) {
                    return 0;
                }
                Map map = (Map) this.A00;
                String str2 = messengerAccountInfo.A05;
                if (str2 == null || messengerAccountInfo.A0A == null) {
                    iCompareTo = 1;
                } else {
                    String str3 = messengerAccountInfo2.A05;
                    iCompareTo = (str3 == null || messengerAccountInfo2.A0A == null) ? -1 : str2.compareTo(str3);
                }
                String str4 = messengerAccountInfo2.A0A;
                if (str4 == null || map.get(str4) == null) {
                    iA01 = 0;
                } else {
                    Object obj3 = map.get(str4);
                    if (obj3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    iA01 = AnonymousClass001.A01(obj3);
                }
                String str5 = messengerAccountInfo.A0A;
                if (str5 == null) {
                    return iCompareTo;
                }
                if (map.get(str5) == null) {
                    iA012 = 0;
                } else {
                    Object obj4 = map.get(str5);
                    if (obj4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    iA012 = AnonymousClass001.A01(obj4);
                }
                return (str4 == null || (i = iA01 - iA012) == 0) ? iCompareTo : i;
            case 3:
                Map map2 = (Map) this.A01;
                Number numberA0m = C18N.A0m(((CommunityItem) obj).A02, map2);
                Integer numValueOf = Integer.valueOf(numberA0m != null ? numberA0m.intValue() : AbstractC22352AkD.A02(this.A00));
                Number numberA0m2 = C18N.A0m(((CommunityItem) obj2).A02, map2);
                return C06B.A00(numValueOf, Integer.valueOf(numberA0m2 != null ? numberA0m2.intValue() : AbstractC22352AkD.A02(this.A00)));
            case 4:
                Map map3 = (Map) this.A01;
                C38102I7r c38102I7r = (C38102I7r) map3.get(((User) obj).A17);
                C38102I7r c38102I7r2 = (C38102I7r) map3.get(((User) obj2).A17);
                C58462jc c58462jcA0K = C18N.A0K(c38102I7r, 693933935, 684260477);
                if (c58462jcA0K != null && ((J5F) this.A00).A03.equals(c58462jcA0K.A0m())) {
                    return -1;
                }
                C58462jc c58462jcA0K2 = C18N.A0K(c38102I7r2, 693933935, 684260477);
                return (c58462jcA0K2 == null || !((J5F) this.A00).A03.equals(c58462jcA0K2.A0m())) ? 0 : 1;
            default:
                List list = (List) this.A01;
                Number number = (Number) obj2;
                HTZ htzA03 = C22741Aqp.A03((InterfaceC89304El) list.get(((Number) obj).intValue()));
                int i2 = htzA03 != null ? htzA03.getInt(81, 0) : 0;
                HTZ htzA032 = C22741Aqp.A03((InterfaceC89304El) list.get(number.intValue()));
                int i3 = htzA032 != null ? htzA032.getInt(81, 0) : 0;
                if (i2 != i3) {
                    return i2 < i3 ? -1 : 1;
                }
                return 0;
        }
    }
}
