package p000X;

import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;

/* renamed from: X.7VJ */
/* loaded from: classes4.dex */
public abstract class C7VJ {
    public static final MediaResource A00(GalleryMediaItem galleryMediaItem, boolean z) {
        C24750yX.A0G(galleryMediaItem, 0);
        String str = galleryMediaItem.A09;
        C24750yX.A0C(str);
        C5VO c5vo = AbstractC18130li.A0V(str, "gif", false) ? C5VO.A03 : C24750yX.A0W("image/", 1, str) ? C5VO.A0G : C5VO.A0I;
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A05 = galleryMediaItem.A03;
        c5vsA00.A07 = galleryMediaItem.A05;
        c5vsA00.A00 = galleryMediaItem.A00;
        c5vsA00.A08 = galleryMediaItem.A04;
        c5vsA00.A0x = str;
        c5vsA00.A0R = c5vo;
        Uri uri = galleryMediaItem.A06;
        C24750yX.A0C(uri);
        c5vsA00.A0G = uri;
        c5vsA00.A1F = true;
        c5vsA00.A0Q = z ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
        c5vsA00.A04 = galleryMediaItem.A02;
        return AbstractC93734aB.A0p(c5vsA00);
    }
}
