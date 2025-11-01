package p000X;

import com.facebook.xapp.messaging.composer.emoji.event.EmojiLoggingEvent;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VI {
    @NeverInline
    public static final EmojiLoggingEvent A00(COO coo, ImmutableMap immutableMap) {
        C24750yX.A0G(immutableMap, 1);
        EmojiLoggingEvent emojiLoggingEvent = new EmojiLoggingEvent();
        emojiLoggingEvent.A00 = coo;
        emojiLoggingEvent.A01 = immutableMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return emojiLoggingEvent;
    }
}
