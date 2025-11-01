package p000X;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.GJh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34348GJh {
    public static final C34348GJh A00 = new C34348GJh();
    public static final List A01 = AbstractC16250gj.A1H("familycenter.meta.com", "familycenter.instagram.com");

    public final boolean A00(Uri uri) {
        Uri uriA01 = GST.A01(uri);
        C24750yX.A0C(uriA01);
        List list = A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String host = uriA01.getHost();
                if (host != null && host.equalsIgnoreCase(strA0h)) {
                    return true;
                }
            }
        }
        return false;
    }
}
