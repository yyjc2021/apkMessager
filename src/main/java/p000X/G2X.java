package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G2X {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;

    public static final C31930Evw A00(FbUserSession fbUserSession, C41681s6 c41681s6, G2X g2x, UBW ubw, int i, int i2) throws Resources.NotFoundException {
        Context context = c41681s6.A0C;
        Resources resourcesA0F = C18N.A0F(context);
        String strA0k = AbstractC93744aC.A0k(resourcesA0F, i);
        C109875De c109875DeA00 = AbstractC22743Aqr.A00(resourcesA0F.getString(i2));
        C1087858z c1087858z = (C1087858z) C273418w.A0D(g2x.A02);
        C24750yX.A0K(c1087858z, "null cannot be cast to non-null type com.facebook.mds.litho.common.list.item.interfaces.ListItemLayoutCreator<com.facebook.mds.litho.common.list.item.interfaces.ListItem>");
        C24750yX.A0G(c1087858z, 5);
        C31930Evw c31930Evw = new C31930Evw();
        c31930Evw.A00 = fbUserSession;
        c31930Evw.A05 = strA0k;
        c31930Evw.A03 = c109875DeA00;
        c31930Evw.A02 = c1087858z;
        c31930Evw.A04 = ubw;
        c31930Evw.A01 = C273318u.A01(context, 66204);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31930Evw;
    }
}
