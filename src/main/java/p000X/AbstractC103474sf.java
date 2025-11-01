package p000X;

import java.util.List;

/* renamed from: X.4sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103474sf {
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C101824pG A00(C101824pG c101824pG, List list) {
        boolean z;
        boolean z2;
        boolean z3;
        C24750yX.A0G(list, 0);
        Object obj = c101824pG.A0C.A00.get("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        if (obj != null) {
            z = String.class.isAssignableFrom(obj.getClass());
        }
        Object obj2 = c101824pG.A0C.A00.get("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        if (obj2 != null) {
            z2 = String.class.isAssignableFrom(obj2.getClass());
        }
        Object obj3 = c101824pG.A0C.A00.get("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (obj3 != null) {
            z3 = String.class.isAssignableFrom(obj3.getClass());
        }
        if (z || !z2 || !z3) {
            return c101824pG;
        }
        String str = c101824pG.A0J;
        C101864pK c101864pK = new C101864pK();
        c101864pK.A01(c101824pG.A0C.A00);
        c101864pK.A00.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        C101854pJ c101854pJA00 = c101864pK.A00();
        String str2 = c101824pG.A0N;
        EnumC101844pI enumC101844pI = c101824pG.A0E;
        String str3 = c101824pG.A0H;
        C101854pJ c101854pJ = c101824pG.A0D;
        long j = c101824pG.A05;
        long j2 = c101824pG.A06;
        long j3 = c101824pG.A04;
        C101884pM c101884pM = c101824pG.A0B;
        int i = c101824pG.A02;
        Integer num = c101824pG.A0F;
        long j4 = c101824pG.A03;
        long j5 = c101824pG.A07;
        long j6 = c101824pG.A08;
        long j7 = c101824pG.A0A;
        boolean z4 = c101824pG.A0K;
        Integer num2 = c101824pG.A0G;
        int i2 = c101824pG.A01;
        int i3 = c101824pG.A0L;
        long j8 = c101824pG.A09;
        int i4 = c101824pG.A00;
        int i5 = c101824pG.A0M;
        String str4 = c101824pG.A0I;
        C18O.A1M(str3, 3, c101854pJA00);
        C24750yX.A0G(c101884pM, 9);
        return new C101824pG(c101884pM, c101854pJA00, c101854pJ, enumC101844pI, num, num2, str2, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", str3, str4, i, i2, i3, i4, i5, j, j2, j3, j4, j5, j6, j7, j8, z4);
    }
}
