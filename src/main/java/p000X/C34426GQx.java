package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQx */
/* loaded from: classes7.dex */
public final class C34426GQx {
    public static final AnonymousClass271 A00(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AbstractC165617oR.A1A(anonymousClass273A01);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2V();
        anonymousClass273A01.A2P(new C24936Bnp(null, EnumC45781zm.A02, migColorScheme, Float.valueOf(36.0f)));
        return anonymousClass273A01.A00;
    }

    public static final C2Q6 A01(FbUserSession fbUserSession, C44101wk c44101wk, BusinessInboxPlacedOrder businessInboxPlacedOrder, MigColorScheme migColorScheme, Class cls, String str) {
        C1GB c1gbA0R;
        C2Q5 c2q5 = new C2Q5();
        if (businessInboxPlacedOrder == null) {
            c1gbA0R = new C479929i();
        } else {
            c1gbA0R = AbstractC22359AkK.A0R(c44101wk, ((CuY) AbstractC272018e.A05(82280)).A00(C41681s6.A00(c44101wk), fbUserSession, businessInboxPlacedOrder, migColorScheme, null, new C43376KeO(fbUserSession, businessInboxPlacedOrder, str, 10), AnonymousClass001.A0Z(cls, businessInboxPlacedOrder.A03, AnonymousClass001.A0k()).hashCode()));
        }
        return AbstractC22354AkF.A0d(c1gbA0R, c2q5);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BusinessInboxPlacedOrder A02(C30798EcB c30798EcB) {
        String strName;
        String strA0n;
        HT4 ht4A0O;
        C24750yX.A0G(c30798EcB, 0);
        HT4 ht4A0P = ECF.A0P(c30798EcB, Ec9.class, -482235278);
        String strA0l = ht4A0P != null ? ht4A0P.A0l() : null;
        HT4 ht4A0J = C18N.A0J(c30798EcB, C30797EcA.class, 185007539, 2021723306);
        String strA0t = ht4A0J != null ? ht4A0J.A0t(1814466875) : null;
        String strA0m = c30798EcB.A0m();
        String strA0t2 = c30798EcB.A0t(640036448);
        String strA0t3 = c30798EcB.A0t(-391240450);
        FME fme = (FME) c30798EcB.A0h(FME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 222999587);
        if (fme == null || (strName = fme.name()) == null) {
            strName = "ORDER_DETAILS";
        }
        C24750yX.A0C(c30798EcB.A0c(845854766, Ec7.class, 1279782764));
        if (!AbstractC165607oQ.A0x(c30798EcB, Ec7.class, 845854766, 1279782764).isEmpty()) {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(c30798EcB, Ec7.class, 845854766, 1279782764), 0), C30795Ec6.class, -275245112, -258233443);
            if (immutableListA0x.isEmpty() || (strA0n = AbstractC165607oQ.A0G(immutableListA0x, 0).A0n()) == null) {
                HT4 ht4A0P2 = ECF.A0P(c30798EcB, Ec9.class, -482235278);
                strA0n = (ht4A0P2 == null || (ht4A0O = ECF.A0O(ht4A0P2, C30796Ec8.class, -1639178575)) == null) ? null : ht4A0O.A0n();
            }
        }
        if (strA0l == null || strA0t == null || strA0m == null || strA0t2 == null) {
            return null;
        }
        long jA07 = ECF.A07(c30798EcB, 1932333101);
        BusinessInboxPlacedOrder businessInboxPlacedOrder = new BusinessInboxPlacedOrder();
        businessInboxPlacedOrder.A01 = strA0l;
        businessInboxPlacedOrder.A02 = strA0t;
        businessInboxPlacedOrder.A03 = strA0m;
        businessInboxPlacedOrder.A04 = strName;
        businessInboxPlacedOrder.A05 = strA0t3;
        businessInboxPlacedOrder.A06 = strA0t2;
        businessInboxPlacedOrder.A00 = jA07;
        businessInboxPlacedOrder.A07 = strA0n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessInboxPlacedOrder;
    }
}
