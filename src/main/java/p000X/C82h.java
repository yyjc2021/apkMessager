package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.82h, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82h {
    public final EnumC113335Tj A00;
    public final ThreadSummary A01;
    public final EnumC113315Th A02;

    public C82h(EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        this.A02 = enumC113315Th;
        if (enumC113335Tj != null) {
            this.A00 = enumC113335Tj;
            if (threadSummary != null) {
                this.A01 = threadSummary;
                return;
            }
            C2N6.A07(threadSummary, "threadSummary");
        } else {
            C2N6.A07(enumC113335Tj, "fRXLaunchLocation");
        }
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C82h) {
                C82h c82h = (C82h) obj;
                if (this.A02 != c82h.A02 || this.A00 != c82h.A00 || !C24750yX.areEqual(this.A01, c82h.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA08 = AbstractC165647oU.A08(this.A02) + 31;
        EnumC113335Tj enumC113335Tj = this.A00;
        return C2N6.A04(this.A01, (iA08 * 31) + (enumC113335Tj != null ? enumC113335Tj.ordinal() : -1));
    }
}
