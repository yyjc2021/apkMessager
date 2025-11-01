package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Arrays;

/* renamed from: X.OrW */
/* loaded from: classes10.dex */
public final class HandlerC51353OrW extends Handler {
    public final /* synthetic */ C54266QzL A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51353OrW(Looper looper, C54266QzL c54266QzL) {
        super(looper);
        this.A00 = c54266QzL;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        byte[] bArr = (byte[]) message.obj;
        if (bArr != null) {
            for (C54264QzJ c54264QzJ : this.A00.A0E) {
                C54264QzJ.A00(c54264QzJ);
                if (Arrays.equals(c54264QzJ.A0I, bArr)) {
                    if (message.what == 2 && c54264QzJ.A00 == 4) {
                        C54264QzJ.A03(c54264QzJ, false);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
