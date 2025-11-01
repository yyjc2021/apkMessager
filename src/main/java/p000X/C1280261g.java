package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.61g */
/* loaded from: classes4.dex */
public final class C1280261g {
    public final C273418w A00;

    public C1280261g() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A00 = c273418wA00;
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36322821890461065L);
    }

    public final List A00() {
        List listA0w = C18O.A0w(C18O.A0k(AbstractC93744aC.A0L(this.A00), 36886587887388332L), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            C18N.A1L(AbstractC18130li.A0A(AnonymousClass001.A0h(it)), arrayListA1R);
        }
        return arrayListA1R;
    }

    public final boolean A01() {
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A00.A00.get())).AcD(C1DO.A07, 36322821890592139L);
    }

    public final boolean A02() {
        return ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A00.A00.get())).AcD(C1DO.A07, 36322821890657676L);
    }

    public final boolean A03(ThreadKey threadKey) {
        if (threadKey.A1R() || threadKey.A1H()) {
            return A01();
        }
        if (threadKey.A15() && A02()) {
            return C18N.A1V(C1DO.A07, AbstractC93744aC.A0L(this.A00), 36322821890526602L);
        }
        return false;
    }
}
