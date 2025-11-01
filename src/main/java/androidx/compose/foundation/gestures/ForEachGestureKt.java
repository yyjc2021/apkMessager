package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22361AkM;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PP;
import p000X.C22460Am0;
import p000X.C42811uK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60172UCc;
import p000X.InterfaceC60174UCe;
import p000X.S6O;
import p000X.SUB;
import p000X.TCs;
import p000X.U0V;
import p000X.U3P;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class ForEachGestureKt {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC60174UCe interfaceC60174UCe, SUB sub, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        int size;
        int i;
        if (C22460Am0.A02(2, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(2, interfaceC09350Kg);
            }
        }
        Object objAAj = c22460Am0.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        if (i3 == 0) {
            C0AX.A01(objAAj);
            List list = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                if (AbstractC56225RyY.A0Y(list, i4).A0D) {
                    c22460Am0.A01 = interfaceC60174UCe;
                    c22460Am0.A02 = sub;
                    c22460Am0.A00 = 1;
                    objAAj = interfaceC60174UCe.AAj(sub, c22460Am0);
                    if (objAAj == c0ay) {
                    }
                    List list2 = ((TCs) objAAj).A03;
                    size = list2.size();
                    i = 0;
                    while (i < size) {
                    }
                    return C0Es.A00;
                }
            }
            return C0Es.A00;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        sub = (SUB) c22460Am0.A02;
        interfaceC60174UCe = (InterfaceC60174UCe) c22460Am0.A01;
        C0AX.A01(objAAj);
        List list22 = ((TCs) objAAj).A03;
        size = list22.size();
        i = 0;
        while (i < size) {
            if (AbstractC56225RyY.A0Y(list22, i).A0D) {
                c22460Am0.A01 = interfaceC60174UCe;
                c22460Am0.A02 = sub;
                c22460Am0.A00 = 1;
                objAAj = interfaceC60174UCe.AAj(sub, c22460Am0);
                if (objAAj == c0ay) {
                    return c0ay;
                }
                List list222 = ((TCs) objAAj).A03;
                size = list222.size();
                i = 0;
                while (i < size) {
                }
            } else {
                i++;
            }
        }
        return C0Es.A00;
    }

    public static final Object A01(InterfaceC60172UCc interfaceC60172UCc, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C0AY c0ay;
        C0Es c0Es;
        U0V u0v = new U0V(function2, interfaceC09350Kg.getContext(), null, 0);
        S6O s6o = (S6O) interfaceC60172UCc;
        C42811uK c42811uKA0u = AbstractC22361AkM.A0u(interfaceC09350Kg);
        C0002x1c3886a3 c0002x1c3886a3 = new C0002x1c3886a3(s6o, c42811uKA0u);
        synchronized (s6o.A07) {
            s6o.A06.A0E(c0002x1c3886a3);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
            InterfaceC09350Kg interfaceC09350KgA02 = C0AV.A02(C0AV.A01(c0002x1c3886a3, c0002x1c3886a3, u0v));
            c0ay = C0AY.A02;
            C0PP c0pp = new C0PP();
            c0pp.A00 = interfaceC09350KgA02;
            c0pp.result = c0ay;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c0Es = C0Es.A00;
            c0pp.resumeWith(c0Es);
        }
        c42811uKA0u.BUr(U3P.A00(c0002x1c3886a3, 19));
        Object objA0F = c42811uKA0u.A0F();
        return objA0F == c0ay ? objA0F : c0Es;
    }
}
