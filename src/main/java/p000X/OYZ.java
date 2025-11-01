package p000X;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public interface OYZ {
    boolean isAvailableOnDevice();

    void onClearCredential(MMN mmn, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    void onCreateCredential(Context context, MTF mtf, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    void onGetCredential(Context context, LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    void onGetCredential(Context context, C48240Mxh c48240Mxh, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    void onPrepareCredential(LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);
}
