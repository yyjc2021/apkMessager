package p000X;

import androidx.compose.runtime.LaunchedEffectImpl;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TUE {
    public static final C57373SmD A00 = new C57373SmD();

    public static final C4D0 A00(InterfaceC10960Sg interfaceC10960Sg, InterfaceC09530Lf interfaceC09530Lf) {
        if (interfaceC09530Lf.get(InterfaceC880948m.A00) != null) {
            C2tq c2tq = new C2tq(null);
            c2tq.A0U(new C42821uL(AnonymousClass001.A0L("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"), false));
            return AbstractC42831uN.A02(c2tq);
        }
        InterfaceC09530Lf interfaceC09530Lf2 = ((C11000Sk) interfaceC10960Sg).A0U;
        C59877Tz9 c59877Tz9 = new C59877Tz9();
        c59877Tz9.A02 = interfaceC09530Lf2;
        c59877Tz9.A01 = interfaceC09530Lf;
        c59877Tz9.A00 = c59877Tz9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59877Tz9;
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, Object obj, Function1 function1) {
        boolean zAEg = interfaceC10960Sg.AEg(obj);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G == C10950Sf.A00) {
            C58612TZl c58612TZl = new C58612TZl();
            c58612TZl.A00 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11000Sk.A0n(c11000Sk, c58612TZl);
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, Object obj, Function2 function2) {
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        InterfaceC09530Lf interfaceC09530Lf = c11000Sk.A0U;
        boolean zAEg = interfaceC10960Sg.AEg(obj);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G == C10950Sf.A00) {
            C11000Sk.A0n(c11000Sk, new LaunchedEffectImpl(interfaceC09530Lf, function2));
        }
    }

    public static final void A03(InterfaceC10960Sg interfaceC10960Sg, Function1 function1, Object[] objArr) {
        boolean zAEg = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zAEg |= interfaceC10960Sg.AEg(obj);
        }
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G == C10950Sf.A00) {
            C58612TZl c58612TZl = new C58612TZl();
            c58612TZl.A00 = function1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11000Sk.A0n(c11000Sk, c58612TZl);
        }
    }
}
