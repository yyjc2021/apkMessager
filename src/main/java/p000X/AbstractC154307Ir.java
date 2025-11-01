package p000X;

import android.content.Context;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import java.util.LinkedHashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ir */
/* loaded from: classes4.dex */
public abstract class AbstractC154307Ir extends AbstractC878046y {
    public static final C124085sn A00(Object obj) {
        Context context = (Context) obj;
        FolderNameDrawerFolderKey folderNameDrawerFolderKey = C124085sn.A0G;
        C24750yX.A0G(context, 1);
        C124085sn c124085sn = new C124085sn();
        c124085sn.A00 = context;
        c124085sn.A0C = new LinkedHashSet();
        c124085sn.A04 = C273518x.A00(67982);
        c124085sn.A06 = C273518x.A00(82859);
        c124085sn.A07 = C273518x.A00(67444);
        c124085sn.A08 = C273318u.A01(context, 65552);
        c124085sn.A02 = C273518x.A00(68618);
        c124085sn.A01 = C273518x.A00(67762);
        c124085sn.A05 = C273318u.A00(67974);
        c124085sn.A09 = new DKZ(c124085sn, 1);
        c124085sn.A03 = C273518x.A00(99777);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c124085sn;
    }
}
