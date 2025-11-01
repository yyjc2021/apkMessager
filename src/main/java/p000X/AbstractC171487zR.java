package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: X.7zR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC171487zR {
    public static final Set A00(C28471Ev c28471Ev) {
        Iterable iterableA0p;
        C24750yX.A0G(c28471Ev, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        String strBGG = C1CO.A08().BGG(c28471Ev, "");
        C24750yX.A0C(strBGG);
        if (strBGG.length() == 0) {
            return C18170lm.A00;
        }
        List listA0N = AbstractC18130li.A0N(strBGG, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        if (listA0N.isEmpty()) {
            iterableA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA0N.listIterator(listA0N.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    iterableA0p = AbstractC12100Xa.A0p(listA0N, listIterator.nextIndex() + 1);
                    break;
                }
            }
            iterableA0p = C17700kr.A00;
        }
        return AbstractC12100Xa.A0x(iterableA0p);
    }
}
