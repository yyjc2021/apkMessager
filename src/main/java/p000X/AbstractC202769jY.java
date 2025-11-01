package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202769jY {
    public static final void A00(C9ZY c9zy, ThreadKey threadKey) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(192));
        if (c62112rgA0A.isSampled()) {
            AbstractC93754aD.A19(c62112rgA0A, threadKey);
            AbstractC93744aC.A1A(c62112rgA0A, threadKey.A02);
            c62112rgA0A.A5q(C8VN.A00, "entrypoint");
            c62112rgA0A.A5q(c9zy, "action_type");
            c62112rgA0A.Beo();
        }
        if (c9zy == C9ZY.PUBLIC_BROADCAST_CHANNEL) {
            long jA0w = threadKey.A0w();
            C272118f.A01(68126);
            C118315hS.A09(1, jA0w);
        }
    }
}
