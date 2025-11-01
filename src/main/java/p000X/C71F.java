package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.List;

/* renamed from: X.71F */
/* loaded from: classes4.dex */
public final class C71F implements InterfaceC30108E8u {
    public final List A00;

    public C71F(List list) {
        this.A00 = list;
    }

    @Override // p000X.InterfaceC30108E8u
    public void AEt(Context context, FbUserSession fbUserSession, InterfaceC30137E9x interfaceC30137E9x, GalleryMediaItem galleryMediaItem) {
        List list = this.A00;
        if (0 < list.size()) {
            ((InterfaceC30108E8u) list.get(0)).AEt(context, fbUserSession, new DYT(context, fbUserSession, this, interfaceC30137E9x, galleryMediaItem, 0), galleryMediaItem);
        }
    }
}
