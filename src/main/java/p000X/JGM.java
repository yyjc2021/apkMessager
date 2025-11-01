package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGM {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C1H4 A00(C42776KKx c42776KKx) {
        IK9 ik9;
        if (c42776KKx.A03.isEmpty()) {
            Runnable runnable = c42776KKx.A01;
            Boolean bool = c42776KKx.A00;
            boolean z = c42776KKx.A04;
            String str = c42776KKx.A02;
            C24750yX.A0G(runnable, 1);
            IMJ imj = new IMJ();
            imj.A01 = runnable;
            imj.A00 = bool;
            imj.A03 = z;
            imj.A02 = str;
            ik9 = imj;
        } else {
            IK9 ik92 = new IK9();
            ik92.A00 = c42776KKx;
            ik9 = ik92;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ik9;
    }
}
