package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.FmL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33245FmL {
    public static final boolean A00(ThreadKey threadKey) {
        if (threadKey != null) {
            return (threadKey.A1L() || threadKey.A1P() || threadKey.A11() || threadKey.A18()) ? false : true;
        }
        return true;
    }
}
