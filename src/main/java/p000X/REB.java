package p000X;

import com.google.common.collect.MapMakerInternalMap;
import java.lang.ref.ReferenceQueue;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REB implements InterfaceC88594Ax {
    public static final REB A00 = new REB();

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w AIZ(InterfaceC461320w segment, InterfaceC461320w entry, MapMakerInternalMap.Segment newNext) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) newNext;
        AbstractC90864Ly abstractC90864Ly = (AbstractC90864Ly) segment;
        C678537i c678537i = (C678537i) entry;
        T t = abstractC90864Ly.get();
        if (t == 0) {
            return null;
        }
        int i = abstractC90864Ly.A00;
        ReferenceQueue referenceQueue = weakKeyDummyValueSegment.queueForKeys;
        if (c678537i == null) {
            return new C678537i(t, referenceQueue, i);
        }
        POQ poq = new POQ(t, referenceQueue, i);
        poq.A00 = c678537i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return poq;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength Bd0() {
        return MapMakerInternalMap.Strength.A01;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w BlF(InterfaceC461320w segment, MapMakerInternalMap.Segment key, Object hash, int next) {
        C678537i c678537i = (C678537i) segment;
        ReferenceQueue referenceQueue = ((MapMakerInternalMap.WeakKeyDummyValueSegment) key).queueForKeys;
        if (c678537i == null) {
            return new C678537i(hash, referenceQueue, next);
        }
        POQ poq = new POQ(hash, referenceQueue, next);
        poq.A00 = c678537i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return poq;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ MapMakerInternalMap.Segment BlM(MapMakerInternalMap map, int initialCapacity) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = new MapMakerInternalMap.WeakKeyDummyValueSegment(map, initialCapacity);
        weakKeyDummyValueSegment.queueForKeys = new ReferenceQueue();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return weakKeyDummyValueSegment;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ void D63(InterfaceC461320w segment, MapMakerInternalMap.Segment entry, Object value) {
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength DKG() {
        return MapMakerInternalMap.Strength.A00;
    }
}
