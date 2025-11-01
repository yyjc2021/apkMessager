package p000X;

import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.settings.plugins.iadrawer.drawerheader.MeSettingsDrawerHeaderImplementation;

/* loaded from: classes6.dex */
public final class DKZ implements C4FL {

    /* renamed from: $t */
    public final int f1236$t;
    public final Object A00;

    public DKZ(Object obj, int i) {
        this.f1236$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4FL
    public final void Br1() {
        switch (this.f1236$t) {
            case 0:
                C23155Ay7 c23155Ay7 = (C23155Ay7) this.A00;
                C0WC c0wc = c23155Ay7.A0D;
                C42261tN c42261tN = c23155Ay7.A08;
                c0wc.D60(c42261tN != null ? ((C4C0) c42261tN).A00 : C42271tO.A02);
                break;
            case 1:
                C124085sn c124085sn = (C124085sn) this.A00;
                FolderNameDrawerFolderKey folderNameDrawerFolderKey = C124085sn.A0G;
                for (C124385tO c124385tO : c124085sn.A0C) {
                    C42261tN.A00(c124385tO.A00, c124385tO.A01);
                }
                break;
            case 2:
                ((AbstractC140106h3) ((MeSettingsDrawerHeaderImplementation) this.A00).A0B.A00).A1a();
                break;
        }
    }
}
