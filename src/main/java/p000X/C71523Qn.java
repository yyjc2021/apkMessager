package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.3Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71523Qn implements C4B8 {
    public C4B7 A00;

    @Override // p000X.C4B8
    public InterfaceC76643fi AW3(C2F0 c2f0) {
        InterfaceC164917my interfaceC164917myAW2 = this.A00.AW2(c2f0);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        long j = c2f0.A03;
        long j2 = c2f0.A02;
        long j3 = c2f0.A01;
        C49232Ez c49232Ez = c2f0.A07;
        return new C5P0(c2f0.A05, c2f0.A06, c49232Ez, interfaceC164917myAW2, c2f0.A08, executorServiceNewSingleThreadExecutor, j, j3, j2);
    }
}
