package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.AzE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23220AzE extends CP7 {
    public Throwable A00;

    @NeverInline
    public C23220AzE(Throwable th) {
        C24750yX.A0G(th, 1);
        this.A00 = th;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23220AzE) && C24750yX.areEqual(this.A00, ((C23220AzE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(failure=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
