package androidx.room.util;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC102924rJ;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AR;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RU;
import p000X.C103744tA;
import p000X.C103784tG;
import p000X.C17K;
import p000X.C186478q6;
import p000X.C186488q7;
import p000X.C24750yX;
import p000X.C36912HfM;
import p000X.C42811uK;
import p000X.C44821L7c;
import p000X.C4D0;
import p000X.C79B;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.L74;
import p000X.RunnableC28840Dhd;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class DBUtil__DBUtil_androidKt {
    public static final Object A00(C79B c79b, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        Executor executor;
        C17K c17k;
        if (!c79b.A0F()) {
            C4D0 c4d0 = c79b.A05;
            if (c4d0 != null) {
                return AbstractC42681u7.A00(interfaceC09350Kg, c4d0.getCoroutineContext(), new L74(c79b, function1, null, 33));
            }
            C24750yX.A0O("coroutineScope");
            throw C0RU.createAndThrow();
        }
        L74 l74 = new L74((InterfaceC09350Kg) null, (Object) new C36912HfM(c79b, function1, null, 0), 26);
        C103744tA c103744tA = (C103744tA) interfaceC09350Kg.getContext().get(C103744tA.A02);
        if (c103744tA != null && (c17k = c103744tA.A01) != null) {
            return AbstractC42681u7.A00(interfaceC09350Kg, c17k, l74);
        }
        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        try {
            executor = c79b.A03;
        } catch (RejectedExecutionException e) {
            c42811uK.ADx(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        if (executor == null) {
            C24750yX.A0O("internalTransactionExecutor");
            throw C0RU.createAndThrow();
        }
        executor.execute(new RunnableC28840Dhd(c79b, context, l74, c42811uK));
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0095 A[PHI: r0
      0x0095: PHI (r0v7 java.lang.Object) = (r0v8 java.lang.Object), (r0v1 java.lang.Object) binds: [B:59:0x005a, B:66:0x0092] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(C79B c79b, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, boolean z, boolean z2) {
        C103784tG c103784tG;
        Object obj;
        Object obj2;
        Function1 function12 = function1;
        C79B c79b2 = c79b;
        boolean z3 = z;
        boolean z4 = z2;
        if (interfaceC09350Kg instanceof C103784tG) {
            c103784tG = (C103784tG) interfaceC09350Kg;
            int i = c103784tG.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c103784tG.label = i - Integer.MIN_VALUE;
            } else {
                c103784tG = new C103784tG(interfaceC09350Kg);
            }
        }
        Object objA03 = c103784tG.result;
        Object obj3 = C0AY.A02;
        int i2 = c103784tG.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    z4 = c103784tG.Z$1;
                    z3 = c103784tG.Z$0;
                    Object obj4 = c103784tG.L$1;
                    Object obj5 = c103784tG.L$0;
                    C0AX.A01(objA03);
                    obj2 = obj5;
                    obj = obj4;
                } else if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
            }
            C0AX.A01(objA03);
        }
        if (objA03 instanceof C0AK) {
            C0AX.A01(objA03);
        }
        if (c79b.A0F() && c79b.A0G() && c79b.A0E()) {
            Function2 c44821L7c = new C44821L7c(c79b2, null, function12, 3, z4, z3);
            c103784tG.label = 1;
            objA03 = c79b.A06(c103784tG, c44821L7c, z3);
            return objA03 != obj3 ? obj3 : objA03;
        }
        c103784tG.L$0 = c79b;
        c103784tG.L$1 = function12;
        c103784tG.Z$0 = z3;
        c103784tG.Z$1 = z4;
        c103784tG.label = 2;
        objA03 = A03(c79b, c103784tG, z4);
        obj2 = c79b2;
        obj = function12;
        if (objA03 == obj3) {
            return obj3;
        }
        C186488q7 c186488q7 = new C186488q7(obj2, obj, null, 1, z3, z4);
        c103784tG.L$0 = null;
        c103784tG.L$1 = null;
        c103784tG.label = 3;
        objA03 = AbstractC42681u7.A00(c103784tG, (InterfaceC09530Lf) objA03, c186488q7);
        if (objA03 != obj3) {
        }
    }

    public static final Object A02(C79B c79b, Function1 function1, boolean z, boolean z2) {
        C24750yX.A0G(c79b, 0);
        c79b.A09();
        if (c79b.A0F() && !c79b.A0E() && c79b.A08.get() != null) {
            throw AnonymousClass001.A0P("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
        C186488q7 c186488q7 = new C186488q7(c79b, function1, null, 0, z, z2);
        Thread.interrupted();
        return AbstractC102924rJ.A00(C0AR.A00, new C186478q6(null, c186488q7));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC09530Lf A03(C79B c79b, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C4D0 c4d0;
        String str;
        C17K c17k;
        if (c79b.A0F()) {
            C103744tA c103744tA = (C103744tA) interfaceC09350Kg.getContext().get(C103744tA.A02);
            if (c103744tA != null && (c17k = c103744tA.A01) != null) {
                C4D0 c4d02 = c79b.A05;
                if (c4d02 != null) {
                    InterfaceC09530Lf interfaceC09530LfPlus = c4d02.getCoroutineContext().plus(c17k);
                    if (interfaceC09530LfPlus != null) {
                        return interfaceC09530LfPlus;
                    }
                }
                str = "coroutineScope";
            }
            if (z) {
                InterfaceC09530Lf interfaceC09530Lf = c79b.A04;
                if (interfaceC09530Lf != null) {
                    return interfaceC09530Lf;
                }
                str = "transactionContext";
            }
            c4d0 = c79b.A05;
            if (c4d0 != null) {
            }
            str = "coroutineScope";
        } else {
            c4d0 = c79b.A05;
            if (c4d0 != null) {
                return c4d0.getCoroutineContext();
            }
            str = "coroutineScope";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
