package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.7wB */
/* loaded from: classes5.dex */
public final class C169567wB {
    public static final C169567wB A00 = new C169567wB();

    public final boolean A00(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(fbUserSession, 1);
        if (!C9z7.A01(interfaceC164647mX)) {
            return false;
        }
        AbstractC272018e.A05(68355);
        return C149516xq.A00(fbUserSession);
    }

    public final boolean A01(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(fbUserSession, 1);
        if (!(interfaceC164647mX instanceof C5WZ)) {
            return false;
        }
        ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (((Photo) it.next()).A00 == 1) {
                AbstractC272018e.A05(68355);
                return C149516xq.A00(fbUserSession);
            }
        }
        return false;
    }
}
