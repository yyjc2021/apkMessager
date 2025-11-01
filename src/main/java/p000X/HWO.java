package p000X;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes8.dex */
public final class HWO {
    public static final HWO A01 = new HWO();
    public final Queue A00 = new ArrayBlockingQueue(20);

    public void A00(HXC hxc) {
        int i = 5;
        while (true) {
            Queue queue = this.A00;
            if (queue.offer(hxc) || i <= 0) {
                return;
            }
            queue.poll();
            i--;
        }
    }

    public String toString() {
        return this.A00.toString();
    }
}
