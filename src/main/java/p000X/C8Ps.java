package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Ps, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8Ps extends AbstractC191478zr {
    public final ThreadKey A00;

    public C8Ps(ThreadKey threadKey) {
        super(threadKey);
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C8Ps) && C24750yX.areEqual(this.A00, ((C8Ps) obj).A00));
    }

    public int hashCode() {
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            return 0;
        }
        return threadKey.hashCode();
    }

    public C8Ps() {
        this(null);
    }
}
