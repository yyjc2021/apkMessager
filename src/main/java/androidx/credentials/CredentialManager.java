package androidx.credentials;

import android.app.PendingIntent;
import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import p000X.C48240Mxh;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50497OVo;
import p000X.LEU;
import p000X.MMN;
import p000X.MTF;
import p000X.N6o;

/* loaded from: classes9.dex */
public interface CredentialManager {
    public static final N6o Companion = N6o.A00;

    Object clearCredentialState(MMN mmn, InterfaceC09350Kg interfaceC09350Kg);

    void clearCredentialStateAsync(MMN mmn, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    Object createCredential(Context context, MTF mtf, InterfaceC09350Kg interfaceC09350Kg);

    void createCredentialAsync(Context context, MTF mtf, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    PendingIntent createSettingsPendingIntent();

    Object getCredential(Context context, LEU leu, InterfaceC09350Kg interfaceC09350Kg);

    Object getCredential(Context context, C48240Mxh c48240Mxh, InterfaceC09350Kg interfaceC09350Kg);

    void getCredentialAsync(Context context, LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    void getCredentialAsync(Context context, C48240Mxh c48240Mxh, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);

    Object prepareGetCredential(LEU leu, InterfaceC09350Kg interfaceC09350Kg);

    void prepareGetCredentialAsync(LEU leu, CancellationSignal cancellationSignal, Executor executor, InterfaceC50497OVo interfaceC50497OVo);
}
