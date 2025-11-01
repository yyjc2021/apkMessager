package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.7u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168367u7 implements InterfaceC22069Af5 {
    public final ImmutableList A00;
    public final Map A01;

    public C168367u7(AnonymousClass706 anonymousClass706) {
        ArrayList arrayListA0t;
        InterfaceC22152Agc interfaceC22152Agc = anonymousClass706.A00;
        if (interfaceC22152Agc == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = ImmutableList.m411of((Object) interfaceC22152Agc);
        Map map = anonymousClass706.A01;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C03S.A00(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ImmutableList immutableList = this.A00;
            C24750yX.A0B(immutableList);
            C24750yX.A0G(iterable, 0);
            if (iterable instanceof Collection) {
                arrayListA0t = AbstractC12100Xa.A0e(immutableList, (Collection) iterable);
            } else {
                arrayListA0t = AnonymousClass001.A0t();
                AbstractC11850Vz.A05(iterable, arrayListA0t);
                AbstractC11850Vz.A05(immutableList, arrayListA0t);
            }
            linkedHashMap.put(key, arrayListA0t);
        }
        this.A01 = linkedHashMap;
    }

    public static C168367u7 A00(InterfaceC21902AcM interfaceC21902AcM, AnonymousClass706 anonymousClass706, InterfaceC22152Agc interfaceC22152Agc) {
        anonymousClass706.A02(interfaceC21902AcM, interfaceC22152Agc, new InterfaceC22152Agc[0]);
        ANA ana = ANA.A01;
        C24750yX.A0G(ana, 0);
        anonymousClass706.A00 = ana;
        return new C168367u7(anonymousClass706);
    }

    @Override // p000X.InterfaceC22069Af5
    public Iterable AWI(InterfaceC164647mX interfaceC164647mX) {
        Iterable iterable = (Iterable) this.A01.get(interfaceC164647mX.AzT());
        if (iterable != null) {
            return iterable;
        }
        ImmutableList immutableList = this.A00;
        C24750yX.A0B(immutableList);
        return immutableList;
    }
}
