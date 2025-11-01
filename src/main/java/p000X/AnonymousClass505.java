package p000X;

import java.io.File;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/* renamed from: X.505, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass505 implements InterfaceC161997i1 {
    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        AnonymousClass504 anonymousClass504 = new AnonymousClass504();
        try {
            Scanner scanner = new Scanner(new File("/proc/self/statm"));
            try {
                scanner.nextLong();
                anonymousClass504.A00 = Long.valueOf((scanner.nextLong() * 4) - (scanner.nextLong() * 4));
                scanner.close();
                return anonymousClass504;
            } finally {
            }
        } catch (IOException | InputMismatchException e) {
            C18960nH.A0H("ProcStatmMetricsCollector", "cant parse statm file", e);
            return anonymousClass504;
        }
    }
}
