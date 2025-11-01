package p000X;

import android.util.LruCache;

/* loaded from: classes11.dex */
public final class S0W extends LruCache {

    /* renamed from: $t */
    public final int f3292$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0W(C116605dw c116605dw, int i, int i2) {
        super(i);
        this.f3292$t = i2;
        this.A00 = c116605dw;
    }

    @Override // android.util.LruCache
    public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        C133586Pj c133586Pj = (C133586Pj) obj2;
        C116605dw c116605dw = (C116605dw) this.A00;
        if (z) {
            C116605dw.A02(c133586Pj, c116605dw.A04.A00, c116605dw);
        }
        c116605dw.A06.Cef(c133586Pj, !z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0W(C116605dw c116605dw) {
        super(1);
        this.f3292$t = 2;
        this.A00 = c116605dw;
    }
}
