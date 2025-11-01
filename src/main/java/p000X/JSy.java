package p000X;

import android.view.MotionEvent;

/* loaded from: classes8.dex */
public final class JSy {
    public C40191J4f A00;
    public C41663JlM[] A03 = new C41663JlM[6];
    public int[] A01 = new int[6];
    public MotionEvent.PointerCoords[] A02 = new MotionEvent.PointerCoords[6];

    public JSy() {
        int i = 0;
        do {
            C41663JlM[] c41663JlMArr = this.A03;
            C41663JlM c41663JlM = new C41663JlM();
            c41663JlM.A00 = new C1P1(8);
            c41663JlMArr[i] = c41663JlM;
            this.A02[i] = new MotionEvent.PointerCoords();
            i++;
        } while (i <= 5);
        C40191J4f c40191J4f = new C40191J4f();
        c40191J4f.A00 = 0.0f;
        c40191J4f.A01 = 0.0f;
        c40191J4f.A02 = 0L;
        this.A00 = c40191J4f;
    }
}
