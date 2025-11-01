package p000X;

import com.facebook.messenger.plugins.mediareceiverfetchplugin.OrcaMediaReceiverFetchPluginCallbacks;

/* renamed from: X.TfQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58942TfQ implements InterfaceC36334HOj {
    public final /* synthetic */ OrcaMediaReceiverFetchPluginCallbacks.MediaReceiverFetchExecutionCallback A00;

    public C58942TfQ(OrcaMediaReceiverFetchPluginCallbacks.MediaReceiverFetchExecutionCallback mediaReceiverFetchExecutionCallback) {
        this.A00 = mediaReceiverFetchExecutionCallback;
    }

    @Override // p000X.InterfaceC36334HOj
    public void CYI(Integer num, Long l, String str, String str2, String str3, int i, int i2, long j) {
        C18O.A1M(str, 0, str3);
        this.A00.run(str, str2, null, Long.valueOf(j), l, null, str3, Integer.valueOf(i), Integer.valueOf(i2), num);
    }

    @Override // p000X.InterfaceC36334HOj
    public void onFailure(Throwable th) {
        this.A00.run(null, null, null, null, null, null, null, null, null, null);
    }
}
