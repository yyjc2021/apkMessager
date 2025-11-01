package p000X;

import com.google.common.collect.MapMakerInternalMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.65k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1289165k implements InterfaceC88594Ax {
    public static final C1289165k A00 = new C1289165k();

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w AIZ(InterfaceC461320w interfaceC461320w, InterfaceC461320w interfaceC461320w2, MapMakerInternalMap.Segment segment) {
        C1521679y c1521679y;
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        C1521679y c1521679y2 = (C1521679y) interfaceC461320w;
        C1521679y c1521679y3 = (C1521679y) interfaceC461320w2;
        if (c1521679y2.A00.get() == null) {
            return null;
        }
        Object obj = c1521679y2.A01;
        int i = ((AbstractC1521579x) c1521679y2).A00;
        if (c1521679y3 == null) {
            C1521679y c1521679y4 = new C1521679y(obj, i);
            c1521679y4.A00 = MapMakerInternalMap.A07;
            c1521679y = c1521679y4;
        } else {
            C7MT c7mt = new C7MT(obj, i);
            ((C1521679y) c7mt).A00 = MapMakerInternalMap.A07;
            c7mt.A00 = c1521679y3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1521679y = c7mt;
        }
        c1521679y.A00 = c1521679y2.A00.AIe(c1521679y, strongKeyWeakValueSegment.queueForValues);
        return c1521679y;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength Bd0() {
        return MapMakerInternalMap.Strength.A00;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w BlF(InterfaceC461320w segment, MapMakerInternalMap.Segment key, Object hash, int next) {
        C1521679y c1521679y = (C1521679y) segment;
        if (c1521679y != null) {
            return new C7MT(c1521679y, hash, next);
        }
        C1521679y c1521679y2 = new C1521679y(hash, next);
        c1521679y2.A00 = MapMakerInternalMap.A07;
        return c1521679y2;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ MapMakerInternalMap.Segment BlM(MapMakerInternalMap map, int initialCapacity) {
        return new MapMakerInternalMap.StrongKeyWeakValueSegment(map, initialCapacity);
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ void D63(InterfaceC461320w segment, MapMakerInternalMap.Segment entry, Object value) {
        C1521679y c1521679y = (C1521679y) segment;
        C4CD c4cd = c1521679y.A00;
        c1521679y.A00 = new C64542w9(c1521679y, value, ((MapMakerInternalMap.StrongKeyWeakValueSegment) entry).queueForValues);
        c4cd.clear();
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength DKG() {
        return MapMakerInternalMap.Strength.A01;
    }
}
