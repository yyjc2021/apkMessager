package p000X;

import android.os.Bundle;
import com.facebook.xapp.messaging.events.common.lifecycle.OnCreate;
import com.facebook.xapp.messaging.events.common.lifecycle.OnSaveInstanceState;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState;
import java.io.Serializable;
import java.util.UUID;

/* renamed from: X.6XF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6XF implements InterfaceC30531Og {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C6XG c6xg;
        UUID uuidA00;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -1991585123:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                    OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                    C24750yX.A0G(onThreadOpened, 0);
                    c6xg = (C6XG) onThreadOpened.A00.A00(68549);
                    if (c6xg.A00 == null) {
                        uuidA00 = AbstractC066106z.A00();
                        break;
                    } else {
                        return;
                    }
                }
                throw C18P.A0c(str);
            case -378887221:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadSaveInstanceState")) {
                    OnThreadSaveInstanceState onThreadSaveInstanceState = (OnThreadSaveInstanceState) interfaceC872644c;
                    C24750yX.A0G(onThreadSaveInstanceState, 0);
                    UUID uuid = ((C6XG) onThreadSaveInstanceState.A00.A00(68549)).A00;
                    if (uuid != null) {
                        ((OnSaveInstanceState) onThreadSaveInstanceState).A00.putSerializable("saved_thread_session_id", uuid);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                    OnThreadClosed onThreadClosed = (OnThreadClosed) interfaceC872644c;
                    C24750yX.A0G(onThreadClosed, 0);
                    c6xg = (C6XG) onThreadClosed.A00.A00(68549);
                    uuidA00 = null;
                    break;
                }
                throw C18P.A0c(str);
            case 1961667376:
                if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadCreate")) {
                    OnThreadCreate onThreadCreate = (OnThreadCreate) interfaceC872644c;
                    C24750yX.A0G(onThreadCreate, 0);
                    c6xg = (C6XG) onThreadCreate.A00.A00(68549);
                    Bundle bundle = ((OnCreate) onThreadCreate).A00;
                    Serializable serializable = bundle != null ? bundle.getSerializable("saved_thread_session_id") : null;
                    if (!(serializable instanceof UUID) || (uuidA00 = (UUID) serializable) == null) {
                        return;
                    }
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
        c6xg.A00 = uuidA00;
    }
}
