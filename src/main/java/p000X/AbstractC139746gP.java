package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139746gP {
    public static final String A00(ThreadKey threadKey) {
        if (threadKey.A1T()) {
            return "MI";
        }
        if (threadKey.A15() || threadKey.A16()) {
            return "ACT";
        }
        return null;
    }
}
