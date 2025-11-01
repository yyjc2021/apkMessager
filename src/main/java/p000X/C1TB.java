package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1TB */
/* loaded from: classes2.dex */
public final class C1TB extends Handler {
    public final long A00;
    public final AtomicInteger A01;
    public final /* synthetic */ C28291Dn A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1TB(Looper looper, C28291Dn c28291Dn, long j) {
        super(looper);
        this.A02 = c28291Dn;
        this.A00 = j;
        this.A01 = new AtomicInteger(0);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Long lValueOf;
        Collection collectionAWR;
        int size;
        C95034cc[] c95034ccArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        C28291Dn c28291Dn = this.A02;
        long j = this.A00;
        while (true) {
            synchronized (c28291Dn.A05) {
                C4G6 c4g6 = c28291Dn.A02;
                if (c4g6.size() <= 0 || (collectionAWR = c4g6.AWR((lValueOf = Long.valueOf(j)))) == null || (size = collectionAWR.size()) <= 0) {
                    break;
                }
                c95034ccArr = new C95034cc[size];
                collectionAWR.toArray(c95034ccArr);
                c4g6.CoB(lValueOf);
            }
            int i = 0;
            do {
                C95034cc c95034cc = c95034ccArr[i];
                Iterator it = c95034cc.A01.iterator();
                while (it.hasNext()) {
                    ((C1TC) it.next()).A02.onReceive(c28291Dn.A00, c95034cc.A00);
                }
                i++;
            } while (i < size);
        }
    }
}
