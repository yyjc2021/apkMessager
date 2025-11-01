package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public final class EO6 extends Handler {
    public final /* synthetic */ AbstractC35871H5j A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EO6(Looper looper, AbstractC35871H5j abstractC35871H5j) {
        super(looper);
        this.A00 = abstractC35871H5j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.G3Y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != -791613427) {
            if (i == -559038737) {
                AbstractC35871H5j abstractC35871H5j = this.A00;
                synchronized (abstractC35871H5j.A05) {
                    Handler handler = abstractC35871H5j.A02;
                    if (handler != null) {
                        handler.getLooper().quit();
                        abstractC35871H5j.A02 = null;
                    }
                }
                return;
            }
            return;
        }
        G3Y g3y = (G3Y) message.obj;
        try {
            try {
                g3y.A02 = this.A00.A05(g3y.A03);
            } catch (Exception e) {
                g3y.A02 = new C34040G1i();
                C18960nH.A0J("AbstractCustomFilter", "An exception occurred during performFiltering()!", e);
            }
            AbstractC35871H5j abstractC35871H5j2 = this.A00;
            Message messageObtainMessage = abstractC35871H5j2.A01.obtainMessage(i);
            messageObtainMessage.obj = g3y;
            messageObtainMessage.sendToTarget();
            abstractC35871H5j2.A06(g3y.A02, g3y.A03);
            g3y = abstractC35871H5j2.A05;
            synchronized (g3y) {
                Handler handler2 = abstractC35871H5j2.A02;
                if (handler2 != null) {
                    abstractC35871H5j2.A02.sendMessageDelayed(handler2.obtainMessage(-559038737), 3000L);
                }
            }
        } catch (Throwable th) {
            AbstractC35871H5j abstractC35871H5j3 = this.A00;
            Message messageObtainMessage2 = abstractC35871H5j3.A01.obtainMessage(i);
            messageObtainMessage2.obj = g3y;
            messageObtainMessage2.sendToTarget();
            abstractC35871H5j3.A06(g3y.A02, g3y.A03);
            throw th;
        }
    }
}
