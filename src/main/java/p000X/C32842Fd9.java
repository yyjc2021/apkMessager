package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Fd9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32842Fd9 {
    public ImmutableList A00;

    public final ThreadKey A00() {
        ImmutableList immutableList = this.A00;
        if (immutableList.isEmpty()) {
            return null;
        }
        return ((ThreadSummary) C18N.A0p(immutableList)).A0i;
    }
}
