package p000X;

import java.util.Map;

/* renamed from: X.SYz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56857SYz extends InheritableThreadLocal {
    public final /* synthetic */ C59880TzC A00;

    public C56857SYz(C59880TzC c59880TzC) {
        this.A00 = c59880TzC;
    }

    @Override // java.lang.InheritableThreadLocal
    public /* bridge */ /* synthetic */ Object childValue(Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            return null;
        }
        return AbstractC50863Ofy.A12(map);
    }
}
