package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.Mzl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48348Mzl {
    public Map A00;
    public List A01 = C17700kr.A00;
    public Map A02;

    public C48348Mzl() {
        C08540Fu c08540FuA0E = C05A.A0E();
        this.A02 = c08540FuA0E;
        this.A00 = c08540FuA0E;
    }

    @NeverInline
    public final synchronized long A00() {
        List list;
        list = this.A01;
        return list.isEmpty() ? -1L : AnonymousClass001.A07(C18N.A0p(list));
    }
}
