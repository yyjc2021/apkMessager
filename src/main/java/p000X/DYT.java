package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.List;

/* loaded from: classes6.dex */
public final class DYT implements InterfaceC30137E9x {
    public final int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final InterfaceC30137E9x A03;
    public final GalleryMediaItem A04;
    public final /* synthetic */ C71F A05;

    public DYT(Context context, FbUserSession fbUserSession, C71F c71f, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem, int i) {
        this.A05 = c71f;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A04 = galleryMediaItem;
        this.A01 = context;
        this.A03 = interfaceC30137E9x;
    }

    @Override // p000X.InterfaceC30137E9x
    public void C2f() {
        int i = this.A00;
        C71F c71f = this.A05;
        List list = c71f.A00;
        if (i == AnonymousClass001.A05(list)) {
            this.A03.C2f();
            return;
        }
        FbUserSession fbUserSession = this.A02;
        int i2 = i + 1;
        GalleryMediaItem galleryMediaItem = this.A04;
        Context context = this.A01;
        InterfaceC30137E9x interfaceC30137E9x = this.A03;
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        ((InterfaceC30108E8u) list.get(i2)).AEt(context, fbUserSession, new DYT(context, fbUserSession, c71f, interfaceC30137E9x, galleryMediaItem, i2), galleryMediaItem);
    }

    @Override // p000X.InterfaceC30137E9x
    public void Cfd(GalleryMediaItem galleryMediaItem) {
        this.A03.Cfd(galleryMediaItem);
    }
}
