package p000X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class S06 extends S01 {
    public static final int A02;
    public static final S08 A03;
    public static final STU A04;
    public static final S03 A05;
    public final ThreadFactory A00 = A05;
    public final AtomicReference A01;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        A02 = iAvailableProcessors;
        STU stu = new STU(new S03("RxComputationShutdown", 5, false));
        A04 = stu;
        stu.dispose();
        S03 s03 = new S03("RxComputationThreadPool", Math.max(1, S01.A00("rx2.computation-priority")), true);
        A05 = s03;
        S08 s08 = new S08(0, s03);
        A03 = s08;
        for (STU stu2 : s08.A02) {
            stu2.dispose();
        }
    }

    public S06() {
        S08 s08 = A03;
        this.A01 = new AtomicReference(s08);
        S08 s082 = new S08(A02, this.A00);
        if (C1GT.A00(this.A01, s08, s082)) {
            return;
        }
        STU[] stuArr = s082.A02;
        for (STU stu : stuArr) {
            stu.dispose();
        }
    }
}
