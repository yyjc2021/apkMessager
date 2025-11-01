package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;

/* renamed from: X.DHx */
/* loaded from: classes6.dex */
public final class C28000DHx implements E76 {
    public final Context A01;
    public final FbUserSession A02;
    public final C26960CmO A04;
    public final DrawerFolderKey A05;
    public final MigColorScheme A07;
    public final C4H2 A03 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A06 = C1YE.A01;

    public C28000DHx(Context context, FbUserSession fbUserSession, C26960CmO c26960CmO, DrawerFolderKey drawerFolderKey, MigColorScheme migColorScheme) {
        this.A01 = context;
        this.A07 = migColorScheme;
        this.A05 = drawerFolderKey;
        this.A04 = c26960CmO;
        this.A02 = fbUserSession;
    }

    @Override // p000X.E76
    public ArrayList AX4(C0Kf c0Kf, C41681s6 c41681s6, HeterogeneousMap heterogeneousMap) {
        C1Y5.A04.getAndIncrement();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.home.drawer.components.folderaccessorycomponents.FolderAccessoryComponentsInterfaceSpec", "getAccessoryComponent");
        try {
            int i = this.A00;
            if (i == -1) {
                i = 0;
                this.A00 = 0;
            }
            return AnonymousClass001.A0u(i);
        } finally {
            c1ye.A00();
        }
    }
}
