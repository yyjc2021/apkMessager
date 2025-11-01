package p000X;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Qq3 */
/* loaded from: classes10.dex */
public final class C54140Qq3 implements Handler.Callback, InterfaceC55602RlP {
    public final Handler A00;
    public final /* synthetic */ AbstractC51447OtU A01;

    public C54140Qq3(InterfaceC56015RuL interfaceC56015RuL, AbstractC51447OtU abstractC51447OtU) {
        this.A01 = abstractC51447OtU;
        Handler handlerA0H = Util.A0H(this);
        this.A00 = handlerA0H;
        interfaceC56015RuL.D22(handlerA0H, this);
    }

    private void A00(long j) {
        AbstractC51447OtU abstractC51447OtU = this.A01;
        if (this != abstractC51447OtU.A0E || ((AbstractC51441OtO) abstractC51447OtU).A0I == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            ((AbstractC51441OtO) abstractC51447OtU).A0Z = true;
            return;
        }
        try {
            abstractC51447OtU.A0t(j);
            C6KV c6kv = abstractC51447OtU.A0C;
            if (!c6kv.equals(C6KV.A03) && !c6kv.equals(abstractC51447OtU.A0D)) {
                abstractC51447OtU.A0D = c6kv;
                abstractC51447OtU.A0b.A02(c6kv);
            }
            ((AbstractC51441OtO) abstractC51447OtU).A0D.A09++;
            abstractC51447OtU.A0O = true;
            if (!abstractC51447OtU.A0P) {
                abstractC51447OtU.A0P = true;
                abstractC51447OtU.A0b.A04(abstractC51447OtU.A0B);
                abstractC51447OtU.A0K = true;
            }
            abstractC51447OtU.A0s(j);
        } catch (Ot0 e) {
            ((AbstractC51441OtO) abstractC51447OtU).A0E = e;
        }
    }

    @Override // p000X.InterfaceC55602RlP
    public void C71(long j) {
        if (Util.A00 >= 30) {
            A00(j);
        } else {
            Handler handler = this.A00;
            handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        A00((message.arg2 & KeyPairVersion.UINT32MAX) | ((i & KeyPairVersion.UINT32MAX) << 32));
        return true;
    }
}
