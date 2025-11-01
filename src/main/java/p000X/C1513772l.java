package p000X;

import android.net.Uri;
import android.util.LruCache;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.72l */
/* loaded from: classes4.dex */
public final class C1513772l implements InterfaceC22045Aeh {
    @Override // p000X.InterfaceC22045Aeh
    public long AZn(InterfaceC21908AcS interfaceC21908AcS) {
        Uri uri;
        String str;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (interfaceC164647mX instanceof C5WZ) {
            Photo photo = (Photo) AbstractC12100Xa.A0V(((C5WZ) interfaceC164647mX).A01);
            if (photo == null || (str = photo.A0G) == null) {
                return -1L;
            }
            LruCache lruCache = C0C4.A00;
            uri = Uri.parse(str);
        } else {
            if (!(interfaceC164647mX instanceof C113945We)) {
                return -1L;
            }
            uri = ((C113945We) interfaceC164647mX).A00.A0C;
        }
        if (uri != null) {
            return C66I.A00(uri);
        }
        return -1L;
    }
}
