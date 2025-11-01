package p000X;

import android.util.LruCache;

/* renamed from: X.LIv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45000LIv extends LruCache {

    /* renamed from: $t */
    public final int f2711$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C45000LIv(int i, int i2, Object obj) {
        super(i);
        this.f2711$t = i2;
        this.A00 = obj;
    }

    @Override // android.util.LruCache
    public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        C46113Lqe c46113Lqe = (C46113Lqe) obj2;
        if (this.f2711$t == 0) {
            if (z) {
                ((C49124Nh4) this.A00).A08(c46113Lqe.A04);
                return;
            }
            return;
        }
        C24750yX.A0G(c46113Lqe, 2);
        if (z) {
            Nh5 nh5 = ((C48699NLj) this.A00).A02;
            String str = c46113Lqe.A04;
            C24750yX.A0G(str, 0);
            Nh5.A04(nh5, str);
        }
    }
}
