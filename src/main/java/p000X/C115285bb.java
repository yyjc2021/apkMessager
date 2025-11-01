package p000X;

import java.io.Serializable;

/* renamed from: X.5bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115285bb implements Serializable {
    public static final long serialVersionUID = 6776230050133633619L;
    public boolean isBufferConstrainedByMem = false;
    public final int minBufferMs;
    public final int minRebufferMs;

    public C115285bb(int i, int i2) {
        this.minBufferMs = i;
        this.minRebufferMs = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C115285bb)) {
            return false;
        }
        C115285bb c115285bb = (C115285bb) obj;
        return this.minBufferMs == c115285bb.minBufferMs && this.minRebufferMs == c115285bb.minRebufferMs;
    }

    public int hashCode() {
        return (this.minBufferMs * 31) + this.minRebufferMs;
    }
}
