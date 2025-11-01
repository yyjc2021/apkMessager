package p000X;

import android.os.RemoteException;
import com.facebook.realtime.mqttprotocol.MQTTProtocolImp;
import com.facebook.realtime.mqttprotocol.PublishCallback;

/* loaded from: classes5.dex */
public final class AOL implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MQTTProtocolImp A01;
    public final /* synthetic */ PublishCallback A02;
    public final /* synthetic */ String A03;

    public AOL(MQTTProtocolImp mQTTProtocolImp, PublishCallback publishCallback, String str, long j) {
        this.A01 = mQTTProtocolImp;
        this.A03 = str;
        this.A02 = publishCallback;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        Object[] objArr;
        String strA00;
        boolean z = th instanceof C198669a1;
        String strA002 = AbstractC93724aA.A00(594);
        if (z || (th instanceof RemoteException)) {
            objArr = new Object[]{this.A03};
            strA00 = C18M.A00(831);
        } else {
            objArr = new Object[]{this.A03};
            strA00 = "Publish on topic %s failed with unexpected exception";
        }
        C18960nH.A0L(strA002, strA00, th, objArr);
        PublishCallback publishCallback = this.A02;
        if (publishCallback != null) {
            publishCallback.onFailure();
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        PublishCallback publishCallback = this.A02;
        if (publishCallback != null) {
            MQTTProtocolImp mQTTProtocolImp = this.A01;
            MQTTProtocolImp mQTTProtocolImp2 = MQTTProtocolImp.$redex_init_class;
            publishCallback.onSuccess(((C0Js) mQTTProtocolImp.mMonotonicClock.get()).now() - this.A00);
        }
    }
}
