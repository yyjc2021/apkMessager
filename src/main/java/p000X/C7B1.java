package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;

/* renamed from: X.7B1, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7B1 {
    public final C6PL A00(Integer num, String str, boolean z) {
        C18P.A1I(str, num);
        return new C6PL(num, str, RealtimeSinceBootClock.A00.now(), z);
    }

    public void A01(int i) {
        if (this instanceof C115655cG) {
            ((C115655cG) this).A00.ADL(new C6PP(C6PN.A05, null, null, null, i, RealtimeSinceBootClock.A00.now()));
        }
    }

    public void A02(int i) {
        if (this instanceof C115655cG) {
            ((C115655cG) this).A00.ADL(new C6PP(C6PN.A06, null, null, null, i, RealtimeSinceBootClock.A00.now()));
        }
    }

    public void A03(C6PL c6pl, int i) {
        if (this instanceof C115655cG) {
            ServiceEventCallbackImpl serviceEventCallbackImpl = ((C115655cG) this).A00;
            long j = c6pl.A00;
            serviceEventCallbackImpl.ADL(new C6PP(C6PN.A04, c6pl.A01.intValue() != 1 ? C6PO.A02 : C6PO.A03, Boolean.valueOf(c6pl.A03), c6pl.A02, i, j));
            serviceEventCallbackImpl.ADL(new C6PP(C6PN.A03, null, null, null, i, RealtimeSinceBootClock.A00.now()));
        }
    }

    public void A04(Integer num, String str, int i, boolean z) {
        if (this instanceof C115655cG) {
            ((C115655cG) this).A00.ADL(new C6PP(C6PN.A02, num.intValue() != 1 ? C6PO.A02 : C6PO.A03, Boolean.valueOf(z), str, i, RealtimeSinceBootClock.A00.now()));
        }
    }
}
