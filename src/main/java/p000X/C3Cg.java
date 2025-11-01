package p000X;

import com.facebook.messaging.model.messages.Message;
import com.google.common.base.MoreObjects;

/* renamed from: X.3Cg, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Cg {
    public int A00;
    public int A01;
    public Message A02;

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        Message message = this.A02;
        stringHelper.add("message_id", message.A1f);
        stringHelper.add(AbstractC93724aA.A00(170), message.A1q);
        stringHelper.add("message_type", message.A04());
        stringHelper.add("insertPendingSentMessageOperationState", this.A00);
        stringHelper.add("sendOperationState", this.A01);
        return stringHelper.toString();
    }
}
