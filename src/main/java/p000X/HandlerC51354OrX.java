package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;

/* renamed from: X.OrX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51354OrX extends Handler {
    public final /* synthetic */ C52588Ppv A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51354OrX(Looper looper, C52588Ppv c52588Ppv) {
        super(looper);
        this.A00 = c52588Ppv;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        ArrayList arrayList;
        boolean z;
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                throw AbstractC10760Rg.A03(AbstractC93724aA.A00(119), i);
            }
            C52588Ppv c52588Ppv = this.A00;
            C24750yX.A0K(message.obj, "null cannot be cast to non-null type com.facebook.crudolib.eventbus.EventSubscriber<T of com.facebook.crudolib.eventbus.EventDispatcher>");
            Looper looper = c52588Ppv.A00;
            if (looper != null) {
                Looper looperMyLooper = Looper.myLooper();
                if (C24750yX.areEqual(looperMyLooper, looper)) {
                    return;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Cannot dispatch event from looper thread ");
                sbA0k.append(looperMyLooper);
                throw C18P.A0d(looper, "; expected ", sbA0k);
            }
            return;
        }
        C52588Ppv c52588Ppv2 = this.A00;
        Object obj = message.obj;
        C24750yX.A0K(obj, "null cannot be cast to non-null type T of com.facebook.crudolib.eventbus.EventDispatcher");
        C24750yX.A0G(obj, 0);
        Looper looper2 = c52588Ppv2.A00;
        if (looper2 != null) {
            Looper looperMyLooper2 = Looper.myLooper();
            if (!C24750yX.areEqual(looperMyLooper2, looper2)) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Cannot dispatch event from looper thread ");
                sbA0k2.append(looperMyLooper2);
                throw C18P.A0d(looper2, "; expected ", sbA0k2);
            }
        }
        synchronized (c52588Ppv2) {
            if (c52588Ppv2.A03) {
                throw AnonymousClass001.A0q("Nested synchronous dispatching is not supported");
            }
            c52588Ppv2.A03 = true;
            arrayList = c52588Ppv2.A02;
        }
        try {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.get(i2);
                synchronized (c52588Ppv2) {
                    try {
                        ArrayList arrayList2 = c52588Ppv2.A02;
                        if (arrayList2 != arrayList) {
                            z = arrayList2.contains(null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    throw AnonymousClass001.A0R("handleEvent");
                }
            }
            synchronized (c52588Ppv2) {
                c52588Ppv2.A03 = false;
            }
        } catch (Throwable th2) {
            synchronized (c52588Ppv2) {
                c52588Ppv2.A03 = false;
                throw th2;
            }
        }
    }
}
