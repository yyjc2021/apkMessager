package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import java.util.Arrays;

/* renamed from: X.9h5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201399h5 {
    public ParticipantInfo A00;
    public MessagePlatformPersona A01;
    public TypingAttributionData A02;

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C201399h5 c201399h5 = (C201399h5) obj;
        TypingAttributionData typingAttributionData = this.A02;
        TypingAttributionData typingAttributionData2 = c201399h5.A02;
        boolean zA1T = typingAttributionData == null ? AnonymousClass001.A1T(typingAttributionData2) : typingAttributionData.equals(typingAttributionData2);
        ParticipantInfo participantInfo = this.A00;
        ParticipantInfo participantInfo2 = c201399h5.A00;
        boolean zA1T2 = participantInfo == null ? AnonymousClass001.A1T(participantInfo2) : participantInfo.equals(participantInfo2);
        MessagePlatformPersona messagePlatformPersona = this.A01;
        MessagePlatformPersona messagePlatformPersona2 = c201399h5.A01;
        return zA1T && zA1T2 && (messagePlatformPersona == null ? AnonymousClass001.A1T(messagePlatformPersona2) : messagePlatformPersona.equals(messagePlatformPersona2));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A00, this.A01});
    }
}
