package p000X;

import com.facebook.rtc.views.omnigrid.GridItemSize;
import com.facebook.user.model.UserKey;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.webrtc.legacy.videoengine.VideoSizeChangedListener;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AWI implements VideoSizeChangedListener {
    public final /* synthetic */ C1929798o A00;

    public AWI(C1929798o c1929798o) {
        this.A00 = c1929798o;
    }

    @Override // org.webrtc.legacy.videoengine.VideoSizeChangedListener
    public final void onVideoSizeChanged(int i, int i2) {
        C8KZ c8kz = (C8KZ) this.A00.A04.getValue();
        UserKey userKey = c8kz.A0J;
        if (userKey == null) {
            C78343kV.A03.A06("RemoteVideoParticipantPresenter", "Unexpected null mParticipantKey for onVideoSizeChanged", C18N.A1Z());
            return;
        }
        Function1 function1 = ((AbstractC191338zW) c8kz).A00.A00;
        String str = userKey.f3830id;
        C24750yX.A0C(str);
        C197669Tx c197669Tx = new C197669Tx();
        c197669Tx.A02 = str;
        c197669Tx.A01 = i;
        c197669Tx.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c197669Tx);
        C189568wO c189568wO = (C189568wO) C273418w.A0D(c8kz.A08);
        String str2 = userKey.f3830id;
        C24750yX.A0C(str2);
        C189568wO.A00();
        c189568wO.A00.put(str2, new GridItemSize(i, i2));
        C78343kV.A03.A05("ParticipantDecodedVideoSizeTracker", "Remote participant video size changed. User id: %s, width: %d, height: %d", C18O.A1a(str2, Integer.valueOf(i), i2));
        Iterator it = c189568wO.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC21971AdU) it.next()).CcQ();
        }
        if (C8KZ.A06(c8kz)) {
            C8KZ.A03(c8kz);
        }
    }
}
