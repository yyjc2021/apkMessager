package p000X;

import com.facebook.messaginginblue.threadview.data.model.messages.metadata.QuickReplyContentType;
import com.fasterxml.jackson.annotation.JsonCreator;

/* renamed from: X.MwT */
/* loaded from: classes9.dex */
public final class C48228MwT {
    @JsonCreator
    public final QuickReplyContentType fromStringQuickReplyItem(String str) {
        C24750yX.A0G(str, 0);
        QuickReplyContentType quickReplyContentType = QuickReplyContentType.A03;
        return !str.equalsIgnoreCase(quickReplyContentType.type) ? QuickReplyContentType.A04 : quickReplyContentType;
    }
}
