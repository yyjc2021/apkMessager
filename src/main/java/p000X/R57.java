package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class R57 implements InterfaceC164187lj {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ InterfaceC44264Ktl A02;
    public final /* synthetic */ C53970Qk7 A03;

    public R57(Context context, Uri uri, InterfaceC44264Ktl interfaceC44264Ktl, C53970Qk7 c53970Qk7) {
        this.A02 = interfaceC44264Ktl;
        this.A03 = c53970Qk7;
        this.A00 = context;
        this.A01 = uri;
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void Bvk(C2D2 c2d2) {
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void CEJ(C1291466p c1291466p, String str) {
    }

    @Override // p000X.InterfaceC164187lj
    public void CFS(C1290466e c1290466e, String str) throws FileNotFoundException {
        String path;
        String path2;
        InputStream inputStreamOpenInputStream = null;
        if (c1290466e == null) {
            C18960nH.A0E("[MP] FrescoMediaManager", "processed metadata is null");
        } else if (!C53970Qk7.A01(c1290466e, str)) {
            Uri uri = c1290466e.A01;
            if ((uri == null || (path2 = uri.getPath()) == null || !AnonymousClass001.A1V(path2)) && ((uri = c1290466e.A00) == null || (path = uri.getPath()) == null || !AnonymousClass001.A1V(path))) {
                C2CI.A00().A0A().A0A(C53970Qk7.A00(this.A01, c1290466e), C53970Qk7.A01).DDv(new C37844Hyj(this.A02, 2), C1E5.A01);
                return;
            }
            inputStreamOpenInputStream = this.A00.getContentResolver().openInputStream(uri);
        }
        this.A02.BwR(inputStreamOpenInputStream);
    }
}
