package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5SD, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5SD {
    public static final int A00(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        if (threadKey.A19()) {
            return 4096;
        }
        return (ThreadKey.A0r(threadKey) || ThreadKey.A0a(threadKey) || ThreadKey.A0j(threadKey) || threadKey.A1K() || ThreadKey.A0Z(threadKey)) ? 0 : 1024;
    }
}
