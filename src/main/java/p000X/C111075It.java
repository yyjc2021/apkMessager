package p000X;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5It, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111075It extends AbstractC50883OgK {
    public final SerialDescriptor A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C111075It(C47R c47r, C47R c47r2) {
        super(c47r, c47r2);
        C24750yX.A0G(c47r, 1);
        C24750yX.A0G(c47r2, 2);
        SerialDescriptor descriptor = c47r.getDescriptor();
        SerialDescriptor descriptor2 = c47r2.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        C24750yX.A0G(descriptor2, 2);
        this.A00 = new C111085Iu("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A01(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        return map.size();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A02(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        return map instanceof LinkedHashMap ? map : new LinkedHashMap(map);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractMap abstractMap = (AbstractMap) obj;
        C24750yX.A0G(abstractMap, 0);
        return abstractMap.size() * 2;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return new LinkedHashMap();
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Iterator A07(Object obj) {
        Map map = (Map) obj;
        C24750yX.A0G(map, 0);
        return map.entrySet().iterator();
    }

    @Override // p000X.AbstractC50883OgK, p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return this.A00;
    }
}
