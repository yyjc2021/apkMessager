package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.HYi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36555HYi extends C0RQ implements Function3 {
    public final /* synthetic */ boolean $enableImmediateSubscriberCallbackForBgThreads;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ List $middleware;
    public final /* synthetic */ C80003nb $perfLogger;
    public final /* synthetic */ Function3 $storeCreator;
    public final /* synthetic */ AnonymousClass473 $userSession;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36555HYi(C80003nb c80003nb, AnonymousClass473 anonymousClass473, String str, List list, Function3 function3, boolean z) {
        super(3);
        this.$localCallId = str;
        this.$storeCreator = function3;
        this.$middleware = list;
        this.$userSession = anonymousClass473;
        this.$enableImmediateSubscriberCallbackForBgThreads = z;
        this.$perfLogger = c80003nb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int iA0U = C24750yX.A0U(obj, obj2);
        AtomicReference atomicReference = new AtomicReference();
        C36488HVg c36488HVg = new C36488HVg(new Function2[]{(Function2) obj, new C22461Am1(atomicReference, 16)}, 24);
        C44873L9n c44873L9n = new C44873L9n(atomicReference, 3);
        String str = this.$localCallId;
        Function3 function3 = this.$storeCreator;
        Function1[] function1Arr = (Function1[]) this.$middleware.toArray(new Function1[iA0U]);
        Object[] objArrCopyOf = Arrays.copyOf(function1Arr, function1Arr.length);
        C24750yX.A0G(objArrCopyOf, iA0U);
        InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) function3.invoke(c36488HVg, obj2, new HV9(objArrCopyOf, 15));
        C80113nm c80113nm = new C80113nm(this.$perfLogger, this.$userSession, str, c44873L9n, interfaceC44594KzE, this.$enableImmediateSubscriberCallbackForBgThreads);
        Function1 function1 = c80113nm.A00;
        c80113nm.CyV(C36568HYx.A00);
        List list = this.$middleware;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((Function1) it.next()).invoke(c80113nm));
        }
        C80003nb c80003nb = this.$perfLogger;
        C22477AmH c22477AmH = new C22477AmH(22, c80003nb, function1);
        c80113nm.CyV(new C22558And(this.$perfLogger, arrayListA1R, new C22449Alp(47, c80003nb, c80113nm), c80113nm, c22477AmH, new AtomicInteger(iA0U), this.$localCallId, 4));
        c80113nm.A01(new C187868si(c80113nm, 3), iA0U);
        return c80113nm;
    }
}
