package p000X;

import com.google.common.collect.MapMakerInternalMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REA implements InterfaceC88594Ax {
    public static final REA A00 = new REA();

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w AIZ(InterfaceC461320w interfaceC461320w, InterfaceC461320w interfaceC461320w2, MapMakerInternalMap.Segment segment) {
        POK pok;
        POK pok2 = (POK) interfaceC461320w;
        POK pok3 = (POK) interfaceC461320w2;
        Object obj = pok2.A01;
        int i = ((AbstractC1521579x) pok2).A00;
        if (pok3 == null) {
            POK pok4 = new POK(obj, i);
            pok4.A00 = null;
            pok = pok4;
        } else {
            POP pop = new POP(obj, i);
            ((POK) pop).A00 = null;
            pop.A00 = pok3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            pok = pop;
        }
        pok.A00 = pok2.A00;
        return pok;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength Bd0() {
        return MapMakerInternalMap.Strength.A00;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w BlF(InterfaceC461320w segment, MapMakerInternalMap.Segment key, Object hash, int next) {
        POK pok = (POK) segment;
        if (pok == null) {
            POK pok2 = new POK(hash, next);
            pok2.A00 = null;
            return pok2;
        }
        POP pop = new POP(hash, next);
        ((POK) pop).A00 = null;
        pop.A00 = pok;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return pop;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ MapMakerInternalMap.Segment BlM(MapMakerInternalMap map, int initialCapacity) {
        return new MapMakerInternalMap.StrongKeyStrongValueSegment(map, initialCapacity);
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ void D63(InterfaceC461320w segment, MapMakerInternalMap.Segment entry, Object value) {
        ((POK) segment).A00 = value;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength DKG() {
        return MapMakerInternalMap.Strength.A00;
    }
}
