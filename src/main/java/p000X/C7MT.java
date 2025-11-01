package p000X;

import com.google.common.collect.MapMakerInternalMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.7MT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7MT extends C1521679y {
    public C1521679y A00;

    public C7MT(C1521679y key, Object hash, int next) {
        super(hash, next);
        ((C1521679y) this).A00 = MapMakerInternalMap.A07;
        this.A00 = key;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC1521579x, p000X.InterfaceC461320w
    public /* bridge */ /* synthetic */ InterfaceC461320w B1t() {
        return this.A00;
    }
}
