package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6iC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C140746iC extends C0JW implements InterfaceC22064Af0 {
    public Integer A00;
    public List A01;

    @NeverInline
    public C140746iC(Integer num, List list) {
        this.A01 = list;
        this.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC22064Af0
    public /* synthetic */ Float AZg() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C140746iC) {
                C140746iC c140746iC = (C140746iC) obj;
                if (!C24750yX.areEqual(this.A01, c140746iC.A01) || !C24750yX.areEqual(this.A00, c140746iC.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }
}
