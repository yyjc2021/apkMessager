package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.85Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85Y {
    public static final C85Y A00 = new C85Y();

    public static final boolean A00(List list) {
        Integer num;
        Photo photo = (Photo) AbstractC12100Xa.A0V(list);
        if (photo == null || (num = photo.A0B) == null) {
            return false;
        }
        if (num.intValue() == list.size()) {
            return false;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Photo photo2 = (Photo) it.next();
            if (photo2.A0A == null || photo2.A0B == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A01(List list, boolean z) {
        boolean z2;
        C24750yX.A0G(list, 0);
        if (z) {
            z2 = A00(list);
        }
        Photo photo = (Photo) AbstractC12100Xa.A0V(list);
        Integer num = photo != null ? photo.A0B : null;
        return (!z2 || num == null) ? list.size() : num.intValue();
    }
}
