package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;

/* renamed from: X.CdH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26426CdH {
    public static final BRJ A00(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        C4C0 c4c0 = (C4C0) C272118f.A01(67982);
        U9Q u9q = EnumC25945CKr.A03.iconColor;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0M);
        C52 c52 = new C52(EnumC34131dQ.A50, u9q);
        String strA0t = C18N.A0t(context, 2132023824);
        int i = c4c0.A00.A00;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        return new BRJ(null, CKX.A0I, c52, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, i), null, strA0t, null);
    }
}
