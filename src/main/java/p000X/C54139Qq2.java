package p000X;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.util.Util;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.Qq2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54139Qq2 implements Handler.Callback, InterfaceC55602RlP {
    public final Handler A00;
    public final /* synthetic */ C6KG A01;

    public C54139Qq2(InterfaceC56015RuL interfaceC56015RuL, C6KG c6kg) {
        this.A01 = c6kg;
        Handler handlerA0H = Util.A0H(this);
        this.A00 = handlerA0H;
        interfaceC56015RuL.D22(handlerA0H, this);
    }

    private void A00(long j) {
        C6KG c6kg = this.A01;
        if (this != c6kg.A0D || ((AbstractC50901Ogf) c6kg).A0I == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            ((AbstractC50901Ogf) c6kg).A0a = true;
            return;
        }
        try {
            c6kg.A1B(j);
        } catch (Ot0 e) {
            ((AbstractC50901Ogf) c6kg).A0F = e;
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
