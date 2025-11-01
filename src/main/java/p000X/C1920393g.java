package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.93g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1920393g extends AbstractC191478zr {
    public final ThreadKey A00;

    public C1920393g(ThreadKey threadKey) {
        super(threadKey);
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C1920393g) && C24750yX.areEqual(this.A00, ((C1920393g) obj).A00));
    }

    public int hashCode() {
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            return 0;
        }
        return threadKey.hashCode();
    }

    public C1920393g() {
        this(null);
    }
}
