package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cgj */
/* loaded from: classes6.dex */
public abstract class AbstractC26619Cgj {
    public static final C25859CHf A00(Context context, C42778KKz c42778KKz, Function1 function1) {
        C24750yX.A0G(context, 0);
        AnonymousClass473 anonymousClass473 = c42778KKz.A00;
        C29663DwI c29663DwI = C29663DwI.A00;
        C24750yX.A0G(c29663DwI, 4);
        C25878CHy c25878CHy = new C25878CHy();
        c25878CHy.A01 = anonymousClass473;
        c25878CHy.A00 = null;
        c25878CHy.A03 = false;
        c25878CHy.A02 = c29663DwI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C25859CHf c25859CHf = new C25859CHf();
        C28545DcZ c28545DcZ = new C28545DcZ();
        c28545DcZ.A00 = c25878CHy;
        c28545DcZ.A02 = function1;
        c28545DcZ.A01 = c42778KKz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25859CHf.setArguments(AbstractC41938Js5.A00(c28545DcZ, c25878CHy, anonymousClass473));
        return c25859CHf;
    }
}
