package p000X;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes9.dex */
public final class MBW extends HandlerC33701cV {
    public MBW() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", AbstractC10760Rg.A0V("Don't know how to handle message: ", i), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).A0A(Status.A0A);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        OVH ovh = (OVH) pair.first;
        C4JL c4jl = (C4JL) pair.second;
        try {
            ovh.CQO(c4jl);
        } catch (RuntimeException e) {
            BasePendingResult.A01(c4jl);
            throw e;
        }
    }
}
