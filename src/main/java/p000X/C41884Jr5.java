package p000X;

import android.content.Context;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Jr5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41884Jr5 {
    public Context A00;
    public C0NH A01;
    public C1D3 A02;
    public InterfaceC76673fl A03;
    public String A04;

    public static ImmutableList A00(C40972Ja1 c40972Ja1) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = c40972Ja1.A0E.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0K = C18N.A0K((C38102I7r) it.next(), 693933935, 684260477);
            if (c58462jcA0K != null) {
                C1CP c1cp = new C1CP();
                c1cp.A04(c58462jcA0K.A0m());
                builderA0x.add((Object) new User(c1cp));
            }
        }
        return builderA0x.build();
    }

    public static boolean A01(C41884Jr5 c41884Jr5, C40972Ja1 c40972Ja1) {
        if (!A02(c41884Jr5, c40972Ja1)) {
            return false;
        }
        C4GG it = c40972Ja1.A0E.iterator();
        while (it.hasNext()) {
            C38102I7r c38102I7r = (C38102I7r) it.next();
            C58462jc c58462jcA0K = C18N.A0K(c38102I7r, 693933935, 684260477);
            if (c58462jcA0K != null && c41884Jr5.A04.equals(c58462jcA0K.A0m())) {
                Enum enumA0h = c38102I7r.A0h(MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1704809566);
                return enumA0h == MJ7.INITED || enumA0h == MJ7.TRANSFER_FAILED;
            }
        }
        return false;
    }

    public static boolean A02(C41884Jr5 c41884Jr5, C40972Ja1 c40972Ja1) {
        C4GG it = c40972Ja1.A0E.iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0K = C18N.A0K((C38102I7r) it.next(), 693933935, 684260477);
            if (c58462jcA0K != null && c41884Jr5.A04.equals(c58462jcA0K.A0m())) {
                return true;
            }
        }
        return false;
    }

    public boolean A03(C40972Ja1 c40972Ja1) {
        boolean zEquals;
        AbstractC36437HSs.A1Q(this.A03);
        User user = c40972Ja1.A0A;
        if (user == null) {
            this.A01.DBI(AnonymousClass001.A0Y(this), "Requester was null on the view model");
            zEquals = false;
        } else {
            zEquals = this.A04.equals(user.A17);
        }
        if (!zEquals) {
            return false;
        }
        C4GG it = c40972Ja1.A0E.iterator();
        while (it.hasNext()) {
            C38019I4m c38019I4mA0w = ((C38102I7r) it.next()).A0w();
            if (c38019I4mA0w != null && "R_PENDING_NUX".equals(c38019I4mA0w.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(23), 1059235906))) {
                return true;
            }
        }
        return false;
    }
}
