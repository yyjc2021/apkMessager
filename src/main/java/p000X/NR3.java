package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: classes9.dex */
public final class NR3 implements ServiceConnection {
    public final /* synthetic */ NFT A00;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        NFT nft = this.A00;
        nft.A05.A00("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        nft.A01().post(new C46523MDk(iBinder, this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        NFT nft = this.A00;
        nft.A05.A00("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        nft.A01().post(new MDi(this));
    }
}
