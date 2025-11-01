package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BVE extends C0JW implements E6Q {
    public ThreadKey A00;

    public BVE(ThreadKey threadKey) {
        this.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BVE) && C24750yX.areEqual(this.A00, ((BVE) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
