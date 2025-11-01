package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Arrays;

/* renamed from: X.Ora, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51356Ora extends Handler {
    public final /* synthetic */ RHH A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51356Ora(Looper looper, RHH rhh) {
        super(looper);
        this.A00 = rhh;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        byte[] bArr = (byte[]) message.obj;
        if (bArr != null) {
            for (RHD rhd : this.A00.A0D) {
                RHD.A00(rhd);
                if (Arrays.equals(rhd.A0K, bArr)) {
                    if (message.what == 2 && rhd.A00 == 4) {
                        RHD.A02(rhd, false);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
