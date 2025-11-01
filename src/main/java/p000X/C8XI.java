package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8XI */
/* loaded from: classes5.dex */
public final class C8XI {
    public static final String A00(Message message) {
        ImmutableMap immutableMap;
        if (message != null && (immutableMap = message.A1D) != null) {
            EnumC113895Vy enumC113895Vy = EnumC113895Vy.A09;
            if (immutableMap.get(enumC113895Vy) != null) {
                Object obj = immutableMap.get(enumC113895Vy);
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata");
                if (((MessagePersonaPlatformMetadata) obj).A00 != null) {
                    Object obj2 = immutableMap.get(enumC113895Vy);
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.messaging.model.platformmetadata.types.persona.MessagePersonaPlatformMetadata");
                    return ((MessagePersonaPlatformMetadata) obj2).A00.A02;
                }
            }
        }
        return null;
    }
}
