package p000X;

import android.os.Process;
import com.facebook.fury.context.ThreadIdProvider;

/* renamed from: X.1H3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1H3 implements ThreadIdProvider {
    @Override // com.facebook.fury.context.ThreadIdProvider
    public long getCurrentThreadId() {
        return Process.myTid();
    }
}
