package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.AzD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23219AzD extends CP7 {
    public CancellationException A00;

    @NeverInline
    public C23219AzD(CancellationException cancellationException) {
        C24750yX.A0G(cancellationException, 1);
        this.A00 = cancellationException;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23219AzD) && C24750yX.areEqual(this.A00, ((C23219AzD) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cancelled(exception=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
