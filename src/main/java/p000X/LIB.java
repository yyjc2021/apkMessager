package p000X;

import android.os.Handler;
import android.os.Message;

/* loaded from: classes9.dex */
public final class LIB extends Handler {
    public final MOJ A00;

    public LIB(MOJ moj) {
        this.A00 = moj;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C0HT.A01(this.A00.A00);
        C99194kG.A01().remove(this);
    }
}
