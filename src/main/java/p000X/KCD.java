package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* loaded from: classes8.dex */
public final class KCD implements InterfaceC44441Kwj {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C71D A02;
    public final /* synthetic */ InterfaceC30137E9x A03;
    public final /* synthetic */ GalleryMediaItem A04;

    public KCD(Context context, FbUserSession fbUserSession, C71D c71d, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        this.A02 = c71d;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = galleryMediaItem;
        this.A03 = interfaceC30137E9x;
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUj(EFY efy, int i) {
        ((C32993Fgs) C273318u.A05(this.A00, 101088)).A00(new KCG(this.A04, this.A03, 0));
    }

    @Override // p000X.InterfaceC44441Kwj
    public void CUk(EFY efy) {
        this.A03.C2f();
    }
}
