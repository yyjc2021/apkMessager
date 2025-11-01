package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.List;

/* renamed from: X.HUr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class HandlerC36475HUr extends Handler {
    public final /* synthetic */ HU6 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC36475HUr(HU6 hu6) {
        super(Looper.getMainLooper());
        this.A00 = hu6;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            HU6 hu6 = this.A00;
            int i2 = message.arg1;
            List<InterfaceC44536KyI> list = hu6.A03;
            synchronized (list) {
                for (InterfaceC44536KyI interfaceC44536KyI : list) {
                    if (interfaceC44536KyI != null) {
                        interfaceC44536KyI.CVA(i2);
                    }
                }
            }
            return;
        }
        if (i != 1) {
            if (i == 2) {
                List<InterfaceC44536KyI> list2 = this.A00.A03;
                synchronized (list2) {
                    for (InterfaceC44536KyI interfaceC44536KyI2 : list2) {
                        if (interfaceC44536KyI2 != null) {
                            interfaceC44536KyI2.CV8();
                        }
                    }
                }
                return;
            }
            return;
        }
        HU6 hu62 = this.A00;
        int i3 = message.arg1;
        List<InterfaceC44536KyI> list3 = hu62.A03;
        synchronized (list3) {
            for (InterfaceC44536KyI interfaceC44536KyI3 : list3) {
                if (interfaceC44536KyI3 != null) {
                    interfaceC44536KyI3.CV9(i3);
                }
            }
        }
    }
}
