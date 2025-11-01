package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GEl */
/* loaded from: classes7.dex */
public final class C34242GEl {
    public static ThreadKey A00(H3K h3k) {
        return h3k.isGroupThread.booleanValue() ? ThreadKey.A0A(h3k.threadFbid.longValue()) : ThreadKey.A0N(h3k.messageSenderFbid.longValue(), h3k.messageRecipientFbid.longValue());
    }
}
