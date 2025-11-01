package p000X;

import android.os.Handler;

/* renamed from: X.JlB */
/* loaded from: classes8.dex */
public final class C41652JlB {
    public static final C41652JlB A02 = new C41652JlB();
    public static final Handler A00 = AnonymousClass001.A09();
    public static final C111595Lc A01 = C111595Lc.A00();

    public final void A00(C37127Hiy c37127Hiy) {
        C24750yX.A0G(c37127Hiy, 0);
        Handler handler = A00;
        RunnableC43196Kae runnableC43196Kae = c37127Hiy.A0O;
        handler.removeCallbacks(runnableC43196Kae);
        c37127Hiy.A0I.CRZ(c37127Hiy);
        A01.A02(runnableC43196Kae);
    }
}
