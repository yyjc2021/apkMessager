package p000X;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Rhl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55431Rhl extends AbstractC50883OgK {
    public final SerialDescriptor A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55431Rhl(C47R c47r, C47R c47r2) {
        super(c47r, c47r2);
        int iA04 = AbstractC93754aD.A04(c47r, c47r2, 1);
        SerialDescriptor descriptor = c47r.getDescriptor();
        SerialDescriptor descriptor2 = c47r2.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        C24750yX.A0G(descriptor2, iA04);
        this.A00 = new C55430Rhk("kotlin.collections.HashMap", descriptor, descriptor2);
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
        return map instanceof HashMap ? map : AbstractC50863Ofy.A12(map);
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ int A04(Object obj) {
        AbstractMap abstractMap = (AbstractMap) obj;
        C24750yX.A0G(abstractMap, 0);
        return abstractMap.size() * 2;
    }

    @Override // p000X.AbstractC872043v
    public /* bridge */ /* synthetic */ Object A05() {
        return AnonymousClass001.A0w();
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
        return AnonymousClass001.A12(map);
    }
}
