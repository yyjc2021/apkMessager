package p000X;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8EB */
/* loaded from: classes5.dex */
public final class C8EB implements Handler.Callback {
    public InterfaceC22229Ai7 A00;
    public final Handler A01;
    public final /* synthetic */ C8E8 A02;

    public C8EB(Handler handler, InterfaceC22229Ai7 interfaceC22229Ai7, C8E8 c8e8) {
        this.A02 = c8e8;
        this.A01 = handler;
        this.A00 = interfaceC22229Ai7;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008c A[Catch: InterruptedException -> 0x00a3, all -> 0x00c5, TRY_LEAVE, TryCatch #0 {InterruptedException -> 0x00a3, blocks: (B:35:0x0035, B:37:0x0040, B:46:0x0065, B:47:0x006c, B:40:0x004f, B:50:0x008c), top: B:59:0x0035, outer: #1 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        String str;
        int i;
        int i2 = message.what;
        C8E8 c8e8 = this.A02;
        c8e8.A06 = C8E8.A00(i2);
        Object obj = message.obj;
        CountDownLatch countDownLatch = new CountDownLatch(2);
        String strA00 = C8E8.A00(i2);
        if (this.A01.post(new AVN(new AFY(countDownLatch, this, 0), this, obj, strA00, countDownLatch, i2))) {
            try {
                try {
                    if (!countDownLatch.await(c8e8.A00, TimeUnit.SECONDS)) {
                        if (countDownLatch.getCount() == 2) {
                            str = "Timeout while waiting for operation to start executing";
                            i = 20002;
                        } else if (countDownLatch.getCount() == 1) {
                            str = "Timeout while waiting for operation to finish";
                            i = 20001;
                        }
                    }
                    if (i2 == 5) {
                        C8E9.A01(c8e8.A07, false, true);
                        C8E9.A01(c8e8.A08, false, true);
                    }
                    return true;
                } catch (InterruptedException e) {
                    this.A00.Bgo(new C9TU(e), "recording_controller_error", "RecordingControllerImpl", c8e8.A0B.A04(), "high", strA00, AbstractC165607oQ.A06(c8e8));
                    throw AnonymousClass001.A0T("Message thread was interrupted");
                }
            } finally {
                c8e8.A06 = AnonymousClass001.A0Z("_done", c8e8.A06, AnonymousClass001.A0k());
            }
        }
        str = "Couldn't pass operation to queue, most likely it is exiting";
        i = 20003;
        if (i2 == 4) {
            c8e8.A0B.A04.A02();
        }
        C9TU c9tu = new C9TU(i, String.format(null, "%s, msg %s", str, strA00));
        C8E4 c8e4 = c8e8.A0B;
        c9tu.A05(c8e4.A05());
        c8e4.A06(c9tu);
        if (i2 == 5) {
        }
        return true;
    }
}
