package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.5Ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113515Ue extends AbstractC29761Kr {
    @Override // p000X.AbstractC29761Kr
    public void A07(Throwable th) {
        C24750yX.A0G(th, 0);
        A09(th, null);
    }

    @Override // p000X.AbstractC29761Kr
    public boolean A08(Object obj, Map map, boolean z) {
        C0CO.A02(obj);
        return super.A08(obj, map, z);
    }

    @NeverInline
    public final void A0A(Object obj) {
        C0CO.A02(obj);
        super.A08(obj, null, true);
    }
}
