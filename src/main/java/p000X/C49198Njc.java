package p000X;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.privacy.acs.falco.FalcoACSProvider;

/* renamed from: X.Njc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49198Njc implements InterfaceC50448OTd {
    public ComponentName A00;
    public Messenger A01;
    public String A02;

    @Override // p000X.InterfaceC50448OTd
    public void Bcr(int i) throws RemoteException {
        Messenger messenger = this.A01;
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.arg1 = i;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(FalcoACSProvider.TAG, this.A02);
        bundleA0G.putParcelable("component", this.A00);
        messageObtain.setData(bundleA0G);
        messenger.send(messageObtain);
    }
}
