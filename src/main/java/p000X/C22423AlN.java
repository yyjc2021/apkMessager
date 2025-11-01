package p000X;

import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AlN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C22423AlN {
    public final Iterable A00;

    public C22423AlN(Function1... function1Arr) {
        C24750yX.A0G(function1Arr, 1);
        this.A00 = AbstractC061004r.A0D(function1Arr);
    }

    public final boolean A00(GalleryMediaItem galleryMediaItem) {
        C24750yX.A0G(galleryMediaItem, 0);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            if (!AbstractC165627oS.A1Z(galleryMediaItem, (Function1) it.next())) {
                return false;
            }
        }
        return true;
    }
}
