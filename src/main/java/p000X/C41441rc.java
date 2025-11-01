package p000X;

import com.google.common.collect.MapMakerInternalMap;
import java.lang.ref.ReferenceQueue;

/* renamed from: X.1rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41441rc implements InterfaceC88594Ax {
    public static final C41441rc A00 = new C41441rc();

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w AIZ(InterfaceC461320w segment, InterfaceC461320w entry, MapMakerInternalMap.Segment newNext) {
        C461420x c2ec;
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) newNext;
        C461420x c461420x = (C461420x) segment;
        C461420x c461420x2 = (C461420x) entry;
        T t = c461420x.get();
        if (t == 0) {
            return null;
        }
        int i = ((AbstractC90864Ly) c461420x).A00;
        ReferenceQueue referenceQueue = weakKeyStrongValueSegment.queueForKeys;
        if (c461420x2 == null) {
            c2ec = new C461420x(t, referenceQueue, i);
            c2ec.A00 = null;
        } else {
            c2ec = new C2EC(c461420x2, t, referenceQueue, i);
        }
        c2ec.A00 = c461420x.A00;
        return c2ec;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength Bd0() {
        return MapMakerInternalMap.Strength.A01;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ InterfaceC461320w BlF(InterfaceC461320w segment, MapMakerInternalMap.Segment key, Object hash, int next) {
        C461420x c461420x = (C461420x) segment;
        ReferenceQueue referenceQueue = ((MapMakerInternalMap.WeakKeyStrongValueSegment) key).queueForKeys;
        if (c461420x != null) {
            return new C2EC(c461420x, hash, referenceQueue, next);
        }
        C461420x c461420x2 = new C461420x(hash, referenceQueue, next);
        c461420x2.A00 = null;
        return c461420x2;
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ MapMakerInternalMap.Segment BlM(MapMakerInternalMap map, int initialCapacity) {
        return new MapMakerInternalMap.WeakKeyStrongValueSegment(map, initialCapacity);
    }

    @Override // p000X.InterfaceC88594Ax
    public /* bridge */ /* synthetic */ void D63(InterfaceC461320w segment, MapMakerInternalMap.Segment entry, Object value) {
        ((C461420x) segment).A00 = value;
    }

    @Override // p000X.InterfaceC88594Ax
    public MapMakerInternalMap.Strength DKG() {
        return MapMakerInternalMap.Strength.A00;
    }
}
