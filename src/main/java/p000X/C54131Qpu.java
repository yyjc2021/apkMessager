package p000X;

import android.os.Handler;
import android.os.Message;
import com.google.common.base.Preconditions;

/* renamed from: X.Qpu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54131Qpu implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        Object obj = message.obj;
        QO9 qo9A00 = C53650QUu.A00();
        Preconditions.checkNotNull(obj);
        qo9A00.A00((OGO) obj);
        return true;
    }
}
