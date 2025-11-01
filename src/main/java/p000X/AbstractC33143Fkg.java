package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fkg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33143Fkg {
    public static final BRJ A00(Context context, FbUserSession fbUserSession, CKX ckx, boolean z) {
        C4C0 c4c0 = (C4C0) C272118f.A01(82859);
        U9Q u9q = EnumC25945CKr.A03.iconColor;
        int i = 2132034190;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4v;
        if (z) {
            i = 2132034180;
            enumC34131dQ = EnumC34131dQ.A47;
        }
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 1);
        SpecialDrawerFolderKey specialDrawerFolderKey = new SpecialDrawerFolderKey();
        specialDrawerFolderKey.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52 c52 = new C52(enumC34131dQ, u9q);
        String strA0t = C18N.A0t(context, i);
        int i2 = c4c0.A00.A00;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        return new BRJ(null, ckx, c52, specialDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, i2), null, strA0t, null);
    }
}
