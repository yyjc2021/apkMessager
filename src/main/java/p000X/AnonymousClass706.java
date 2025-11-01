package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.706, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass706 {
    public InterfaceC22152Agc A00;
    public final Map A01 = new C06A(0);

    public final void A00(InterfaceC21902AcM interfaceC21902AcM, InterfaceC22152Agc interfaceC22152Agc, InterfaceC22152Agc... interfaceC22152AgcArr) {
        ArrayList arrayListA0t;
        Map map = this.A01;
        Iterable iterable = (Iterable) map.get(interfaceC21902AcM);
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        if (iterable instanceof Collection) {
            arrayListA0t = AbstractC12100Xa.A0f(interfaceC22152Agc, (Collection) iterable);
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            AbstractC11850Vz.A05(iterable, arrayListA0t);
            arrayListA0t.add(interfaceC22152Agc);
        }
        ArrayList arrayList = new ArrayList(arrayListA0t.size() + interfaceC22152AgcArr.length);
        arrayList.addAll(arrayListA0t);
        AbstractC11850Vz.A06(arrayList, interfaceC22152AgcArr);
        map.put(interfaceC21902AcM, arrayList);
    }

    public final void A01(InterfaceC21902AcM interfaceC21902AcM, InterfaceC22152Agc interfaceC22152Agc, InterfaceC22152Agc... interfaceC22152AgcArr) {
        Map map = this.A01;
        Iterable iterable = (Iterable) map.get(interfaceC21902AcM);
        if (iterable == null) {
            iterable = C17700kr.A00;
        }
        List listSingletonList = Collections.singletonList(interfaceC22152Agc);
        C24750yX.A0C(listSingletonList);
        ArrayList arrayList = new ArrayList(listSingletonList.size());
        arrayList.addAll(listSingletonList);
        AbstractC11850Vz.A06(arrayList, interfaceC22152AgcArr);
        ArrayList arrayListA0e = AbstractC12100Xa.A0e(iterable, arrayList);
        C24750yX.A0G(arrayListA0e, 1);
        map.put(interfaceC21902AcM, arrayListA0e);
    }

    public final void A02(InterfaceC21902AcM interfaceC21902AcM, InterfaceC22152Agc interfaceC22152Agc, InterfaceC22152Agc... interfaceC22152AgcArr) {
        C24750yX.A0G(interfaceC22152Agc, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) interfaceC22152Agc);
        int length = interfaceC22152AgcArr.length;
        for (int i = 0; i < length; i = 1) {
            InterfaceC22152Agc interfaceC22152Agc2 = interfaceC22152AgcArr[i];
            if (interfaceC22152Agc2 != null) {
                builder.add((Object) interfaceC22152Agc2);
            }
        }
        this.A01.put(interfaceC21902AcM, builder.build());
    }

    public final void A03(InterfaceC21902AcM interfaceC21902AcM, Function0 function0) {
        Map map = this.A01;
        if (map.containsKey(interfaceC21902AcM)) {
            return;
        }
        Object objInvoke = function0.invoke();
        C24750yX.A0G(objInvoke, 1);
        map.put(interfaceC21902AcM, objInvoke);
    }

    public final void A04(InterfaceC21902AcM interfaceC21902AcM, Function0 function0) {
        if (this.A01.containsKey(interfaceC21902AcM)) {
            return;
        }
        A02(interfaceC21902AcM, (InterfaceC22152Agc) function0.invoke(), new InterfaceC22152Agc[0]);
    }

    public final void A05(InterfaceC21902AcM interfaceC21902AcM, Function1 function1) {
        Map map = this.A01;
        Object obj = map.get(interfaceC21902AcM);
        if (obj == null) {
            obj = C17700kr.A00;
        }
        Object objInvoke = function1.invoke(obj);
        C24750yX.A0G(objInvoke, 1);
        map.put(interfaceC21902AcM, objInvoke);
    }
}
