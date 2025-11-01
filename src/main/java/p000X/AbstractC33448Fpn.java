package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;

/* renamed from: X.Fpn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33448Fpn {
    public static final BRJ A00(Context context, FbUserSession fbUserSession, CKX ckx) {
        boolean zA00 = ((C122635pv) C1C7.A02(null, fbUserSession, 83054)).A00();
        C4C0 c4c0 = (C4C0) C1C7.A02(null, fbUserSession, 99138);
        U9Q u9q = EnumC25945CKr.A03.iconColor;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0V);
        String strA0v = AbstractC22353AkE.A0v(context, zA00 ? 2132033307 : 2132025945);
        C52 c52 = new C52(zA00 ? EnumC34131dQ.A6z : EnumC34131dQ.A52, u9q);
        int i = c4c0.A00.A00;
        C33901cz c33901cz = C33901cz.A01;
        C24750yX.A0D(c33901cz);
        return new BRJ(null, ckx, c52, folderNameDrawerFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, i), null, strA0v, null);
    }
}
