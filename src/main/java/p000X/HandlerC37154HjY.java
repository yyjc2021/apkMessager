package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.common.base.Preconditions;

/* renamed from: X.HjY */
/* loaded from: classes8.dex */
public final class HandlerC37154HjY extends Handler {
    public final /* synthetic */ C41635Jkq A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC37154HjY(Looper looper, C41635Jkq c41635Jkq) {
        super(looper);
        this.A00 = c41635Jkq;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message == null) {
            super.handleMessage(message);
            return;
        }
        if (message.what == 1) {
            C41635Jkq c41635Jkq = this.A00;
            Object obj = message.obj;
            Preconditions.checkNotNull(obj);
            J5V j5v = (J5V) obj;
            long[] jArr = j5v.A04;
            boolean zA1S = AnonymousClass001.A1S(jArr);
            for (int i = 0; i < j5v.A00; i++) {
                C41635Jkq.A00(c41635Jkq, j5v.A03[i], zA1S ? jArr[i] : 0L);
            }
            j5v.A00 = 0;
            j5v.A01 = 0;
            j5v.A02 = null;
            synchronized (c41635Jkq.A05) {
                J5V j5v2 = c41635Jkq.A02;
                if (j5v2 == null || j5v2.A01 <= 20) {
                    j5v.A02 = j5v2;
                    j5v.A01 = j5v2 != null ? j5v2.A01 + 1 : 0;
                    c41635Jkq.A02 = j5v;
                }
            }
        }
        super.handleMessage(message);
    }
}
