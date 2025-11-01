package p000X;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* renamed from: X.4AU */
/* loaded from: classes3.dex */
public abstract class C4AU {
    static {
        C24750yX.A0C(C101804pE.A00("WorkForegroundRunnable"));
    }

    public static final Object A00(Context context, InterfaceC50426OSe interfaceC50426OSe, AbstractC44838L7w abstractC44838L7w, C101824pG c101824pG, InterfaceC161337gx interfaceC161337gx, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        if (c101824pG.A0K && Build.VERSION.SDK_INT < 31) {
            Executor executor = ((C102044pc) interfaceC161337gx).A02;
            C24750yX.A0C(executor);
            Object objA00 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC102594qe.A00(executor), new C22561Ang(abstractC44838L7w, c101824pG, interfaceC50426OSe, context, (InterfaceC09350Kg) null, 7));
            if (objA00 == C0AY.A02) {
                return objA00;
            }
        }
        return C0Es.A00;
    }
}
