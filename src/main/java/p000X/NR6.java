package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;

/* loaded from: classes9.dex */
public final class NR6 implements ServiceConnection {
    public InterfaceC50552OYe A00;
    public final /* synthetic */ NzB A01;

    public NR6(NzB nzB) {
        this.A01 = nzB;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C24750yX.A0G(iBinder, 1);
        NzB nzB = this.A01;
        nzB.A00 = new Messenger(iBinder);
        nzB.A09(null, WebViewToServiceMessageEnum.A0T);
        InterfaceC50552OYe interfaceC50552OYe = this.A00;
        if (interfaceC50552OYe != null) {
            interfaceC50552OYe.CTY();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        InterfaceC50552OYe interfaceC50552OYe = this.A00;
        if (interfaceC50552OYe != null) {
            interfaceC50552OYe.CTZ();
        }
        this.A01.A00 = null;
    }
}
