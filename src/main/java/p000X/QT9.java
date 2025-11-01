package p000X;

import android.content.Context;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QT9 {
    public static final R6N A00(InterfaceC56149Rwo interfaceC56149Rwo, QYK qyk, C54044Qmv c54044Qmv, QSX qsx) {
        C24750yX.A0G(qsx, 3);
        List listA14 = AbstractC50863Ofy.A14(PfR.A05, c54044Qmv.A00);
        if (listA14 == null || listA14.isEmpty()) {
            return null;
        }
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) interfaceC56149Rwo).A07.A00;
        if ((interfaceC56156Rwv instanceof R6N) && qsx.A11()) {
            C06D.A02(interfaceC56156Rwv);
            C24750yX.A0C(interfaceC56156Rwv);
            return (R6N) interfaceC56156Rwv;
        }
        R6N r6n = new R6N();
        r6n.A06 = qyk;
        r6n.A00 = 2;
        r6n.A0B = new TreeMap(new RX9((Function2) C55369Rgi.A00, 6));
        r6n.A0A = AnonymousClass001.A0w();
        r6n.A0E = new R6I[2];
        r6n.A09 = new C53541QNg(r6n);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r6n;
    }

    public static final void A01(Context context, InterfaceC56149Rwo interfaceC56149Rwo, InterfaceC56158Rwx interfaceC56158Rwx, R6N r6n, QSX qsx, List list, float f, boolean z) {
        C18Q.A0W(list, context, interfaceC56149Rwo);
        AbstractC165617oR.A1U(interfaceC56158Rwx, 7, qsx);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C53906QiN c53906QiN = (C53906QiN) it.next();
            MediaEffect mediaEffect = c53906QiN.A01;
            if (mediaEffect instanceof P6O) {
                QjH qjH = ((C51665OxI) interfaceC56149Rwo).A07.A03;
                C24750yX.A0C(qjH);
                C24750yX.A0K(mediaEffect, "null cannot be cast to non-null type com.facebook.compphoto.sdk.compilations.transcoder.MediaGraphMediaEffect");
                qjH.A03(((P6O) mediaEffect).A01);
            } else {
                if (!(mediaEffect instanceof P6P)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(mediaEffect, "unsupported media effect received by composite media graph wrapper: ", sbA0k);
                    throw AnonymousClass001.A0T(sbA0k.toString());
                }
                arrayListA0t.add(c53906QiN);
            }
        }
        if (arrayListA0t.isEmpty()) {
            return;
        }
        r6n.A01(context, ((C51665OxI) interfaceC56149Rwo).A01, interfaceC56158Rwx, arrayListA0t, f, z, qsx.A11(), qsx.A2H(), qsx.A1P());
    }
}
