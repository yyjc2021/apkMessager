package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* loaded from: classes8.dex */
public final class KCG implements InterfaceC44278Ktz {

    /* renamed from: $t */
    public final int f2390$t;
    public final Object A00;
    public final Object A01;

    public KCG(Object obj, Object obj2, int i) {
        this.f2390$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC44278Ktz
    public void CIF() {
        if (this.f2390$t == 0) {
            ((InterfaceC30137E9x) this.A00).Cfd((GalleryMediaItem) this.A01);
            return;
        }
        JQ4 jq4 = ((C37524HsJ) this.A01).A0F;
        if (jq4 != null) {
            MediaResource mediaResource = (MediaResource) this.A00;
            ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayPhotoGalleryFragment", 0);
            try {
                C39195Iiq.A03(jq4.A01, mediaResource);
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C0GM.A00(reqContextA04, th);
                    throw th2;
                }
            }
        }
    }
}
