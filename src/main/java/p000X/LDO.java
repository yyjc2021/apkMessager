package p000X;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes9.dex */
public final class LDO implements Handler.Callback {
    public final Handler.Callback A00;

    public LDO(Handler.Callback callback) {
        this.A00 = callback;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        String str;
        C24750yX.A0G(message, 0);
        Object obj = message.obj;
        if (obj instanceof LDA) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.bloks.foa.core.surface.MessageParam");
            str = ((LDA) obj).A00;
            AbstractC40851qU.A01(str);
        } else {
            str = null;
        }
        try {
            return this.A00.handleMessage(message);
        } finally {
            if (str != null) {
                AbstractC40851qU.A00();
            }
        }
    }
}
