package p000X;

import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Apz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22699Apz extends C0RQ implements Function1 {
    public static final C22699Apz A00 = new C22699Apz();

    public C22699Apz() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        GalleryMediaItem galleryMediaItem = (GalleryMediaItem) obj;
        C24750yX.A0G(galleryMediaItem, 0);
        String str = galleryMediaItem.A09;
        C24750yX.A0C(str);
        return AbstractC22353AkE.A0q(AbstractC18130li.A0V(str, "video", true));
    }
}
