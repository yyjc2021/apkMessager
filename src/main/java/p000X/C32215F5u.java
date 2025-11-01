package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.F5u */
/* loaded from: classes7.dex */
public final class C32215F5u extends F6Z {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (bundle.isEmpty()) {
            return;
        }
        Message message = (Message) bundle.getParcelable("target_message");
        Attachment attachment = (Attachment) bundle.getParcelable("updated_attachment");
        if (message == null || attachment == null) {
            return;
        }
        ECF.A0g(this.A00).A00(attachment, message.A1f);
        C34589Gc0.A00(message.A0V, (C34589Gc0) this.A03.get());
    }
}
