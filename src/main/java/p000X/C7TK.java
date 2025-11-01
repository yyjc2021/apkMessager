package p000X;

import com.facebook.messaging.model.platformmetadata.types.persona.MessagePlatformPersona;
import com.facebook.messaging.typingattribution.TypingAttributionData;
import java.util.Arrays;

/* renamed from: X.7TK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TK {
    public MessagePlatformPersona A00;
    public TypingAttributionData A01;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C7TK c7tk = (C7TK) obj;
                if (!C24750yX.areEqual(this.A01, c7tk.A01) || !C24750yX.areEqual(this.A00, c7tk.A00) || !C24750yX.areEqual(this.A02, c7tk.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00, this.A02});
    }
}
