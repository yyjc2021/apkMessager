package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.9z7, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C9z7 {
    public static final boolean A00(InterfaceC164647mX interfaceC164647mX) {
        if (!(interfaceC164647mX instanceof C5WZ)) {
            return false;
        }
        C4GG c4ggA0e = C18N.A0e(((C5WZ) interfaceC164647mX).A01);
        while (c4ggA0e.hasNext()) {
            if (((Photo) c4ggA0e.next()).A00 == 2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A01(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C5WZ) {
            ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    int i = ((Photo) it.next()).A00;
                    if (i == 1 || i == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
