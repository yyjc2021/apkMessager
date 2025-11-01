package p000X;

import android.content.res.Configuration;

/* renamed from: X.1s9 */
/* loaded from: classes2.dex */
public final class C41711s9 extends AbstractC41691s7 {
    public final C41721sA A00;

    public C41711s9(Configuration configuration) {
        super(configuration);
        this.A00 = new C0SS() { // from class: X.1sA
            @Override // p000X.C0SS
            public /* bridge */ /* synthetic */ int A02(Object obj, Object obj2) {
                ((Number) obj).intValue();
                C24750yX.A0G(obj2, 1);
                if (obj2 instanceof String) {
                    return ((String) obj2).length();
                }
                return 1;
            }
        };
    }

    @Override // p000X.AbstractC41691s7
    public void A00(int i, Object obj) {
        C24750yX.A0G(obj, 1);
        this.A00.A05(Integer.valueOf(i), obj);
    }
}
