package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.6m0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6m0 extends C0JW implements InterfaceC118405he {
    public String A00;
    public String A01;
    public boolean A02;

    @NeverInline
    public C6m0(String str, String str2, boolean z) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6m0) {
                C6m0 c6m0 = (C6m0) obj;
                if (!C24750yX.areEqual(this.A01, c6m0.A01) || !C24750yX.areEqual(this.A00, c6m0.A00) || this.A02 != c6m0.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A01)), this.A02);
    }
}
