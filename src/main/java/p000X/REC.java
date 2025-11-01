package p000X;

import com.google.common.collect.MapMakerInternalMap;
import java.lang.ref.ReferenceQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REC implements InterfaceC88594Ax {
    public static final REC A00 = new REC();

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w AIZ(InterfaceC461320w interfaceC461320w, InterfaceC461320w interfaceC461320w2, MapMakerInternalMap.Segment segment) {
        POL pol;
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        POL pol2 = (POL) interfaceC461320w;
        POL pol3 = (POL) interfaceC461320w2;
        T t = pol2.get();
        POL pol4 = null;
        pol4 = null;
        if (t != 0 && pol2.A00.get() != null) {
            int i = ((AbstractC90864Ly) pol2).A00;
            ReferenceQueue referenceQueue = weakKeyWeakValueSegment.queueForKeys;
            if (pol3 == null) {
                POL pol5 = new POL(t, referenceQueue, i);
                pol5.A00 = MapMakerInternalMap.A07;
                pol = pol5;
            } else {
                POR por = new POR(t, referenceQueue, i);
                ((POL) por).A00 = MapMakerInternalMap.A07;
                por.A00 = pol3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pol = por;
            }
            pol.A00 = pol2.A00.AIe(pol, weakKeyWeakValueSegment.queueForValues);
            pol4 = pol;
        }
        return pol4;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength Bd0() {
        return MapMakerInternalMap.Strength.A01;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w BlF(InterfaceC461320w segment, MapMakerInternalMap.Segment key, Object hash, int next) {
        POL pol = (POL) segment;
        ReferenceQueue referenceQueue = ((MapMakerInternalMap.WeakKeyWeakValueSegment) key).queueForKeys;
        if (pol == null) {
            POL pol2 = new POL(hash, referenceQueue, next);
            pol2.A00 = MapMakerInternalMap.A07;
            return pol2;
        }
        POR por = new POR(hash, referenceQueue, next);
        ((POL) por).A00 = MapMakerInternalMap.A07;
        por.A00 = pol;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return por;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ MapMakerInternalMap.Segment BlM(MapMakerInternalMap map, int initialCapacity) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = new MapMakerInternalMap.WeakKeyWeakValueSegment(map, initialCapacity);
        weakKeyWeakValueSegment.queueForKeys = new ReferenceQueue();
        weakKeyWeakValueSegment.queueForValues = new ReferenceQueue();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return weakKeyWeakValueSegment;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ void D63(InterfaceC461320w segment, MapMakerInternalMap.Segment entry, Object value) {
        POL pol = (POL) segment;
        C4CD c4cd = pol.A00;
        pol.A00 = new C64542w9(pol, value, ((MapMakerInternalMap.WeakKeyWeakValueSegment) entry).queueForValues);
        c4cd.clear();
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength DKG() {
        return MapMakerInternalMap.Strength.A01;
    }
}
