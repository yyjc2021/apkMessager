package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGl extends AbstractC878046y {
    public static final TFA A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        TFA tfa = new TFA();
        tfa.A02 = fbUserSessionA0A;
        Context contextA0D = C18N.A0D();
        tfa.A00 = contextA0D;
        tfa.A03 = AbstractC29061Hl.A02(fbUserSessionA0A, 163918);
        Object systemService = contextA0D.getSystemService(AnonymousClass000.A00(246));
        C24750yX.A0K(systemService, AnonymousClass000.A00(141));
        tfa.A01 = (LayoutInflater) systemService;
        tfa.A04 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tfa;
    }
}
