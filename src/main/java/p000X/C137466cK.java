package p000X;

import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137466cK {
    public static final C137466cK A02 = new C137466cK(null, ImmutableList.m410of());
    public ImmutableList A00;
    public final ThreadKey A01;

    public C137466cK(ThreadKey threadKey, ImmutableList immutableList) {
        this.A00 = immutableList;
        this.A01 = threadKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A00() {
        ImmutableList immutableList = this.A00;
        if (immutableList == null || immutableList.isEmpty()) {
            return false;
        }
        QuickReplyItem quickReplyItem = (QuickReplyItem) immutableList.get(0);
        return (quickReplyItem != null ? quickReplyItem.A02 : null) == C8Y2.STICKER;
    }

    public C137466cK() {
        this(null, null);
    }
}
