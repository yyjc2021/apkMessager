package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191258zO extends AbstractC191478zr {
    public final ThreadKey A00;

    public C191258zO(ThreadKey threadKey) {
        super(threadKey);
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C191258zO) && C24750yX.areEqual(this.A00, ((C191258zO) obj).A00));
    }

    public int hashCode() {
        ThreadKey threadKey = this.A00;
        if (threadKey == null) {
            return 0;
        }
        return threadKey.hashCode();
    }

    public C191258zO() {
        this(null);
    }
}
