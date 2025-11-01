package p000X;

import android.os.RemoteException;
import com.facebook.push.mqtt.ipc.MqttPubAckCallback;

/* renamed from: X.14M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C14M implements AnonymousClass130 {
    public MqttPubAckCallback A00;

    @Override // p000X.AnonymousClass130
    public void C4S(int i, String str) {
        try {
            this.A00.C4S(i, str);
        } catch (RemoteException e) {
            C18960nH.A09(C14M.class, "Failed to deliver onFailure", e, new Object[0]);
        }
    }

    @Override // p000X.AnonymousClass130
    public void CNA(int i) {
        try {
            this.A00.CNA(i);
        } catch (RemoteException e) {
            C18960nH.A09(C14M.class, "Failed to deliver onPubAckTimeout", e, new Object[0]);
        }
    }

    @Override // p000X.AnonymousClass130
    public void onSuccess(int i) {
        try {
            this.A00.onSuccess(i);
        } catch (RemoteException e) {
            C18960nH.A09(C14M.class, "Failed to deliver onSuccess", e, new Object[0]);
        }
    }
}
