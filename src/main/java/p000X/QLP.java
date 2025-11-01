package p000X;

import com.facebook.messaginginblue.threadview.data.model.messages.metadata.QuickReplyType;
import com.fasterxml.jackson.annotation.JsonCreator;

/* loaded from: classes10.dex */
public final class QLP {
    @JsonCreator
    public final QuickReplyType fromStringQuickReplyItem(String str) {
        C24750yX.A0G(str, 0);
        QuickReplyType quickReplyType = QuickReplyType.A04;
        return !str.equalsIgnoreCase(quickReplyType.type) ? QuickReplyType.A03 : quickReplyType;
    }
}
