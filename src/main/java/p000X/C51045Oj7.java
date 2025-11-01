package p000X;

import android.net.Uri;

/* renamed from: X.Oj7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51045Oj7 implements InterfaceC164187lj {
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ C22I A01;
    public final /* synthetic */ C53970Qk7 A02;

    public C51045Oj7(Uri uri, C22I c22i, C53970Qk7 c53970Qk7) {
        this.A02 = c53970Qk7;
        this.A00 = uri;
        this.A01 = c22i;
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void Bvk(C2D2 c2d2) {
    }

    @Override // p000X.InterfaceC164187lj
    public /* synthetic */ void CEJ(C1291466p c1291466p, String str) {
    }

    @Override // p000X.InterfaceC164187lj
    public void CFS(C1290466e c1290466e, String str) {
        String path;
        String path2;
        Uri uri = this.A00;
        C22I c22i = this.A01;
        C24750yX.A0G(c22i, 3);
        if (c1290466e == null) {
            C18960nH.A0E("[MP] FrescoMediaManager", "processed metadata is null");
        } else if (!C53970Qk7.A01(c1290466e, str)) {
            Uri uri2 = c1290466e.A01;
            if ((uri2 == null || (path2 = uri2.getPath()) == null || !AnonymousClass001.A1V(path2)) && ((uri2 = c1290466e.A00) == null || (path = uri2.getPath()) == null || !AnonymousClass001.A1V(path))) {
                C2CI.A00().A0A().A09(C53970Qk7.A00(uri, c1290466e), C53970Qk7.A01).DDv(new C37844Hyj(c22i, 3), C1E5.A01);
                return;
            } else {
                c22i.A05(uri2);
                return;
            }
        }
        c22i.A03();
    }
}
