package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;

/* renamed from: X.CcA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26358CcA {
    public static final BRJ A00(Context context, FbUserSession fbUserSession, CKX ckx) {
        C24750yX.A0I(context, fbUserSession);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 99560);
        U9Q u9q = EnumC25945CKr.A03.iconColor;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0N);
        C52 c52 = new C52(EnumC34131dQ.A7Z, u9q);
        String strA0t = C18N.A0t(context, 2132034043);
        int i = ((C4C0) c29931LmA0L.get()).A00.A00;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        return new BRJ(null, ckx, c52, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, i), null, strA0t, null);
    }
}
