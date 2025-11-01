package p000X;

import androidx.compose.runtime.LaunchedEffectImpl;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Arrays;
import kotlin.jvm.functions.Function2;

/* renamed from: X.SnF */
/* loaded from: classes11.dex */
public abstract class AbstractC57435SnF {
    public static final MutableState A00(InterfaceC10960Sg interfaceC10960Sg, C0WF c0wf) {
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) TUZ.A04(c11000Sk, AbstractC57778Sv0.A00);
        Lifecycle.State state = Lifecycle.State.STARTED;
        C0AR c0ar = C0AR.A00;
        Object value = c0wf.getValue();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Object[] objArr = {c0wf, lifecycle, state, c0ar};
        boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, c0ar, interfaceC10960Sg.AEe(3), interfaceC10960Sg.AEi(lifecycle)) | interfaceC10960Sg.AEi(c0wf);
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (zA1S || objA0G == C10950Sf.A00) {
            objA0G = new C22684Apk(c0wf, c0ar, lifecycle, state, null, 4);
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        Object objA0G2 = C11000Sk.A0G(c11000Sk);
        Object obj = C10950Sf.A00;
        if (objA0G2 == obj) {
            objA0G2 = AbstractC58634Ta7.A03(value);
            C11000Sk.A0n(c11000Sk, objA0G2);
        }
        MutableState mutableState = (MutableState) objA0G2;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zAEi = interfaceC10960Sg.AEi(objA0G);
        Object objA0G3 = C11000Sk.A0G(c11000Sk);
        if (zAEi || objA0G3 == obj) {
            objA0G3 = new C22389Akp(mutableState, objA0G, null, 13);
            C11000Sk.A0n(c11000Sk, objA0G3);
        }
        Function2 function2 = (Function2) objA0G3;
        InterfaceC09530Lf interfaceC09530Lf = c11000Sk.A0U;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
        boolean zAEg = false;
        for (Object obj2 : objArrCopyOf2) {
            zAEg |= interfaceC10960Sg.AEg(obj2);
        }
        Object objA0G4 = C11000Sk.A0G(c11000Sk);
        if (zAEg || objA0G4 == obj) {
            C11000Sk.A0n(c11000Sk, new LaunchedEffectImpl(interfaceC09530Lf, function2));
        }
        return mutableState;
    }
}
