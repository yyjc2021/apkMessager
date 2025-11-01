package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;

/* renamed from: X.GeH */
/* loaded from: classes7.dex */
public final class C34724GeH implements InterfaceC36368HPt {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public HNK A04;
    public C1YE A05;

    @Override // p000X.InterfaceC36368HPt
    public ArrayList ApF(C0Kf c0Kf) {
        C18N.A19();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "getFolder");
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

    @Override // p000X.InterfaceC36368HPt
    public void DDt() {
        C18N.A19();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "subscribe");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC36368HPt
    public void DHE() {
        C18N.A19();
        C1YE c1ye = this.A05;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "unsubscribe");
        c1ye.A00();
    }
}
